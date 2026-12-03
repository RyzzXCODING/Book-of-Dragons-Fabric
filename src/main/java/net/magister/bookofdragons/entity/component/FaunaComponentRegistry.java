package net.magister.bookofdragons.entity.component;

import net.magister.bookofdragons.entity.base.dragon.DragonBase;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

public class FaunaComponentRegistry {
    private final Map<Class<?>, IFaunaComponent> components = new HashMap<>();
    private final DragonBase entity;

    public FaunaComponentRegistry(DragonBase entity) {
        this.entity = entity;
    }

    public <T extends IFaunaComponent> void register(Class<T> clazz, Supplier<T> supplier) {
        T component = supplier.get();
        components.put(clazz, component);
        component.onAdd();
    }

    public <T extends IFaunaComponent> void register(T component) {
        components.put(component.getClass(), component);
        component.onAdd();
    }

    @SuppressWarnings("unchecked")
    public <T extends IFaunaComponent> T get(Class<T> clazz) {
        return (T) components.get(clazz);
    }

    public boolean has(Class<? extends IFaunaComponent> clazz) {
        return components.containsKey(clazz);
    }

    public void tickAll() {
        for (IFaunaComponent component : components.values()) {
            component.tick();
        }
    }

    public void syncAll() {
        for (IFaunaComponent component : components.values()) {
            component.onSync();
        }
    }

    public void removeAll() {
        for (IFaunaComponent component : components.values()) {
            component.onRemove();
        }
        components.clear();
    }
}