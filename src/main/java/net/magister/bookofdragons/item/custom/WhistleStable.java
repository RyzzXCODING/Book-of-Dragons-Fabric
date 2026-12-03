package net.magister.bookofdragons.item.custom;

import net.magister.bookofdragons.datagen.data.DragonRegistryData;
import net.magister.bookofdragons.datagen.data.DragonRegistryEntry;
import net.magister.bookofdragons.entity.base.dragon.DragonBase;
import net.magister.bookofdragons.entity.data.DragonNames;
import net.magister.bookofdragons.network.Strip;
import net.minecraft.ChatFormatting;
import net.minecraft.util.math.BlockPos;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.network.chat.Component;
import net.minecraft.resource.ResourceKey;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.world.ServerLevel;
import net.minecraft.server.world.ServerPlayer;
import net.minecraft.server.world.TicketType;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.World;
import net.minecraft.util.math.Vec3d;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.jspecify.annotations.Nullable;

public final class WhistleStable {
    public static final int FAR_LEVEL = 2;
    private static final Map<UUID, Reach> REACHING = new ConcurrentHashMap<>();
    private static final long REACH_TICKS = 200L;
    private static final double ARRIVAL_HEIGHT = 20.0;

    private WhistleStable() {
    }

    public static void init() {
        net.magister.bookofdragons.platform.event.CommonEvents.SERVER_TICK_END.register(WhistleStable::tick);
    }

    public static Call call(ServerPlayer player, ServerLevel level, UUID id) {
        DragonRegistryData registry = DragonRegistryData.get(level.getServer());
        DragonBase live = find(level.getServer(), id);
        if (live != null) {
            registry.take(id);
            return callLoaded(live, player, level);
        }
        if (!registry.isStored(id)) {
            return reach(player, level, registry.getDragon(id), id);
        }
        DragonBase out = release(player, level, id);
        return new Call(out == null ? Outcome.FAILED : Outcome.CALLED, out);
    }

    private static Call reach(ServerPlayer player, ServerLevel level, @Nullable DragonRegistryEntry entry, UUID id) {
        if (entry == null || entry.getLastKnownPos() == null) {
            return new Call(Outcome.NOT_FOUND, null);
        }
        if (!level.dimension().equals(entry.getDimension())) {
            return new Call(Outcome.OTHER_WORLD, null);
        }
        if (!REACHING.containsKey(id)) {
            BlockPos at = entry.getLastKnownPos();
            level.getChunkSource().addRegionTicket(TicketType.PORTAL, new ChunkPos(at), 2, at);
            REACHING.put(id, new Reach(player.getUUID(), level.dimension(), entry.getCustomName(), level.getGameTime() + REACH_TICKS));
        }
        return new Call(Outcome.REACHING, null);
    }

    private static void tick(MinecraftServer server) {
        if (REACHING.isEmpty()) {
            return;
        }
        for (Map.Entry<UUID, Reach> waiting : REACHING.entrySet()) {
            UUID id = waiting.getKey();
            Reach reach = waiting.getValue();
            ServerLevel level = server.getLevel(reach.level());
            ServerPlayer player = server.getPlayerList().getPlayer(reach.player());
            if (level == null || player == null) {
                REACHING.remove(id);
                continue;
            }
            Entity entity = level.getEntity(id);
            if (entity instanceof DragonBase) {
                DragonBase dragon = (DragonBase) entity;
                REACHING.remove(id);
                DragonRegistryData.get(server).take(id);
                Call call = player.level() == level ? callLoaded(dragon, player, level) : new Call(Outcome.OTHER_WORLD, dragon);
                tell(player, call, reach.name());
                continue;
            }
            if (level.getGameTime() <= reach.until()) continue;
            REACHING.remove(id);
            tell(player, new Call(Outcome.LOST_TRAIL, null), reach.name());
        }
    }

    private static Call callLoaded(DragonBase dragon, ServerPlayer player, ServerLevel level) {
        if (dragon.level() != level) {
            return new Call(Outcome.OTHER_WORLD, dragon);
        }
        if (dragon.isVehicle() || dragon.isPassenger()) {
            return new Call(Outcome.CARRYING, dragon);
        }
        if (dragon.getSyncedIsIncapacitated()) {
            return new Call(Outcome.DOWN, dragon);
        }
        double follow = reach(dragon, player);
        if (dragon.distanceToSqr(player) > follow * follow) {
            return relocate(dragon, player, level);
        }
        // Command component would be set here in a full implementation
        return new Call(Outcome.CALLED, dragon);
    }

