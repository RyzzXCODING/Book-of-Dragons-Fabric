package net.magister.bookofdragons.entity.component;

import net.magister.bookofdragons.entity.base.dragon.DragonBase;
import net.minecraft.world.entity.item.ItemEntity;

public class FeedingComponent implements IFaunaComponent {
    private final DragonBase entity;
    private boolean isEating = false;
    private ItemEntity eatingFood = null;
    private int eatTimer = 0;
    private int eatDuration = 40; // 2 seconds

    public FeedingComponent(DragonBase entity) {
        this.entity = entity;
    }

    public boolean isEating() {
        return isEating;
    }

    public void startEating(ItemEntity foodItem) {
        this.isEating = true;
        this.eatingFood = foodItem;
        this.eatTimer = 0;
    }

    public void startEatingCarried() {
        this.isEating = true;
        this.eatTimer = 0;
    }

    public void stopEating() {
        this.isEating = false;
        this.eatingFood = null;
        this.eatTimer = 0;
    }

    public int getEatTimer() {
        return eatTimer;
    }

    public int getEatDuration() {
        return eatDuration;
    }

    @Override
    public void onAdd() {
    }

    @Override
    public void onRemove() {
    }

    @Override
    public void tick() {
        if (isEating) {
            eatTimer++;
            if (eatTimer >= eatDuration) {
                stopEating();
            }
        }
    }

    @Override
    public void onSync() {
    }
}