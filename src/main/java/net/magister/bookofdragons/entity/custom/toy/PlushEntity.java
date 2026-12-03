package net.magister.bookofdragons.entity.custom.toy;

import net.magister.bookofdragons.config.ModClientConfig;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.DyeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

import javax.annotation.Nullable;
import java.util.List;

public class PlushEntity extends LivingEntity {
    private static final EntityDataAccessor<org.joml.Quaternionf> ORIENTATION = SynchedEntityData.defineId(PlushEntity.class, EntityDataSerializers.QUATERNION);
    private static final EntityDataAccessor<Byte> COLOR = SynchedEntityData.defineId(PlushEntity.class, EntityDataSerializers.BYTE);
    private static final double GRAVITY = 0.08;
    private static final double AIR_DRAG = 0.98;
    private static final double WATER_DRAG = 0.85;
    private static final double BUOYANCY = 0.03;
    private static final double MIN_BOUNCE = 0.12;
    private static final double HIT_BASE = 0.35;
    private static final double HIT_PER_DAMAGE = 0.06;
    private static final double HIT_MAX = 1.4;
    private static final double HIT_LIFT = 0.45;
    private static final double THROW_MAX = 2.0;
    private static final float HIT_SPIN = 0.9f;
    private static final float SPIN_AIR_KEEP = 0.99f;
    private static final float HELD_SETTLE = 0.3f;
    private static final double REST_SPEED = 0.03;
    private static final float SETTLE_RATE = 0.25f;
    private static final float DRAW_FOLLOW = 0.6f;
    private static final float SQUEAK_VOLUME = 0.7f;
    private static final float SQUEAK_PITCH_SPREAD = 0.3f;
    private static final double SQUEAK_BOUNCE = 0.4;
    private static final double SQUISH_HZ = 4.0;
    private static final double SQUISH_DAMPING = 0.3;
    private static final double SQUISH_LIMIT = 0.45;
    private static final double SQUEEZE_KICK = 9.0;
    private static final double BUMP_KICK = 6.0;
    private static final byte SQUEEZE_EVENT = 70;
    private static final byte BUMP_EVENT = 71;
    private static final byte SQUEAK_EVENT = 72;
    private static final org.joml.Vector3f UP = new org.joml.Vector3f(0.0f, 1.0f, 0.0f);
    private static final String ORIENTATION_KEY = "Orientation";
    private static final String COLOR_KEY = "Color";
    private static final byte UNDYED = -1;
    private final PlushKind kind;
    private final org.joml.Quaternionf orientation = new org.joml.Quaternionf();
    private final org.joml.Vector3f spin = new org.joml.Vector3f();
    private final org.joml.Quaternionf drawn = new org.joml.Quaternionf();
    private final org.joml.Quaternionf drawnO = new org.joml.Quaternionf();
    private boolean drawnSet;
    private float squishO;

    public PlushEntity(EntityType<? extends PlushEntity> type, Level level) {
        super(type, level);
        this.kind = PlushKind.of(type);
        this.getAttribute(Attributes.STEP_HEIGHT).setBaseValue(1.0);
    }

    public PlushKind kind() {
        return this.kind;
    }

    public void place(double x, double y, double z, float yaw) {
        this.setPos(x, y, z);
        this.orientation.rotationY(-yaw * ((float)Math.PI / 180));
        this.entityData.set(ORIENTATION, new org.joml.Quaternionf(this.orientation));
    }

    @Nullable
    public DyeColor color() {
        byte id = this.entityData.get(COLOR);
        return id < 0 ? null : DyeColor.byId(id);
    }

    public void color(@Nullable DyeColor color) {
        this.entityData.set(COLOR, color == null ? (byte)-1 : (byte)color.getId());
    }

    private ItemStack asItem() {
        ItemStack stack = new ItemStack(this.kind.item());
        DyeColor color = this.color();
        if (color != null) {
            stack.getOrCreateTag().putByte(COLOR_KEY, (byte)color.getId());
        }
        return stack;
    }

