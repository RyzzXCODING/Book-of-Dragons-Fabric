package net.magister.bookofdragons.entity.component;

import net.magister.bookofdragons.entity.base.dragon.DragonBase;
import net.minecraft.world.item.ItemStack;

public class PaintComponent implements IFaunaComponent {
    private final DragonBase entity;
    private int paintColor = -1; // -1 means no paint
    private boolean keepsFromDespawn = true;
    private int lastsTicks = 6000; // 5 minutes
    private int currentTicks = 0;
    private boolean tracked = true;

    public PaintComponent(DragonBase entity) {
        this.entity = entity;
    }

    public int getPaintColor() {
        return paintColor;
    }

    public void setPaintColor(int color) {
        this.paintColor = color;
        this.currentTicks = 0;
    }

    public void clearPaint() {
        this.paintColor = -1;
        this.currentTicks = 0;
    }

    public boolean hasPaint() {
        return paintColor != -1;
    }

    public boolean keepsFromDespawn() {
        return keepsFromDespawn;
    }

    public int getLastsTicks() {
        return lastsTicks;
    }

    public int getCurrentTicks() {
        return currentTicks;
    }

    public boolean isTracked() {
        return tracked;
    }

    public void tick() {
        if (hasPaint()) {
            currentTicks++;
            if (currentTicks >= lastsTicks) {
                clearPaint();
            }
        }
    }

    public boolean applyPaint(ItemStack paintItem) {
        // Extract color from paint item
        int color = extractColor(paintItem);
        if (color != -1) {
            setPaintColor(color);
            return true;
        }
        return false;
    }

    private int extractColor(ItemStack stack) {
        // Default implementation - extract from NBT or item color
        if (stack.hasTag() && stack.getTag().contains("CustomModelData")) {
            return stack.getTag().getInt("CustomModelData");
        }
        return -1;
    }

    @Override
    public void onAdd() {
    }

    @Override
    public void onRemove() {
    }

    @Override
    public void onSync() {
    }
}