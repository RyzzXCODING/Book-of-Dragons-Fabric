package net.magister.bookofdragons.platform.event;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;

import java.util.function.BiConsumer;

public class LegacyDataEvent {
    private BiConsumer<Player, net.minecraft.nbt.CompoundTag> reader;

    public void register(BiConsumer<Entity, net.minecraftforge.common.capabilities.ForgeCapabilities> consumer) {
        // Fabric doesn't use Forge capabilities, so this is a no-op or uses Fabric's attachment system
    }

    public void registerReader(BiConsumer<Player, net.minecraft.nbt.CompoundTag> reader) {
        this.reader = reader;
    }

    public void invoke(Player player, net.minecraft.nbt.CompoundTag tag) {
        if (reader != null) {
            reader.accept(player, tag);
        }
    }
}