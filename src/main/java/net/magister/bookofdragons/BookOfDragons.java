package net.magister.bookofdragons;

import net.fabricmc.api.ModInitializer;
import net.magister.bookofdragons.advancement.ModAdvancementTriggers;
import net.magister.bookofdragons.block.ModBlocks;
import net.magister.bookofdragons.block.entity.ModBlockEntities;
import net.magister.bookofdragons.config.ModCommonConfig;
import net.magister.bookofdragons.discovery.DiscoveryStore;
import net.magister.bookofdragons.effect.ModEffects;
import net.magister.bookofdragons.entity.ModEntities;
import net.magister.bookofdragons.entity.data.RenamedIds;
import net.magister.bookofdragons.inventory.ModMenuTypes;
import net.magister.bookofdragons.item.ModCreativeModeTabs;
import net.magister.bookofdragons.item.ModItems;
import net.magister.bookofdragons.network.ModNetworking;
import net.magister.bookofdragons.particle.ModParticles;
import net.magister.bookofdragons.platform.fabric.ServicesFabric;
import net.magister.bookofdragons.sound.ModSounds;
import net.magister.bookofdragons.villager.ModVillagers;
import net.magister.bookofdragons.worldgen.ModStructureProcessors;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BookOfDragons implements ModInitializer {
    public static final String MOD_ID = "bookofdragons";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static void init() {
        ModCommonConfig.register();
        ServicesFabric.init();
        
        // Register renamed IDs for backward compatibility
        RenamedIds.ENTITIES.forEach((old, now) -> BuiltInRegistries.ENTITY_TYPE.addAlias(ResourceLocation.parse(old), ResourceLocation.parse(now)));
        RenamedIds.ITEMS.forEach((old, now) -> BuiltInRegistries.ITEM.addAlias(ResourceLocation.parse(old), ResourceLocation.parse(now)));
        
        ModCreativeModeTabs.register();
        ModBlocks.register();
        ModItems.register();
        ModEntities.register();
        ModMenuTypes.register();
        ModSounds.register();
        ModParticles.register();
        ModVillagers.register();
        ModBlockEntities.register();
        ModStructureProcessors.register();
        ModEffects.register();
        
        ModAdvancementTriggers.bind();
        
        // Initialize networking
        ModNetworking.register();
        
        // Initialize discovery system
        DiscoveryStore.install(DiscoveryStore.FabricFinder::find);
        
        LOGGER.info("Book of Dragons initialized!");
    }

    public static void setup() {
        // Common setup tasks
        LOGGER.info("Book of Dragons common setup complete!");
    }

    @Override
    public void onInitialize() {
        init();
        LOGGER.info("Book of Dragons (Fabric) has been initialized!");
    }
}