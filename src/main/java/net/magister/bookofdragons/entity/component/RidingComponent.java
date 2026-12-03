package net.magister.bookofdragons.entity.component;

import net.magister.bookofdragons.entity.base.dragon.DragonBase;
import net.minecraft.world.entity.LivingEntity;

public class RidingComponent implements IFaunaComponent {
    private final DragonBase entity;
    private boolean isSaddled = false;
    private boolean hasChest = false;
    private boolean canRide = true;

    public RidingComponent(DragonBase entity) {
        this.entity = entity;
    }

    public boolean isSaddled() {
        return isSaddled;
    }

    public void setSaddled(boolean saddled) {
        this.isSaddled = saddled;
    }

    public boolean hasChest() {
        return hasChest;
    }

    public void setHasChest(boolean hasChest) {
        this.hasChest = hasChest;
    }

    public boolean canRide() {
        return canRide && isSaddled && entity.isTame();
    }

    public void setCanRide(boolean canRide) {
        this.canRide = canRide;
    }

    public boolean isRiddenBy(LivingEntity rider) {
        return entity.getControllingPassenger() == rider;
    }

    @Override
    public void onAdd() {
    }

    @Override
    public void onRemove() {
    }

    @Override
    public void tick() {
    }

    @Override
    public void onSync() {
    }
}