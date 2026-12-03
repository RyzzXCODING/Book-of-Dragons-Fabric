package net.magister.bookofdragons.entity.base.dragon;

import net.minecraft.world.entity.Entity;

public class FaunaPartEntity extends Entity {
    public String partName;

    public FaunaPartEntity(EntityType<?> type, Level level, String partName) {
        super(type, level);
        this.partName = partName;
    }

    public String partName() {
        return partName;
    }
}