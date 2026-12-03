package net.magister.bookofdragons.datagen.data;

import net.magister.bookofdragons.entity.data.DragonType;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.StringTag;
import net.minecraft.nbt.Tag;
import net.minecraft.server.MinecraftServer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.Level;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class DragonRegistryData {
    private final MinecraftServer server;
    private final Map<UUID, Stored> storedDragons = new ConcurrentHashMap<>();

    public DragonRegistryData(MinecraftServer server) {
        this.server = server;
    }

    public static DragonRegistryData get(MinecraftServer server) {
        return new DragonRegistryData(server);
    }

    public List<Stored> storedOf(UUID playerUUID) {
        List<Stored> result = new ArrayList<>();
        for (Stored stored : storedDragons.values()) {
            if (stored.ownerUUID != null && stored.ownerUUID.equals(playerUUID)) {
                result.add(stored);
            }
        }
        return result;
    }

    public Stored getDragon(UUID dragonUUID) {
        return storedDragons.get(dragonUUID);
    }

    public boolean isStored(UUID dragonUUID) {
        return storedDragons.containsKey(dragonUUID);
    }

    public void store(Stored stored) {
        storedDragons.put(stored.dragonUUID, stored);
    }

    public Stored take(UUID dragonUUID) {
        return storedDragons.remove(dragonUUID);
    }

    public void moved(UUID dragonUUID, net.minecraft.core.BlockPos pos, net.minecraft.core.registries.Registries.Registries registries) {
        Stored stored = storedDragons.get(dragonUUID);
        if (stored != null) {
            // Update position
        }
    }

    public static class Stored {
        public final UUID dragonUUID;
        public final UUID ownerUUID;
        public final String name;
        public final CompoundTag body;

        public Stored(UUID dragonUUID, UUID ownerUUID, String name, CompoundTag body) {
            this.dragonUUID = dragonUUID;
            this.ownerUUID = ownerUUID;
            this.name = name;
            this.body = body;
        }

        public UUID dragon() {
            return dragonUUID;
        }

        public String name() {
            return name;
        }
    }
}