package net.magister.bookofdragons.effect;

import net.minecraft.registry.Registries;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.registry.RegistryKey;
import net.minecraft.util.Identifier;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.util.math.Vec3d;

public final class Paralysis {
    public static final TagKey<EntityType<?>> IMMUNE = TagKey.create(RegistryKey.createRegistryKey(Registries.ENTITY_TYPE), Identifier.of("bookofdragons", "paralysis_immune"));
    private static final String IMMUNE_UNTIL = "bookofdragons:paralysis_immune_until";
    private static final String HELD_AI = "bookofdragons:paralysis_held_ai";

    private Paralysis() {
    }

    public static boolean is(LivingEntity entity) {
        return entity.hasEffect(ModEffects.PARALYSIS.get());
    }

    public static boolean is(StatusEffectInstance instance) {
        return instance != null && instance.is(ModEffects.PARALYSIS.get());
    }

    public static boolean mayTake(LivingEntity target) {
        if (target.getType().is(IMMUNE)) {
            return false;
        }
        return target.getWorld().getTime() >= target.getPersistentData().getLong(IMMUNE_UNTIL);
    }

    public static void take(LivingEntity target, int durationTicks) {
        NbtCompound data = target.getPersistentData();
        data.putLong(IMMUNE_UNTIL, immuneUntil(target.getWorld().getTime(), durationTicks));
        Vec3d velocity = target.getVelocity();
        target.setVelocity(0.0, Math.min(velocity.y, 0.0), 0.0);
        target.hurtMarked = true;
        target.stopUsingItem();
        if (target instanceof LivingEntity) {
            LivingEntity mob = (LivingEntity) target;
            if (!mob.hasNoAi()) {
                mob.setNoAi(true);
                data.putBoolean(HELD_AI, true);
            }
        }
    }

    public static void release(LivingEntity entity) {
        NbtCompound data = entity.getPersistentData();
        if (!data.getBoolean(HELD_AI)) {
            return;
        }
        data.remove(HELD_AI);
        if (entity instanceof LivingEntity) {
            LivingEntity mob = (LivingEntity) entity;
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
        Entity entity = source.getAttacker();
        return entity instanceof LivingEntity && is((LivingEntity) entity);
    }

    public static boolean sentByParalysed(Entity entity) {
        Entity entity2;
        return entity instanceof ProjectileEntity && (entity2 = ((ProjectileEntity) entity).getOwner()) instanceof LivingEntity && is((LivingEntity) entity2);
    }

    public static void stopJump(LivingEntity entity) {
        Vec3d velocity = entity.getVelocity();
        entity.setVelocity(velocity.x, Math.min(velocity.y, 0.0), velocity.z);
    }
}