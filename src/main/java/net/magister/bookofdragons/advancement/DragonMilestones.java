package net.magister.bookofdragons.advancement;

import net.magister.bookofdragons.datagen.data.DragonDiscoveryData;
import net.magister.bookofdragons.discovery.DiscoveryStore;
import net.magister.bookofdragons.discovery.Lore;
import net.magister.bookofdragons.entity.base.dragon.DragonBase;
import net.magister.bookofdragons.entity.data.DragonType;
import net.magister.bookofdragons.platform.event.CommonEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.ai.village.poi.PoiManager;
import net.minecraft.world.entity.ai.village.poi.PoiType;
import net.minecraft.world.entity.player.Player;

public final class DragonMilestones {
    public static final String MET = "met";
    public static final String VARIANT = "variant";
    public static final String TAMED = "tamed";
    public static final String BONDED = "bonded";
    public static final String FACT = "fact";
    public static final String CHAPTER = "chapter";
    public static final String ENTRY = "entry";
    public static final String STRUGGLE = "struggle";
    public static final String ASK = "ask";
    public static final String TAKEOFF = "takeoff";
    public static final String DODGE = "dodge";
    public static final String BREATH = "breath";
    public static final String ROOST = "roost";
    public static final String BOUND = "bound";
    private static final ResourceKey<PoiType> ROOST_POI = ResourceKey.create(Registries.POINT_OF_INTEREST_TYPE, ResourceLocation.fromNamespaceAndPath("bookofdragons", "roost"));
    private static final int ROOST_RANGE = 12;
    private static final int ROOST_PERIOD = 40;

    private DragonMilestones() {
    }

    public static void init() {
        CommonEvents.PLAYER_LOGIN.register(DragonMilestones::replay);
        CommonEvents.SERVER_TICK_END.register(DragonMilestones::lookForRoosts);
    }

    public static void reach(Player player, String event, DragonBase dragon) {
        reach(player, event, dragon.getDragonType());
    }

    public static void reach(Player player, String event, DragonType type) {
        if (!(player instanceof ServerPlayer)) {
            return;
        }
        ServerPlayer server = (ServerPlayer) player;
        String species = type == null ? null : type.getSerializedName();
        String dragonClass = species == null ? null : DragonClass.ofSpecies(species).name().toLowerCase();
        ModAdvancementTriggers.DRAGON.get().trigger(server, event, species, dragonClass);
    }

    public static void wrote(Player player, DragonDiscoveryData data, DragonType type) {
        reach(player, FACT, type);
        if (Lore.tier(data, type) >= 2) {
            reach(player, CHAPTER, type);
        }
        if (Lore.progress(data, type) >= 1.0f) {
            reach(player, ENTRY, type);
        }
    }

    private static void replay(ServerPlayer player) {
        DiscoveryStore.get(player).ifPresent(data -> {
            for (DragonType type : DragonType.values()) {
                if (data.hasEncountered(type)) {
                    reach(player, MET, type);
                }
                if (data.hasTamed(type)) {
                    reach(player, TAMED, type);
                }
                if (data.isBonded(type)) {
                    reach(player, BONDED, type);
                }
                if (data.facts(type).isEmpty()) continue;
                wrote(player, data, type);
            }
            if (!data.seenVariants().isEmpty()) {
                reach(player, VARIANT, null);
            }
        });
    }

    private static void lookForRoosts(MinecraftServer server) {
        if (server.getTickCount() % ROOST_PERIOD != 0) {
            return;
        }
        for (ServerPlayer player : server.getPlayerList().getPlayers()) {
            if (player.isSpectator()) continue;
            BlockPos at = player.blockPosition();
            boolean near = player.serverLevel().getPoiManager().findClosest(poi -> poi.is(ROOST_POI), at, ROOST_RANGE, PoiManager.Occupancy.ANY).isPresent();
            if (!near) continue;
            reach(player, ROOST, null);
        }
    }
}