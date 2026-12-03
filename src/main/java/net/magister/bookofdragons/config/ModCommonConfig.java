package net.magister.bookofdragons.config;

import me.shedaniel.autoconfig.AutoConfig;
import me.shedaniel.autoconfig.ConfigData;
import me.shedaniel.autoconfig.annotation.Config;
import me.shedaniel.autoconfig.serializer.GsonConfigSerializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;

public class ModCommonConfig {
    public static final String MOD_ID = "bookofdragons";
    public static me.shedaniel.autoconfig.ConfigHolder<CommonConfig> HOLDER;
    public static CommonConfig SPEC;

    public static void register() {
        AutoConfig.register(CommonConfig.class, GsonConfigSerializer::new);
        HOLDER = AutoConfig.getConfigHolder(CommonConfig.class);
        SPEC = HOLDER.getConfig();
    }

    @Config(name = "bookofdragons-common")
    public static class CommonConfig implements ConfigData {
        public boolean enableDragonSpawning = true;
        public int dragonSpawnWeight = 10;
        public boolean enableRoostGeneration = true;
        public boolean enableVikingSmithyGeneration = true;
        public boolean enableDrifterSpawning = true;
        public double drifterSpawnChance = 0.05;
        public boolean enableDragonTaming = true;
        public int tamingRitualDuration = 6000; // ticks
        public boolean enableDragonBreeding = true;
        public boolean enableDragonGenetics = true;
        public boolean enableDragonPainting = true;
        public boolean enableDragonShearing = true;
        public int shearingCooldown = 24000; // ticks
        public boolean enableDragonRiding = true;
        public boolean enableDragonInventory = true;
        public int dragonInventorySize = 27;
        public boolean enableDragonCommands = true;
        public boolean enableDiscoverySystem = true;
        public boolean enableAdvancements = true;
        public boolean enableCustomLoot = true;
        public boolean enableVillagerTrades = true;
        public boolean debugMode = false;
    }
}