    public float squish(float partialTick) {
        return 1.0f + Mth.lerp(partialTick, this.squishO, 0.0f);
    }

    @Override
    public void handleEntityEvent(byte id) {
        if (id == SQUEEZE_EVENT) {
            // Squish kick
        } else if (id == BUMP_EVENT) {
            // Bump kick
        } else if (id == SQUEAK_EVENT) {
            this.playSqueak();
        } else {
            super.handleEntityEvent(id);
        }
    }

    public org.joml.Quaternionf orientation(float partialTick) {
        return this.drawnO.slerp(this.drawn, partialTick, new org.joml.Quaternionf());
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(ORIENTATION, new org.joml.Quaternionf());
        this.entityData.define(COLOR, UNDYED);
    }

    @Override
    public void tick() {
        super.tick();
        if (!this.level().isClientSide) {
            return;
        }
        org.joml.Quaternionf told = this.entityData.get(ORIENTATION);
        if (!this.drawnSet) {
            this.drawn.set(told);
            this.drawnSet = true;
        }
        this.drawnO.set(this.drawn);
        this.drawn.slerp(told, 0.6f);
        this.squishO = 0.0f;
    }

    @Override
    public void travel(Vec3 input) {
        if (!this.isControlledByLocalInstance()) {
            return;
        }
        boolean wet = this.isInWater();
        Vec3 before = this.getDeltaMovement().add(0.0, wet ? 0.03 : -0.08, 0.0);
        this.setDeltaMovement(before);
        this.move(MoverType.SELF, before);
        Vec3 after = this.getDeltaMovement();
        double x = after.x;
        double y = after.y;
        double z = after.z;
        boolean struck = false;
        if (this.horizontalCollision) {
            if (x == 0.0 && Math.abs(before.x) > MIN_BOUNCE) {
                x = -before.x * this.kind.restitution();
                struck = true;
            }
            if (z == 0.0 && Math.abs(before.z) > MIN_BOUNCE) {
                z = -before.z * this.kind.restitution();
                struck = true;
            }
        }
        if (this.verticalCollision && y == 0.0 && Math.abs(before.y) > MIN_BOUNCE) {
            y = -before.y * this.kind.restitution();
            struck = true;
        }
        if (struck) {
            float loud = (float)Math.min(1.0, before.length());
            this.level().playSound(null, this.getX(), this.getY(), this.getZ(), SoundEvents.WOOL_FALL, SoundSource.NEUTRAL, loud, 1.0f);
            if (before.length() > 0.4) {
                this.squeak();
            }
            this.level().broadcastEntityEvent(this, BUMP_EVENT);
        }
        if (wet) {
            x *= WATER_DRAG;
            y *= WATER_DRAG;
            z *= WATER_DRAG;
        } else if (this.onGround()) {
            float slip = this.level().getBlockState(this.blockPosition().below()).getBlock().getFriction();
            double grip = this.kind.grip();
            double keep = Mth.clamp(grip + ((double)slip - 0.6) * (1.0 - grip) / 0.4, 0.0, 0.995);
            x *= keep;
            z *= keep;
        } else {
            double keep = 1.0 - 0.02 / this.kind.mass();
            x *= keep;
            y *= keep;
            z *= keep;
        }
        this.setDeltaMovement(x, y, z);
        this.tumble(x, z, struck);
    }

    private void tumble(double x, double z, boolean struck) {
        float rate;
        double ground = Math.sqrt(x * x + z * z);
        if (this.onGround() || struck) {
            if (ground > 0.03 && this.kind.rest() != PlushKind.Rest.FLAT) {
                rate = (float)ground / (this.getBbWidth() * 0.5f);
                this.spin.lerp(new org.joml.Vector3f((float)(z / ground) * rate, 0.0f, (float)(-x / ground) * rate), 0.5f);
            } else {
                this.spin.zero();
                this.settle();
            }
        } else {
            this.spin.mul(SPIN_AIR_KEEP);
        }
        rate = this.spin.length();
        if (rate > 1.0E-4f) {
            this.orientation.premul(new org.joml.Quaternionf().rotationAxis(rate, this.spin.x / rate, this.spin.y / rate, this.spin.z / rate)).normalize();
        }
        if (!this.orientation.equals(this.entityData.get(ORIENTATION), 1.0E-4f)) {
            this.entityData.set(ORIENTATION, new org.joml.Quaternionf(this.orientation));
        }
    }

