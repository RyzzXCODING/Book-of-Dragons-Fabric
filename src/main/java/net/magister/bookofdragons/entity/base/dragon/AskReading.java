package net.magister.bookofdragons.entity.base.dragon;

import net.magister.bookofdragons.discovery.DiscoveryManager;
import net.magister.bookofdragons.network.ControlNetwork;
import net.magister.bookofdragons.network.message.BookStripMessage;
import net.magister.bookofdragons.platform.event.CommonEvents;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import java.util.function.Function;

public final class AskReading {
    static final long DWELL_TICKS = 40L;
    static final double READ_RANGE = 48.0;
    static final double LOOK_MARGIN = 0.5;
    private static final int PERIOD = 2;
    private static final Map<UUID, Reader> READERS = new HashMap<>();
    private static final String WAITS = "waits.";

    private AskReading() {
    }

    public static void init() {
        CommonEvents.SERVER_TICK_END.register(AskReading::tick);
        CommonEvents.PLAYER_LOGOUT.register(player -> READERS.remove(player.getUUID()));
    }

    static void say(DragonBase dragon, ServerPlayer player, String kind, String act) {
        if (!kind.equals("ask")) {
            deliver(dragon, player, kind, act);
            return;
        }
        READERS.computeIfAbsent(player.getUUID(), id -> new Reader()).asks.putIfAbsent(dragon.getId(), "");
    }

    private static void tick(MinecraftServer server) {
        if (server.getTickCount() % 2 != 0 || READERS.isEmpty()) {
            return;
        }
        Iterator<Map.Entry<UUID, Reader>> it = READERS.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<UUID, Reader> entry = it.next();
            ServerPlayer player = server.getPlayerList().getPlayer(entry.getKey());
            if (player == null) {
                it.remove();
                continue;
            }
            Reader reader = entry.getValue();
            reader.asks.keySet().removeIf(id -> wild(player, id) == null);
            reader.bodies.keySet().retainAll(reader.asks.keySet());
            if (reader.asks.isEmpty()) continue;
            long now = player.level().getGameTime();
            DragonBase seen = looked(reader, player);
            int id2 = seen == null ? -1 : seen.getId();
            if (id2 != reader.looking) {
                reader.looking = id2;
                reader.since = now;
                reader.read = false;
            }
            if (seen == null || now - reader.since < 40L) continue;
            String act = seen.askFor(player);
            if (act == null) {
                act = seen.waitFor(player);
            }
            if (act == null) continue;
            String body = body(seen);
            if (reader.read && body.equals(reader.bodies.get(id2)) && sameAsk(act, reader.asks.get(id2))) continue;
            reader.asks.put(id2, act);
            reader.bodies.put(id2, body);
            reader.read = true;
            deliver(seen, player, act.startsWith(WAITS) ? act : "ask", act);
        }
    }

    private static String body(DragonBase dragon) {
        // Simplified - would need FaunaMind in a full implementation
        return "";
    }

    private static boolean sameAsk(String act, String last) {
        return last != null && askOf(act).equals(askOf(last));
    }

    private static String askOf(String act) {
        int variant = act.indexOf('.');
        return act.startsWith(WAITS) || variant < 0 ? act : act.substring(0, variant);
    }

    private static DragonBase looked(Reader reader, ServerPlayer player) {
        Vec3 eye = player.getEyePosition();
        Vec3 end = eye.add(player.getViewVector(1.0f).scale(READ_RANGE));
        DragonBase best = null;
        double bestDistance = Double.MAX_VALUE;
        for (int id : reader.asks.keySet()) {
            BlockHitResult wall;
            double distance;
            AABB box;
            Vec3 hit;
            DragonBase d = wild(player, id);
            if (d == null || (hit = (box = d.getBoundingBox().inflate(0.5)).contains(eye) ? eye : box.clip(eye, end).orElse(null)) == null || (distance = eye.distanceToSqr(hit)) >= bestDistance || (wall = player.level().clip(new ClipContext(eye, hit, Block.VISUAL, Fluid.NONE, player))).getType() == HitResult.Type.BLOCK && eye.distanceToSqr(wall.getLocation()) < distance - 1.0E-4) continue;
            bestDistance = distance;
            best = d;
        }
        return best;
    }

    private static DragonBase wild(ServerPlayer player, int id) {
        Entity e = player.level().getEntity(id);
        if (!(e instanceof DragonBase) || !(e = (DragonBase) e).isAlive() || e.isTame()) {
            return null;
        }
        return (DragonBase) e;
    }

    private static void deliver(DragonBase dragon, ServerPlayer player, String kind, String act) {
        if (kind.equals("ask")) {
            DiscoveryManager.learn(player, dragon.getDragonType(), "ask:" + askOf(act));
        } else if (!(kind.equals("sated") || kind.equals("sniff") || kind.equals("trapped") || kind.startsWith(WAITS))) {
            DiscoveryManager.learn(player, dragon.getDragonType(), "phase:" + kind);
        }
        ControlNetwork.sendToPlayer(new BookStripMessage(dragon.getId(), kind, act), player);
    }

    private static final class Reader {
        final Map<Integer, String> asks = new HashMap<>();
        final Map<Integer, String> bodies = new HashMap<>();
        int looking = -1;
        long since;
        boolean read;

        private Reader() {
        }
    }
}