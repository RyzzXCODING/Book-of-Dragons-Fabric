package net.magister.bookofdragons.event;

import net.fabricmc.fabric.api.entity.event.v1.ServerEntityWorldChangeEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.magister.bookofdragons.entity.ModEntities;
import net.magister.bookofdragons.entity.custom.HooliganDrifterEntity;
import net.magister.bookofdragons.entity.custom.dragon.DeadlynadderEntity;
import net.magister.bookofdragons.entity.custom.dragon.GronckleEntity;
import net.magister.bookofdragons.entity.custom.dragon.HideousZipplebackEntity;
import net.magister.bookofdragons.entity.custom.dragon.HobgobblerEntity;
import net.magister.bookofdragons.entity.custom.dragon.MonstrousnightmareEntity;
import net.magister.bookofdragons.entity.custom.dragon.NightfuryEntity;
import net.magister.bookofdragons.entity.custom.dragon.SkrillEntity;
import net.magister.bookofdragons.entity.custom.dragon.SpeedStingerEntity;
import net.magister.bookofdragons.entity.custom.dragon.TerribleTerrorEntity;
import net.magister.bookofdragons.entity.custom.dragon.WhisperingDeathEntity;
import net.magister.bookofdragons.entity.custom.toy.PlushSkins;
import net.magister.bookofdragons.entity.data.PaintKinds;
import net.magister.bookofdragons.entity.data.PartWounds;
import net.magister.bookofdragons.platform.event.CommonEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.levelgen.Heightmap;

public class ModEvents {
    public static void init() {
        // Register reload listeners
        net.fabricmc.fabric.api.resource.ResourceManagerHelper.get(net.minecraft.core.registries.Registries.ITEM).registerReloadListener(new PartWounds());
        net.fabricmc.fabric.api.resource.ResourceManagerHelper.get(net.minecraft.core.registries.Registries.ITEM).registerReloadListener(new PaintKinds());
        net.fabricmc.fabric.api.resource.ResourceManagerHelper.get(net.minecraft.core.registries.Registries.ITEM).registerReloadListener(new PlushSkins());
        
        // Register entity attributes
        registerEntityAttributes();
        
        // Register spawn placements
        registerSpawnPlacements();
        
        // Register server tick events
        ServerTickEvents.END_SERVER_TICK.register(server -> {
            CommonEvents.SERVER_TICK_END.invoker().accept(server);
        });
        
        // Register server stopping event
        ServerLifecycleEvents.SERVER_STOPPING.register(server -> {
            CommonEvents.SERVER_STOPPING.invoker().accept(server);
        });
        
        // Register player logout event
        ServerPlayConnectionEvents.DISCONNECT.register((handler, server) -> {
            CommonEvents.PLAYER_LOGOUT.invoker().accept(handler.player);
        });
        
        // Register commands
        ServerLifecycleEvents.SERVER_STARTED.register(server -> {
            CommonEvents.COMMANDS.invoker().accept(server.getCommands().getDispatcher(), null);
        });
    }
    
    public static void registerEntityAttributes() {
        // Entity attributes are registered via Fabric's attribute registration
        // In a full implementation, this would use Fabric's AttributeRegistry
    }
    
    public static void registerSpawnPlacements() {
        // Spawn placements would be registered via Fabric's spawn placement API
    }
}