    private void holdStill() {
        this.spin.zero();
        this.orientation.slerp(new org.joml.Quaternionf(), HELD_SETTLE).normalize();
        if (!this.orientation.equals(this.entityData.get(ORIENTATION), 1.0E-4f)) {
            this.entityData.set(ORIENTATION, new org.joml.Quaternionf(this.orientation));
        }
    }

    private void settle() {
        org.joml.Vector3f up = this.orientation.transformInverse(new org.joml.Vector3f(UP));
        PlushKind.Rest rest = this.kind.rest();
        float ax = rest == PlushKind.Rest.FLAT ? -1.0f : Math.abs(up.x);
        float ay = Math.abs(up.y);
        float az = rest == PlushKind.Rest.ANY ? Math.abs(up.z) : -1.0f;
        org.joml.Vector3f side = ax >= ay && ax >= az ? new org.joml.Vector3f(up.x < 0.0f ? -1.0f : 1.0f, 0.0f, 0.0f) : (ay >= az ? new org.joml.Vector3f(0.0f, up.y < 0.0f ? -1.0f : 1.0f, 0.0f) : new org.joml.Vector3f(0.0f, 0.0f, up.z < 0.0f ? -1.0f : 1.0f));
        org.joml.Quaternionf level = new org.joml.Quaternionf().rotationTo(this.orientation.transform(side), UP);
        this.orientation.premul(new org.joml.Quaternionf().slerp(level, SETTLE_RATE)).normalize();
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        if (this.level().isClientSide || this.isRemoved()) {
            return false;
        }
        if (source.is(DamageTypeTags.BYPASSES_INVULNERABILITY)) {
            this.discard();
            return true;
        }
        Vec3 from = source.getSourcePosition();
        if (from == null) {
            return false;
        }
        Vec3 away = new Vec3(this.getX() - from.x, 0.0, this.getZ() - from.z);
        if (away.lengthSqr() < 1.0E-6) {
            float turn = this.random.nextFloat() * ((float)Math.PI * 2);
            away = new Vec3((double)Mth.cos(turn), 0.0, (double)Mth.sin(turn));
        }
        away = away.normalize();
        double power = Math.min(THROW_MAX, Math.min(HIT_MAX, HIT_BASE + HIT_PER_DAMAGE * amount) / this.kind.mass());
        this.setDeltaMovement(this.getDeltaMovement().scale(0.5).add(away.x * power, power * HIT_LIFT, away.z * power));
        this.hasImpulse = true;
        this.tumbleAlong(away.x, away.z, power);
        this.level().playSound(null, this.getX(), this.getY(), this.getZ(), SoundEvents.WOOL_HIT, SoundSource.NEUTRAL, 1.0f, 1.0f);
        this.squeak();
        this.level().broadcastEntityEvent(this, BUMP_EVENT);
        return true;
    }

    @Override
    public void knockback(double strength, double x, double z) {
        double power = Math.min(THROW_MAX, strength / this.kind.mass());
        super.knockback(power, x, z);
        double length = Math.sqrt(x * x + z * z);
        if (this.level().isClientSide || length < 1.0E-6) {
            return;
        }
        this.tumbleAlong(-x / length, -z / length, power);
        this.squeak();
        this.level().broadcastEntityEvent(this, BUMP_EVENT);
    }

    private void tumbleAlong(double x, double z, double power) {
        float rate = (float)power * HIT_SPIN;
        this.spin.add((float)z * rate, (this.random.nextFloat() - 0.5f) * rate, (float)(-x) * rate);
    }

