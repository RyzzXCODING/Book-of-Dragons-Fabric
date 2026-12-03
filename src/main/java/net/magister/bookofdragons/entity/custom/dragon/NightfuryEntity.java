package net.magister.bookofdragons.entity.custom.dragon;

import net.magister.bookofdragons.entity.base.dragon.DragonBase;
import net.magister.bookofdragons.entity.component.FaunaComponentRegistry;
import net.magister.bookofdragons.entity.component.TamingComponent;
import net.magister.bookofdragons.entity.component.RidingComponent;
import net.magister.bookofdragons.entity.data.DragonType;
import net.magister.bookofdragons.item.ModItems;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

public class NightfuryEntity extends DragonBase {
    private int diveStartSoundTicks = 0;
    private int continuousDiveTicks = 0;
    public static final int MIN_DIVE_TICKS_FOR_SOUND = 20;
    public static final int DIVE_START_DURATION_TICKS = 60;

    public int getDiveStartSoundTicks() {
        return this.diveStartSoundTicks;
    }

    public void setDiveStartSoundTicks(int ticks) {
        this.diveStartSoundTicks = ticks;
    }

    public int getContinuousDiveTicks() {
        return this.continuousDiveTicks;
    }

    public void setContinuousDiveTicks(int ticks) {
        this.continuousDiveTicks = ticks;
    }

    public NightfuryEntity(EntityType<? extends TamableAnimal> entityType, Level level) {
        super(entityType, level);
    }

    public static AttributeSupplier.Builder setAttributes() {
        return createAttributes();
    }

    @Override
    protected void registerComponents() {
        // Species-specific component registration would go here
    }

    @Override
    protected void registerJawsAndBreath(FaunaComponentRegistry registry) {
        // Register attack components
    }

    public boolean isDiving() {
        if (!this.isFlying()) {
            return false;
        }
        Vec3 vel = this.getDeltaMovement();
        double total = vel.length();
        return total > 0.01 && vel.y / total < -0.94;
    }

    @Override
    public DragonType getDragonType() {
        return DragonType.NIGHTFURY;
    }

    @Override
    public ItemStack getScaleItem() {
        return new ItemStack(ModItems.NIGHTFURY_SCALES.get());
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        if (source.is(DamageTypeTags.IS_LIGHTNING)) {
            return false;
        }
        return super.hurt(source, amount);
    }
}