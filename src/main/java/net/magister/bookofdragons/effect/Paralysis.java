package net.magister.bookofdragons.effect;

import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.phys.Vec3;

public final class Paralysis {
    public static final TagKey<EntityType<?>> IMMUNE = TagKey.create(ResourceKey.createRegistryKey(Registries.ENTITY_TYPE), ResourceLocation.fromNamespaceAndPath("bookofdragons", "paralysis_immune"));
    private static final String IMMUNE_UNTIL = "bookofdragons:paralysis_immune_until";
    private static final String HELD_AI = "bookofdragons:paralysis_held_ai";

    private Paralysis() {
    }

    public static boolean is(LivingEntity entity) {
        return entity.hasEffect(ModEffects.PARALYSIS.get());
    }

    public static boolean is(MobEffectInstance instance) {
        return instance != null && instance.is(ModEffects.PARALYSIS.get());
    }

    public static boolean mayTake(LivingEntity target) {
        if (target.getType().is(IMMUNE)) {
            return false;
        }
        return target.level().getGameTime() >= target.getPersistentData().getLong(IMMUNE_UNTIL);
    }

    public static void take(LivingEntity target, int durationTicks) {
        CompoundTag data = target.getPersistentData();
        data.putLong(IMMUNE_UNTIL, immuneUntil(target.level().getGameTime(), durationTicks));
        Vec3 velocity = target.getDeltaMovement();
        target.setDeltaMovement(0.0, Math.min(velocity.y, 0.0), 0.0);
        target.hurtMarked = true;
        target.stopUsingItem();
        if (target instanceof Mob) {
            Mob mob = (Mob) target;
            if (!mob.isNoAi()) {
                mob.setNoAi(true);
                data.putBoolean(HELD_AI, true);
            }
        }
    }

    public static void release(LivingEntity entity) {
        CompoundTag data = entity.getPersistentData();
        if (!data.getBoolean(HELD_AI)) {
            return;
        }
        data.remove(HELD_AI);
        if (entity instanceof Mob) {
            Mob mob = (Mob) entity;
            mob.setNoAi(false);
        }
    }

    public static void releaseIfOver(LivingEntity entity) {
        if (!is(entity)) {
            release(entity);
        }
    }

    static long immuneUntil(long now, int durationTicks) {
        return now + 2L * durationTicks;
    }

    public static boolean byParalysed(DamageSource source) {
        Entity entity = source.getEntity();
        return entity instanceof LivingEntity && is((LivingEntity) entity);
    }

    public static boolean sentByParalysed(Entity entity) {
        Entity entity2;
        return entity instanceof Projectile && (entity2 = ((Projectile) entity).getOwner()) instanceof LivingEntity && is((LivingEntity) entity2);
    }

    public static void stopJump(LivingEntity entity) {
        Vec3 velocity = entity.getDeltaMovement();
        entity.setDeltaMovement(velocity.x, Math.min(velocity.y, 0.0), velocity.z);
    }
}