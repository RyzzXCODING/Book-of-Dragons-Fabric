package net.magister.bookofdragons.platform.event;

import net.minecraft.server.MinecraftServer;

import java.util.function.BiConsumer;
import java.util.function.Consumer;

public final class CommonEvents {
    public static final LegacyDataEvent LEGACY_DATA = new LegacyDataEvent();
    public static final SimpleEvent<MinecraftServer> SERVER_TICK_END = new SimpleEvent<>();
    public static final SimpleEvent<MinecraftServer> SERVER_STOPPING = new SimpleEvent<>();
    public static final SimpleEvent<net.minecraft.world.entity.player.Player> PLAYER_LOGOUT = new SimpleEvent<>();
    public static final CommandEvent COMMANDS = new CommandEvent();
    public static final SimpleEvent<net.minecraft.server.packs.repository.PackSource> PACK_SOURCES = new SimpleEvent<>();
    public static final SimpleEvent<net.fabricmc.fabric.api.resource.ResourceReloadListenerKeys> RELOAD_LISTENERS = new SimpleEvent<>();
    public static final SimpleEvent<net.fabricmc.fabric.api.registry.AttributesRegistry> ENTITY_ATTRIBUTES = new SimpleEvent<>();
    public static final SimpleEvent<net.fabricmc.fabric.api.registry.SpawnPlacementRegistry> SPAWN_PLACEMENTS = new SimpleEvent<>();

    private CommonEvents() {}
    
    public static class SimpleEvent<T> {
        private Consumer<T> invoker;
        
        public void register(Consumer<T> consumer) {
            this.invoker = consumer;
        }
        
        public Consumer<T> invoker() {
            return invoker;
        }
    }
    
    public static class CommandEvent {
        private BiConsumer<com.mojang.brigadier.CommandDispatcher<net.minecraft.commands.CommandSourceStack>, Object> invoker;
        
        public void register(BiConsumer<com.mojang.brigadier.CommandDispatcher<net.minecraft.commands.CommandSourceStack>, Object> consumer) {
            this.invoker = consumer;
        }
        
        public BiConsumer<com.mojang.brigadier.CommandDispatcher<net.minecraft.commands.CommandSourceStack>, Object> invoker() {
            return invoker;
        }
    }
}