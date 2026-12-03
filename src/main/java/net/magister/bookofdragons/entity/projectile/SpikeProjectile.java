package net.magister.bookofdragons.entity.projectile;

import net.magister.bookofdragons.entity.ModEntities;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

public class SpikeProjectile extends AbstractArrow {
    public SpikeProjectile(EntityType<? extends AbstractArrow> entityType, Level level) {
        super(entityType, level);
    }

    public SpikeProjectile(Level level, LivingEntity shooter) {
        super(ModEntities.SPIKE_PROJECTILE.get(), level);
        this.setPos(shooter.getX(), shooter.getEyeY() - 0.1f, shooter.getZ());
        this.setOwner(shooter);
        if (shooter instanceof Player) {
            this.pickup = AbstractArrow.Pickup.ALLOWED;
        }
    }

    @Override
    public void tick() {
        super.tick();
        if (!this.level().isClientSide() || this.inGround) {
            return;
        }
        Vec3 v = this.getDeltaMovement();
        this.level().addParticle(ParticleTypes.CRIT, this.getX() - v.x * 0.5, this.getY() - v.y * 0.5, this.getZ() - v.z * 0.5, -v.x * 0.15, -v.y * 0.15, -v.z * 0.15);
    }

    @Override
    protected ItemStack getPickupItem() {
        return ItemStack.EMPTY;
    }

    @Override
    protected ItemStack getDefaultPickupItem() {
        return new ItemStack(Items.ARROW);
    }

    @Override
    protected boolean canHitEntity(Entity target) {
        Entity owner = this.getOwner();
        if (owner != null && bodyOf(target) == bodyOf(owner)) {
            return false;
        }
        return super.canHitEntity(target);
    }

    private static Entity bodyOf(Entity entity) {
        Entity whole = entity;
        // Simplified - in a full implementation, this would check for multi-part entities
        return whole.getRootVehicle();
    }
}