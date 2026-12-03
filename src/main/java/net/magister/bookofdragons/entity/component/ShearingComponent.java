package net.magister.bookofdragons.entity.component;

import net.magister.bookofdragons.entity.base.dragon.DragonBase;

public class ShearingComponent implements IFaunaComponent {
    private final DragonBase entity;
    private int shearingCooldownTicks = 0;
    private boolean canShear = true;

    public ShearingComponent(DragonBase entity) {
        this.entity = entity;
    }

    public int getShearingCooldownTicks() {
        return shearingCooldownTicks;
    }

    public void setShearingCooldownTicks(int ticks) {
        this.shearingCooldownTicks = ticks;
    }

    public boolean canShear() {
        return canShear && shearingCooldownTicks <= 0;
    }

    public void startShearingCooldown(int ticks) {
        this.shearingCooldownTicks = ticks;
    }

    public boolean isShearable() {
        return canShear;
    }

    @Override
    public void onAdd() {
    }

    @Override
    public void onRemove() {
    }

    @Override
    public void tick() {
        if (shearingCooldownTicks > 0) {
            shearingCooldownTicks--;
        }
    }

    @Override
    public void onSync() {
    }
}