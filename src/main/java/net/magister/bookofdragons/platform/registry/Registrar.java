package net.magister.bookofdragons.platform.registry;

import java.util.function.Supplier;

public interface Registrar<T> {
    <V extends T> RegistryEntry<V> register(String name, Supplier<V> supplier);
    <V extends T> RegistryEntry<V> register(String name, V value);
}