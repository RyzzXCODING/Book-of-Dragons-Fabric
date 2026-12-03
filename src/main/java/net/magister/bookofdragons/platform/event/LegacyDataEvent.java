package net.magister.bookofdragons.platform.event;

import net.minecraft.world.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;

import java.util.function.BiConsumer;

public class LegacyDataEvent {
    private BiConsumer<Player, net.minecraft.nbt.NbtCompound> reader;

    public void register(BiConsumer<Entity, net.minecraftforge.common.capabilities.ForgeCapabilities> consumer) {
        // Fabric doesn't use Forge capabilities, so this is a no-op or uses Fabric's attachment system
    }

    public void registerReader(BiConsumer<Player, net.minecraft.nbt.NbtCompound> reader) {
        this.reader = reader;
    }

    public void invoke(Player player, net.minecraft.nbt.NbtCompound tag) {
        if (reader != null) {
            reader.accept(player, tag);
        }
    }
}