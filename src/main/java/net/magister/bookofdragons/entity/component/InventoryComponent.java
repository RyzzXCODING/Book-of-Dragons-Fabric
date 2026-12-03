package net.magister.bookofdragons.entity.component;

import net.magister.bookofdragons.entity.base.dragon.DragonBase;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Player;

public class InventoryComponent implements IFaunaComponent {
    private final DragonBase entity;
    private final SimpleContainer inventory;
    private boolean hasChest = false;

    public InventoryComponent(DragonBase entity) {
        this.entity = entity;
        this.inventory = new SimpleContainer(27);
    }

    public SimpleContainer getInventory() {
        return inventory;
    }

    public boolean hasChest() {
        return hasChest;
    }

    public void setHasChest(boolean hasChest) {
        this.hasChest = hasChest;
    }

    public void openGui(Player player) {
        // Open dragon inventory GUI
    }

    public void dropSaddle() {
        // Drop saddle item
    }

    public void dropEquipment() {
        // Drop equipment items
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