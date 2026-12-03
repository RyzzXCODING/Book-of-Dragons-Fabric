package net.magister.bookofdragons.entity.component;

import net.magister.bookofdragons.entity.base.dragon.DragonBase;
import java.util.UUID;

public class RegistryComponent implements IFaunaComponent {
    private final DragonBase entity;
    private boolean registered = false;

    public RegistryComponent(DragonBase entity) {
        this.entity = entity;
    }

    public boolean isRegistered() {
        return registered;
    }

    public void setRegistered(boolean registered) {
        this.registered = registered;
    }

    public void removeFromRegistry() {
        this.registered = false;
    }

    public void removeFromRegistry(UUID was) {
        this.registered = false;
    }

    public void handedOver(UUID was) {
        this.registered = true;
    }

    @Override
    public void onAdd() {
    }

    @Override
    public void onRemove() {
        removeFromRegistry();
    }

    @Override
    public void tick() {
    }

    @Override
    public void onSync() {
    }
}