    private static Call relocate(DragonBase dragon, ServerPlayer player, ServerLevel level) {
        // Simplified - in a full implementation, this would handle grip release and entity storage
        DragonRegistryData registry = DragonRegistryData.get(level.getServer());
        CompoundTag body = new CompoundTag();
        if (dragon.getOwnerUUID() == null || !dragon.save(body)) {
            return new Call(Outcome.FAILED, dragon);
        }
        registry.store(new DragonRegistryData.Stored(dragon.getUUID(), dragon.getOwnerUUID(), DragonNames.of(dragon), body));
        dragon.remove(Entity.RemovalReason.CHANGED_DIMENSION);
        DragonBase out = release(player, level, dragon.getUUID());
        return new Call(out == null ? Outcome.FAILED : Outcome.CALLED, out);
    }

    @Nullable
    private static DragonBase release(ServerPlayer player, ServerLevel level, UUID id) {
        DragonRegistryData registry = DragonRegistryData.get(level.getServer());
        DragonRegistryData.Stored kept = registry.take(id);
        if (kept == null) {
            return null;
        }
        Entity made = EntityType.loadEntityRecursive(kept.body(), level, entity -> entity);
        if (!(made instanceof DragonBase)) {
            registry.store(kept);
            return null;
        }
        DragonBase dragon = (DragonBase) made;
        Vec3 at = behind(dragon, player, level);
        dragon.moveTo(at.x, at.y, at.z, player.getYRot(), 0.0f);
        dragon.setDeltaMovement(Vec3.ZERO);
        if (!level.tryAddFreshEntityWithPassengers(dragon)) {
            registry.store(kept);
            return null;
        }
        if (dragon.canFly()) {
            // Takeoff logic would be here
        }
        // Command component would be set here
        return dragon;
    }

    private static Vec3 behind(DragonBase dragon, ServerPlayer player, ServerLevel level) {
        double follow = reach(dragon, player);
        double back = Math.max(follow - 2.0, 10.0);
        Vec3 look = player.getLookAngle().multiply(1.0, 0.0, 1.0);
        if (look.lengthSqr() < 1.0E-4) {
            look = new Vec3(0.0, 0.0, 1.0);
        }
        look = look.normalize();
        Vec3 target = new Vec3(player.getX() - look.x * back, player.getY(), player.getZ() - look.z * back);
        // Simplified - would use TerrainUtils in full implementation
        return dragon.canFly() ? new Vec3(target.x, target.y + 20.0, target.z) : target;
    }

    public static void tell(ServerPlayer player, Call call, @Nullable String name) {
        String line;
        switch (call.outcome().ordinal()) {
            default -> throw new MatchException(null, null);
            case 0 -> line = "summoning";
            case 1 -> line = "reaching";
            case 2 -> line = "out_of_reach";
            case 3 -> line = "lost_trail";
            case 4 -> line = "other_world";
            case 5 -> line = "carrying";
            case 6 -> line = "down";
            case 7 -> line = "dragon_not_found";
        }
        Component who = call.dragon() != null ? call.dragon().getName() : DragonNames.shown(name);
        boolean good = call.outcome() == Outcome.CALLED || call.outcome() == Outcome.REACHING;
        Strip.say(player, Component.translatable("item.bookofdragons.dragon_whistle." + line, who).withStyle(good ? ChatFormatting.GREEN : ChatFormatting.YELLOW));
    }

    @Nullable
    static DragonBase find(MinecraftServer server, UUID id) {
        for (ServerLevel level : server.getAllLevels()) {
            Entity entity = level.getEntity(id);
            if (!(entity instanceof DragonBase)) continue;
            return (DragonBase) entity;
        }
        return null;
    }

    private static double reach(DragonBase dragon, Player player) {
        return dragon.getAttributeValue(Attributes.FOLLOW_RANGE) * 1.0;
    }

    public record Call(Outcome outcome, @Nullable DragonBase dragon) {
    }

    public enum Outcome {
        CALLED,
        REACHING,
        NOT_FOUND,
        LOST_TRAIL,
        OTHER_WORLD,
        CARRYING,
        DOWN,
        FAILED;
    }

    private record Reach(UUID player, ResourceKey<Level> level, String name, long until) {
    }
}