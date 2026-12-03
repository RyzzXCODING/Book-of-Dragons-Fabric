package net.magister.bookofdragons;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.magister.bookofdragons.block.entity.RoostControllerBlockEntity;
import net.magister.bookofdragons.block.entity.RoostControllerBlockEntityRenderer;
import net.magister.bookofdragons.client.gui.config.DragonConfigScreen;
import net.magister.bookofdragons.client.render.entity.HooliganDrifterRenderer;
import net.magister.bookofdragons.client.render.entity.PaintballRenderer;
import net.magister.bookofdragons.client.render.entity.SpikeProjectileRenderer;
import net.magister.bookofdragons.client.render.item.RattlestaffItemRenderer;
import net.magister.bookofdragons.client.render.misc.PlushRenderer;
import net.magister.bookofdragons.client.render.geckolib.dragon.*;
import net.magister.bookofdragons.config.ModClientConfig;
import net.magister.bookofdragons.entity.custom.HooliganDrifterEntity;
import net.magister.bookofdragons.entity.custom.dragon.*;
import net.magister.bookofdragons.entity.custom.toy.PlushEntity;
import net.magister.bookofdragons.entity.projectile.PaintballEntity;
import net.magister.bookofdragons.entity.projectile.SpikeProjectile;
import net.magister.bookofdragons.item.custom.RattlestaffItem;
import net.magister.bookofdragons.network.ModNetworking;
import net.magister.bookofdragons.platform.fabric.ServicesFabric;
import net.minecraft.client.gui.screens.MenuScreens;
import net.magister.bookofdragons.inventory.DragonInventoryMenu;
import net.magister.bookofdragons.inventory.DragonInventoryScreen;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import software.bernie.geckolib.GeckoLib;

public class BookOfDragonsClient implements ClientModInitializer {
    public static final Logger LOGGER = LoggerFactory.getLogger("BookOfDragonsClient");

    @Override
    public void onInitializeClient() {
        // Initialize GeckoLib first
        GeckoLib.initialize();
        
        ServicesFabric.initClient();
        
        // Register entity renderers
        registerEntityRenderers();
        
        // Register item renderers
        registerItemRenderers();
        
        // Register block entity renderers
        registerBlockEntityRenderers();
        
        // Register screens
        registerScreens();
        
        // Register key bindings
        registerKeyBindings();
        
        // Register client tick events
        registerClientEvents();
        
        // Register client networking
        ModNetworking.registerClient();
        
        LOGGER.info("Book of Dragons Client initialized!");
    }

    private void registerEntityRenderers() {
        // GeckoLib dragon renderers
        EntityRendererRegistry.register(ModEntities.NIGHTFURY.get(), NightfuryGeoRenderer::new);
        EntityRendererRegistry.register(ModEntities.DEADLYNADDER.get(), DeadlynadderGeoRenderer::new);
        EntityRendererRegistry.register(ModEntities.GRONCKLE.get(), GronckleGeoRenderer::new);
        EntityRendererRegistry.register(ModEntities.MONSTROUSNIGHTMARE.get(), MonstrousnightmareGeoRenderer::new);
        EntityRendererRegistry.register(ModEntities.HIDEOUS_ZIPPLEBACK.get(), HideousZipplebackGeoRenderer::new);
        EntityRendererRegistry.register(ModEntities.SKRILL.get(), SkrillGeoRenderer::new);
        EntityRendererRegistry.register(ModEntities.WHISPERING_DEATH.get(), WhisperingDeathGeoRenderer::new);
        EntityRendererRegistry.register(ModEntities.TERRIBLE_TERROR.get(), TerribleTerrorGeoRenderer::new);
        EntityRendererRegistry.register(ModEntities.HOBGOBBLER.get(), HobgobblerGeoRenderer::new);
        EntityRendererRegistry.register(ModEntities.SPEED_STINGER.get(), SpeedStingerGeoRenderer::new);
        
        // Standard renderers for non-dragon entities
        EntityRendererRegistry.register(ModEntities.HOOLIGAN_DRIFTER.get(), HooliganDrifterRenderer::new);
        EntityRendererRegistry.register(ModEntities.SPIKE_PROJECTILE.get(), SpikeProjectileRenderer::new);
        EntityRendererRegistry.register(ModEntities.PAINTBALL.get(), PaintballRenderer::new);
        EntityRendererRegistry.register(ModEntities.SHEEP_PLUSH.get(), PlushRenderer::new);
        EntityRendererRegistry.register(ModEntities.FURY_PLUSH.get(), PlushRenderer::new);
        EntityRendererRegistry.register(ModEntities.FISH_PLUSH.get(), PlushRenderer::new);
        EntityRendererRegistry.register(ModEntities.STEAK_PLUSH.get(), PlushRenderer::new);
        EntityRendererRegistry.register(ModEntities.BALL_PLUSH.get(), PlushRenderer::new);
        EntityRendererRegistry.register(ModEntities.TERROR_PLUSH.get(), PlushRenderer::new);
        EntityRendererRegistry.register(ModEntities.NIGHTMARE_PLUSH.get(), PlushRenderer::new);
        EntityRendererRegistry.register(ModEntities.SPEEDSTINGER_PLUSH.get(), PlushRenderer::new);
        EntityRendererRegistry.register(ModEntities.SKRILL_PLUSH.get(), PlushRenderer::new);
        if (ModEntities.GHAST_PLUSH != null) {
            EntityRendererRegistry.register(ModEntities.GHAST_PLUSH.get(), PlushRenderer::new);
        }
    }

    private void registerItemRenderers() {
        // Custom item renderers will be registered here
        // For now, the Rattlestaff uses a custom model
    }

    private void registerBlockEntityRenderers() {
        // Block entity renderers registered via BlockEntityRendererRegistry
    }

    private void registerScreens() {
        MenuScreens.register(ModMenuTypes.DRAGON_INVENTORY_MENU.get(), DragonInventoryScreen::new);
    }

    private void registerKeyBindings() {
        KeyBindingHelper.registerKeyBinding(ModClientConfig.KEY_OPEN_BOOK);
        KeyBindingHelper.registerKeyBinding(ModClientConfig.KEY_WHISTLE);
        KeyBindingHelper.registerKeyBinding(ModClientConfig.KEY_RATTLE_STAFF);
    }

    private void registerClientEvents() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            // Client tick handling
        });
    }
}