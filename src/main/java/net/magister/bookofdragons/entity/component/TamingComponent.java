package net.magister.bookofdragons.entity.component;

import net.magister.bookofdragons.entity.base.dragon.DragonBase;
import net.minecraft.world.entity.player.Player;

import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;

public class TamingComponent implements IFaunaComponent {
    private final DragonBase entity;
    private boolean isTame = false;
    private UUID ownerUUID = null;
    private int tamingProgress = 0;
    private int tamingMaxProgress = 100;
    private UUID tamingPlayerUUID = null;
    private int tamingPlayerTimer = 0;

    public TamingComponent(DragonBase entity) {
        this.entity = entity;
    }

    public boolean isTame() {
        return isTame;
    }

    public void setTame(boolean tame) {
        this.isTame = tame;
    }

    public UUID getOwnerUUID() {
        return ownerUUID;
    }

    public void setOwnerUUID(UUID ownerUUID) {
        this.ownerUUID = ownerUUID;
    }

    public int getTamingProgress() {
        return tamingProgress;
    }

    public void setTamingProgress(int progress) {
        this.tamingProgress = Math.max(0, Math.min(tamingMaxProgress, progress));
    }

    public int getTamingMaxProgress() {
        return tamingMaxProgress;
    }

    public UUID getTamingPlayerUUID() {
        return tamingPlayerUUID;
    }

    public void setTamingPlayerUUID(UUID playerUUID) {
        this.tamingPlayerUUID = playerUUID;
        this.tamingPlayerTimer = 0;
    }

    public int getTamingPlayerTimer() {
        return tamingPlayerTimer;
    }

    public void incrementTamingPlayerTimer() {
        this.tamingPlayerTimer++;
    }

    public boolean canBeTamedBy(Player player) {
        return !isTame && tamingPlayerUUID == null;
    }

    @Override
    public void onAdd() {
    }

    @Override
    public void onRemove() {
    }

    @Override
    public void tick() {
        if (tamingPlayerUUID != null) {
            tamingPlayerTimer++;
            if (tamingPlayerTimer >= 600) { // 30 seconds
                // Complete taming
                isTame = true;
                ownerUUID = tamingPlayerUUID;
                tamingPlayerUUID = null;
                tamingPlayerTimer = 0;
                tamingProgress = tamingMaxProgress;
            }
        }
    }

    @Override
    public void onSync() {
    }
}