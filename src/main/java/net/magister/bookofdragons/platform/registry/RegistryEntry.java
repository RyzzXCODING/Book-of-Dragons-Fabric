package net.magister.bookofdragons.platform.registry;

import net.minecraft.resources.ResourceLocation;

public interface RegistryEntry<T> {
    T get();
    ResourceLocation id();
}