    private void squeak() {
        if (this.kind.squeakId() != null) {
            this.level().broadcastEntityEvent(this, SQUEAK_EVENT);
        }
    }

    private void playSqueak() {
        SoundEvent sound = this.kind.squeak();
        if (sound == null || !ModClientConfig.SPEC.enablePlushSounds) {
            return;
        }
        this.level().playLocalSound(this.getX(), this.getY(), this.getZ(), sound, SoundSource.NEUTRAL, SQUEAK_VOLUME, this.kind.squeakPitch() + (this.random.nextFloat() - 0.5f) * SQUEAK_PITCH_SPREAD, false);
    }

    @Override
    public boolean causeFallDamage(float distance, float multiplier, DamageSource source) {
        return false;
    }

    @Override
    public boolean canBeAffected(MobEffectInstance effect) {
        return false;
    }

    @Override
    protected float tickHeadTurn(float yRot, float animStep) {
        return animStep;
    }

    @Override
    public InteractionResult interact(Player player, InteractionHand hand) {
        ItemStack held = player.getItemInHand(hand);
        if (this.kind.dyeable() && !player.isShiftKeyDown() && held.getItem() instanceof DyeItem) {
            DyeItem dye = (DyeItem) held.getItem();
            if (dye.getDyeColor() != this.color() && PlushSkins.takes(this.kind, dye.getDyeColor())) {
                if (this.level().isClientSide) {
                    return InteractionResult.SUCCESS;
                }
                this.color(dye.getDyeColor());
                if (!player.isCreative()) {
                    held.shrink(1);
                }
                this.level().playSound(null, this.getX(), this.getY(), this.getZ(), SoundEvents.DYE_USE, SoundSource.NEUTRAL, 1.0f, 1.0f);
                this.level().broadcastEntityEvent(this, SQUEEZE_EVENT);
                return InteractionResult.SUCCESS;
            }
        }
        if (!player.isShiftKeyDown()) {
            if (!this.level().isClientSide) {
                this.squeak();
                this.level().broadcastEntityEvent(this, SQUEEZE_EVENT);
            }
            return InteractionResult.SUCCESS;
        }
        if (this.level().isClientSide) {
            return InteractionResult.SUCCESS;
        }
        ItemStack stack = this.asItem();
        if (!player.getInventory().add(stack)) {
            player.drop(stack, false);
        }
        this.level().playSound(null, this.blockPosition(), SoundEvents.ITEM_PICKUP, SoundSource.NEUTRAL, 0.8f, 1.2f);
        this.discard();
        return InteractionResult.SUCCESS;
    }

    @Override
    public ItemStack getPickResult() {
        return this.asItem();
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putFloat("OrientationX", this.orientation.x);
        tag.putFloat("OrientationY", this.orientation.y);
        tag.putFloat("OrientationZ", this.orientation.z);
        tag.putFloat("OrientationW", this.orientation.w);
        if (this.entityData.get(COLOR) >= 0) {
            tag.putByte(COLOR_KEY, this.entityData.get(COLOR));
        }
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.contains(COLOR_KEY)) {
            this.color(DyeColor.byId(tag.getByte(COLOR_KEY)));
        }
        if (!tag.contains("OrientationW")) {
            return;
        }
        this.orientation.set(tag.getFloat("OrientationX"), tag.getFloat("OrientationY"), tag.getFloat("OrientationZ"), tag.getFloat("OrientationW")).normalize();
        this.entityData.set(ORIENTATION, new org.joml.Quaternionf(this.orientation));
    }

    public String animSpeciesId() {
        return this.kind.model();
    }

    public Iterable<ItemStack> getArmorSlots() {
        return List.of();
    }

    @Override
    public ItemStack getItemBySlot(EquipmentSlot slot) {
        return ItemStack.EMPTY;
    }

    @Override
    public void setItemSlot(EquipmentSlot slot, ItemStack stack) {
    }

    @Override
    public net.minecraft.world.entity.HumanoidArm getMainArm() {
        return net.minecraft.world.entity.HumanoidArm.RIGHT;
    }
}