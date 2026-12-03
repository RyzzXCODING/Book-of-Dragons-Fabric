package net.magister.bookofdragons.entity.projectile;

import net.magister.bookofdragons.entity.ModEntities;
import net.magister.bookofdragons.entity.base.dragon.DragonBase;
import net.magister.bookofdragons.entity.component.PaintComponent;
import net.magister.bookofdragons.item.ModItems;
import net.magister.bookofdragons.item.custom.PaintballItem;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import org.joml.Vector3f;

public class PaintballEntity extends ThrowableItemProjectile {
    private static final byte BURST = 3;
    private static final int BURST_PARTICLES = 10;

    public PaintballEntity(EntityType<? extends PaintballEntity> type, Level level) {
        super(type, level);
    }

    public PaintballEntity(Level level, LivingEntity thrower) {
        super(ModEntities.PAINTBALL.get(), thrower, level);
    }

    @Override
    protected Item getDefaultItem() {
        return ModItems.PAINTBALL.get();
    }

    @Override
    protected void onHitEntity(EntityHitResult result) {
        super.onHitEntity(result);
        if (this.level().isClientSide()) {
            return;
        }
        Entity hit = result.getEntity();
        // Simplified - in a full implementation, this would check for multi-part entities
        if (hit instanceof DragonBase) {
            DragonBase dragon = (DragonBase) hit;
            PaintComponent.of(dragon).paint(this.getItem(), this.getOwner());
        }
    }

    @Override
    protected void onHit(HitResult result) {
        super.onHit(result);
        if (!this.level().isClientSide()) {
            this.level().broadcastEntityEvent(this, BURST);
            this.discard();
        }
    }

    @Override
    public void handleEntityEvent(byte id) {
        if (id != BURST) {
            super.handleEntityEvent(id);
            return;
        }
        int rgb = PaintballItem.rgb(this.getItem());
        Vector3f colour = new Vector3f((float)(rgb >> 16 & 0xFF) / 255.0f, (float)(rgb >> 8 & 0xFF) / 255.0f, (float)(rgb & 0xFF) / 255.0f);
        for (int i = 0; i < BURST_PARTICLES; ++i) {
            this.level().addParticle(new DustParticleOptions(colour, 1.2f), this.getX(), this.getY(), this.getZ(), (this.random.nextDouble() - 0.5) * 0.2, this.random.nextDouble() * 0.15, (this.random.nextDouble() - 0.5) * 0.2);
        }
    }
}