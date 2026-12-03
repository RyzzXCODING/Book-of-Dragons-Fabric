package net.magister.bookofdragons.platform.registry;

import net.minecraft.util.Identifier;

public interface RegistryEntry<T> {
    T get();
    Identifier id();
}