package net.magister.bookofdragons.entity.base.dragon;

import net.magister.bookofdragons.advancement.DragonMilestones;
import net.magister.bookofdragons.ai.DragonAIComponent;
import net.magister.bookofdragons.compat.PathCosts;
import net.magister.bookofdragons.datagen.data.DragonRegistryData;
import net.magister.bookofdragons.discovery.DiscoveryManager;
import net.magister.bookofdragons.effect.Paralysis;
import net.magister.bookofdragons.entity.component.*;
import net.magister.bookofdragons.entity.component.FaunaComponentRegistry;
import net.magister.bookofdragons.entity.component.InteractionHandlers.*;
import net.magister.bookofdragons.entity.component.InteractionHandlers.TamingInteractionHandler;
import net.magister.bookofdragons.entity.component.locomotion.LocomotionComponent;
import net.magister.bookofdragons.entity.component.locomotion.LocomotionMode;
import net.magister.bookofdragons.entity.component.state.AnimationStateComponent;
import net.magister.bookofdragons.entity.data.DragonType;
import net.magister.bookofdragons.entity.data.PartWounds;
import net.magister.bookofdragons.entity.genetics.GeneticsComponent;
import net.magister.bookofdragons.entity.rendering.ArmPose;
import net.magister.bookofdragons.entity.rendering.DynamicTextureComponent;
import net.magister.bookofdragons.item.custom.BookOfDragonsItem;
import net.magister.bookofdragons.item.custom.RattlestaffItem;
import net.magister.bookofdragons.network.ControlNetwork;
import net.magister.bookofdragons.network.Strip;
import net.magister.bookofdragons.network.message.BookStripMessage;
import net.magister.bookofdragons.sound.RefusalTelegraph;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializer;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.TagKey;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Supplier;

public abstract class DragonBase extends TamableAnimal {
    public static final float DRAGON_SWIM = 0.6f;
    private static final EntityDataAccessor<Boolean> DATA_AWAITING_TAMING_RITUAL = SynchedEntityData.defineId(DragonBase.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Integer> DATA_TAMING_RITUAL_TIMER = SynchedEntityData.defineId(DragonBase.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Boolean> DATA_TAMING_RITUAL_COMPLETED = SynchedEntityData.defineId(DragonBase.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Integer> DATA_SHEARING_COOLDOWN_TICKS = SynchedEntityData.defineId(DragonBase.class, EntityDataSerializers.INT);
    public static final TagKey<Item> STAPLE = TagKey.create(ResourceKey.createRegistryKey(Registries.ITEM), ResourceLocation.fromNamespaceAndPath("bookofdragons", "dragon_food"));
    private static final EntityDataAccessor<Boolean> DATA_WOUND_GROUNDED = SynchedEntityData.defineId(DragonBase.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Boolean> DATA_HAS_CHEST = SynchedEntityData.defineId(DragonBase.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Boolean> DATA_IS_SADDLED = SynchedEntityData.defineId(DragonBase.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Integer> DATA_PAINT = SynchedEntityData.defineId(DragonBase.class, EntityDataSerializers.INT);
    public static final int NO_PAINT = -1;

    // Component system
    private final FaunaComponentRegistry componentRegistry;
    private final DragonAIComponent aiComponent;
    private final LocomotionComponent locomotionComponent;
    private final AnimationStateComponent animationStateComponent;

    // Entity state
    private float woundDamage = 0.0f;
    private int woundGroundedTicks = 0;
    private boolean wasFlying = false;
    private boolean wasDodging = false;
    private final Set<UUID> refusedOnTheGround = new HashSet<>();
    private static final int GROUND_REFUSAL_TICKS = 20;
    private static final double GROUND_REFUSAL_REACH = 3.0;

    private final TamingInteractionHandler touchHandler;

    public static final List<Supplier<net.magister.bookofdragons.entity.component.interaction.IFaunaInteractionHandler>> FIRST_HANDLERS = new CopyOnWriteArrayList<>();

    public DragonBase(EntityType<? extends TamableAnimal> entityType, Level level) {
        super(entityType, level);
        this.componentRegistry = new FaunaComponentRegistry(this);
        this.aiComponent = new DragonAIComponent(this);
        this.locomotionComponent = new LocomotionComponent(this);
        this.animationStateComponent = new AnimationStateComponent(this);
        this.touchHandler = new TamingInteractionHandler();

        // Register core components
        registerCoreComponents();

        PathCosts.applyDragon((Mob) this);
    }

    private void registerCoreComponents() {
        componentRegistry.register(InventoryComponent.class, () -> new InventoryComponent(this));
        componentRegistry.register(TamingComponent.class, () -> new TamingComponent(this));
        componentRegistry.register(FeedingComponent.class, () -> new FeedingComponent(this));
        componentRegistry.register(RegistryComponent.class, () -> new RegistryComponent(this));
        componentRegistry.register(ShearingComponent.class, () -> new ShearingComponent(this));
        componentRegistry.register(PaintComponent.class, () -> new PaintComponent(this));
        componentRegistry.register(RidingComponent.class, () -> new RidingComponent(this));
        componentRegistry.register(LocomotionComponent.class, () -> locomotionComponent);
        componentRegistry.register(AnimationStateComponent.class, () -> animationStateComponent);
        componentRegistry.register(DragonAIComponent.class, () -> aiComponent);
        componentRegistry.register(GeneticsComponent.class, () -> new GeneticsComponent(this));
        componentRegistry.register(DynamicTextureComponent.class, () -> new DynamicTextureComponent(this));
    }

    public FaunaComponentRegistry getComponentRegistry() {
        return componentRegistry;
    }

    public DragonAIComponent getAIComponent() {
        return aiComponent;
    }

    public LocomotionComponent getLocomotionComponent() {
        return locomotionComponent;
    }

    public AnimationStateComponent getAnimationStateComponent() {
        return animationStateComponent;
    }

    @Override
    public void tick() {
        super.tick();

        // Tick all components
        componentRegistry.tickAll();

        // Update animation state from locomotion
        animationStateComponent.updateFromLocomotion(locomotionComponent);

        // Server-side logic
        if (!level().isClientSide()) {
            tickRideMilestones();
            tickWound();
            if (tickCount % 20 == 0) {
                refuseOnTheGround();
            }
        }
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(DATA_AWAITING_TAMING_RITUAL, false);
        this.entityData.define(DATA_TAMING_RITUAL_TIMER, 0);
        this.entityData.define(DATA_TAMING_RITUAL_COMPLETED, false);
        this.entityData.define(DATA_SHEARING_COOLDOWN_TICKS, 0);
        this.entityData.define(DATA_HAS_CHEST, false);
        this.entityData.define(DATA_IS_SADDLED, false);
        this.entityData.define(DATA_WOUND_GROUNDED, false);
        this.entityData.define(DATA_PAINT, NO_PAINT);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putFloat("WoundDamage", this.woundDamage);
        tag.putInt("WoundGroundedTicks", this.isGroundedByWound() ? this.woundGroundedTicks : 0);

        // Save genetics
        GeneticsComponent genetics = componentRegistry.get(GeneticsComponent.class);
        if (genetics != null) {
            genetics.saveToNBT(tag);
        }
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        this.woundDamage = tag.getFloat("WoundDamage");
        this.woundGroundedTicks = tag.getInt("WoundGroundedTicks");
        this.entityData.set(DATA_WOUND_GROUNDED, this.woundGroundedTicks > 0);

        // Load genetics
        GeneticsComponent genetics = componentRegistry.get(GeneticsComponent.class);
        if (genetics != null) {
            genetics.loadFromNBT(tag);
        }
    }

    public static net.minecraft.world.entity.ai.attributes.AttributeSupplier.Builder createAttributes() {
        return TamableAnimal.createMobAttributes()
            .add(net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH, 50.0)
            .add(net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED, 0.3)
            .add(net.minecraft.world.entity.ai.attributes.Attributes.FLYING_SPEED, 0.6)
            .add(net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE, 8.0)
            .add(net.minecraft.world.entity.ai.attributes.Attributes.FOLLOW_RANGE, 48.0);
    }

    public abstract DragonType getDragonType();

    public String speciesId() {
        return this.getDragonType().getSerializedName();
    }

    public ItemStack getScaleItem() {
        return ItemStack.EMPTY;
    }

    @Nullable
    @Override
    public AgeableMob getBreedOffspring(ServerLevel serverLevel, AgeableMob ageableMob) {
        return null;
    }

    public boolean isFavoriteFood(ItemStack stack) {
        return false;
    }

    public boolean isSpecialFood(ItemStack stack) {
        return false;
    }

    public boolean isGeneralFood(ItemStack stack) {
        if (stack.isEmpty()) {
            return false;
        }
        if (stack.is(STAPLE)) {
            return true;
        }
        return false;
    }

    public boolean isDislikedFood(ItemStack stack) {
        return false;
    }

    public boolean isFood(ItemStack stack) {
        return !this.isDislikedFood(stack) && (this.isFavoriteFood(stack) || this.isSpecialFood(stack) || this.isGeneralFood(stack));
    }

    public void refuse(Player who, ItemStack stack) {
        if (!(who instanceof ServerPlayer)) {
            return;
        }
        ServerPlayer player = (ServerPlayer) who;
        RefusalTelegraph.emit(this);
        String item = BuiltInRegistries.ITEM.getKey(stack.getItem()).toString();
        DiscoveryManager.learn(player, this.getDragonType(), "dislike:" + item);
        ControlNetwork.sendToPlayer(new BookStripMessage(this.getId(), "refuses", item), player);
    }

    public boolean isParalysed() {
        return Paralysis.is(this);
    }

    public void applyMove(@Nullable MoveIntent intent) {
        super.move(Entity.MoveEvent.MOVE, this.getDeltaMovement());
    }

    public boolean isModeAvailable(LocomotionMode mode) {
        if (mode == LocomotionMode.FLY && this.isParalysed() && !this.isFlying()) {
            return false;
        }
        if (mode == LocomotionMode.FLY && this.isGroundedByWound()) {
            return false;
        }
        return true;
    }

    protected void registerJawsAndBreath(net.magister.bookofdragons.entity.component.FaunaComponentRegistry registry) {
        // Register attack components - overridden by subclasses
    }

    protected abstract void registerComponents();

    public interface MoveIntent {}

    public boolean isGroundedByWound() {
        return this.entityData.get(DATA_WOUND_GROUNDED);
    }

    public boolean isSaddled() {
        return this.entityData.get(DATA_IS_SADDLED);
    }

    public void setSaddled(boolean saddled) {
        this.entityData.set(DATA_IS_SADDLED, saddled);
    }

    public boolean hasChest() {
        return this.entityData.get(DATA_HAS_CHEST);
    }

    public void setHasChest(boolean hasChest) {
        this.entityData.set(DATA_HAS_CHEST, hasChest);
    }

    public int paint() {
        return this.entityData.get(DATA_PAINT);
    }

    public void setPaint(int rgb) {
        this.entityData.set(DATA_PAINT, rgb < 0 ? -1 : rgb & 0xFFFFFF);
    }

    public boolean requiresCustomPersistence() {
        PaintComponent paint = componentRegistry.get(PaintComponent.class);
        return super.requiresCustomPersistence() || paint != null && paint.keepsFromDespawn();
    }

    public int getTeamColor() {
        int rgb = this.paint();
        return rgb != -1 && this.getTeam() == null ? rgb : super.getTeamColor();
    }

    public static EntityDataAccessor<Boolean> getHasChestData() {
        return DATA_HAS_CHEST;
    }

    public static EntityDataAccessor<Boolean> getIsSaddledData() {
        return DATA_IS_SADDLED;
    }

    public boolean isSaddleable() {
        if (!canRide() || refusesTack()) {
            return false;
        }
        return this.isTame();
    }

    public boolean canRide() {
        RidingComponent riding = componentRegistry.get(RidingComponent.class);
        return riding != null && riding.canRide();
    }

    public void equipSaddle(@Nullable SoundSource pSource) {
        this.setSaddled(true);
        if (pSource != null) {
            this.level().playSound(null, (Entity)this, SoundEvents.HORSE_SADDLE, pSource, 0.5f, 1.0f);
        }
    }

    public SimpleContainer getInventory() {
        InventoryComponent inventory = componentRegistry.get(InventoryComponent.class);
        return inventory != null ? inventory.getInventory() : new SimpleContainer(0);
    }

    public void openGui(Player player) {
        if (player instanceof ServerPlayer) {
            ServerPlayer serverPlayer = (ServerPlayer) player;
            InventoryComponent inventory = componentRegistry.get(InventoryComponent.class);
            if (inventory != null) {
                inventory.openGui(serverPlayer);
            }
        }
    }

    protected void shedTack() {
        InventoryComponent inventory = componentRegistry.get(InventoryComponent.class);
        if (inventory != null) {
            inventory.dropSaddle();
        }
    }

    protected void dropEquipment() {
        super.dropEquipment();
        InventoryComponent inventory = componentRegistry.get(InventoryComponent.class);
        if (inventory != null) {
            inventory.dropEquipment();
        }
    }

    @Override
    public InteractionResult mobInteract(Player pPlayer, InteractionHand pHand) {
        ItemStack itemstack = pPlayer.getItemInHand(pHand);
        boolean isOwner = this.getOwnerUUID() != null && pPlayer.getUUID().equals(this.getOwnerUUID());
        Item item = itemstack.getItem();
        if (item instanceof BookOfDragonsItem) {
            BookOfDragonsItem book = (BookOfDragonsItem) item;
            if (this.isTame() && isOwner) {
                return book.interactLivingEntity(itemstack, pPlayer, (LivingEntity)this, pHand);
            }
        }
        if (itemstack.getItem() instanceof RattlestaffItem && this.isTame() && isOwner) {
            return InteractionResult.PASS;
        }
        return super.mobInteract(pPlayer, pHand);
    }

    public void notePlace() {
        Level level = this.level();
        if (!(level instanceof ServerLevel)) {
            return;
        }
        ServerLevel server = (ServerLevel)level;
        DragonRegistryData data = DragonRegistryData.get(server.getServer());
        if (this.isTame()) {
            data.moved(this.getUUID(), this.blockPosition(), (ResourceKey<Level>)server.dimension());
        }
    }

    @Override
    public void setPos(double x, double y, double z) {
        ServerLevel server;
        Level level;
        super.setPos(x, y, z);
        if (this.componentRegistry != null && (level = this.level()) instanceof ServerLevel && !(server = (ServerLevel)level).isPositionEntityTicking(this.blockPosition())) {
            this.notePlace();
        }
    }

    @Override
    protected void onOwnerChanged(UUID was, @Nullable UUID now) {
        Level level;
        if (now != null && (level = this.level()) instanceof ServerLevel) {
            ServerLevel server = (ServerLevel)level;
        }
        RegistryComponent registry = componentRegistry.get(RegistryComponent.class);
        if (now == null) {
            this.setTamingRitualCompleted(false);
            this.setAwaitingTamingRitual(false);
            InventoryComponent inventory = componentRegistry.get(InventoryComponent.class);
            if (inventory != null) {
                inventory.dropEquipment();
            }
            registry.removeFromRegistry(was);
        } else {
            registry.handedOver(was);
        }
    }

    @Override
    public void die(DamageSource pDamageSource) {
        RegistryComponent registry = componentRegistry.get(RegistryComponent.class);
        if (registry != null) {
            registry.removeFromRegistry();
        }
        PaintComponent paint = componentRegistry.get(PaintComponent.class);
        if (paint != null) {
            paint.clearPaint();
        }
        super.die(pDamageSource);
    }

    @Override
    public void remove(Entity.RemovalReason pReason) {
        if (pReason == Entity.RemovalReason.KILLED || pReason == Entity.RemovalReason.DISCARDED) {
            RegistryComponent registry = componentRegistry.get(RegistryComponent.class);
            if (registry != null) {
                registry.removeFromRegistry();
            }
            if (!this.level().isClientSide()) {
                PaintComponent paint = componentRegistry.get(PaintComponent.class);
                if (paint != null) {
                    paint.clearPaint();
                }
            }
        }
        super.remove(pReason);
    }

    public static EntityDataAccessor<Boolean> getAwaitingTamingRitualData() {
        return DATA_AWAITING_TAMING_RITUAL;
    }

    public boolean isAwaitingTamingRitual() {
        return this.entityData.get(DATA_AWAITING_TAMING_RITUAL);
    }

    public void setAwaitingTamingRitual(boolean awaiting) {
        this.entityData.set(DATA_AWAITING_TAMING_RITUAL, awaiting);
    }

    public int getTamingRitualTimer() {
        return this.entityData.get(DATA_TAMING_RITUAL_TIMER);
    }

    public void setTamingRitualTimer(int timer) {
        this.entityData.set(DATA_TAMING_RITUAL_TIMER, timer);
    }

    public boolean isTamingRitualCompleted() {
        return this.entityData.get(DATA_TAMING_RITUAL_COMPLETED);
    }

    public void setTamingRitualCompleted(boolean completed) {
        this.entityData.set(DATA_TAMING_RITUAL_COMPLETED, completed);
    }

    public void adopt(UUID courter) {
        if (!this.level().isClientSide()) {
            this.setTamingRitualCompleted(true);
        }
        super.adopt(courter);
    }

    protected void tickRideMilestones() {
        boolean flying = this.isFlying();
        LivingEntity livingEntity = this.getControllingPassenger();
        if (livingEntity instanceof Player) {
            Player rider = (Player)livingEntity;
            if (flying && !this.wasFlying) {
                DragonMilestones.reach(rider, "takeoff", this);
            }
        }
        this.wasFlying = flying;
    }

    private void tickWound() {
        if (this.isGroundedByWound()) {
            if (--this.woundGroundedTicks <= 0) {
                this.woundDamage = 0.0f;
                this.entityData.set(DATA_WOUND_GROUNDED, false);
                PartWounds.Wound wound = this.wound();
                if (wound != null) {
                    this.tellWound(wound, "mended");
                }
            }
        } else if (this.woundDamage > 0.0f) {
            PartWounds.Wound wound = this.wound();
            this.woundDamage = wound == null ? 0.0f : Math.max(0.0f, this.woundDamage - wound.mendPerTick());
        }
    }

    private void refuseOnTheGround() {
        if (this.refusedOnTheGround.size() > 32) {
            this.refusedOnTheGround.clear();
        }
        for (ItemEntity item : this.level().getEntitiesOfClass(ItemEntity.class, this.getBoundingBox().inflate(3.0))) {
            Entity entity;
            if (!this.isDislikedFood(item.getItem()) || !this.refusedOnTheGround.add(item.getUUID()) || !((entity = item.getOwner()) instanceof Player)) continue;
            Player dropper = (Player)entity;
            this.refuse(dropper, item.getItem());
        }
    }

    private void tellWound(PartWounds.Wound wound, String state) {
        Player owner;
        Player rider;
        Player told;
        MutableComponent line = Component.translatable("book.bookofdragons.strip." + wound.line() + "." + state, new Object[]{this.getDisplayName()});
        LivingEntity livingEntity = this.getControllingPassenger();
        Player player = told = livingEntity instanceof Player ? (rider = (Player)livingEntity) : null;
        if (told != null) {
            Strip.say(told, line);
        }
        if ((livingEntity = this.getOwner()) instanceof Player && (owner = (Player)livingEntity) != told) {
            Strip.say(owner, line);
        }
    }

    @Nullable
    private PartWounds.Wound wound() {
        return PartWounds.of(this.speciesId());
    }

    public boolean hurtThrough(net.magister.bookofdragons.entity.base.dragon.FaunaPartEntity part, DamageSource source, float amount) {
        boolean hurt = super.hurt(source, amount);
        if (!hurt || this.level().isClientSide() || this.isGroundedByWound()) {
            return hurt;
        }
        PartWounds.Wound wound = this.wound();
        if (wound == null || part.partName().equals(wound.part())) {
            return hurt;
        }
        this.woundDamage += amount;
        if (this.woundDamage >= wound.limit()) {
            this.woundGroundedTicks = wound.groundedTicks();
            this.entityData.set(DATA_WOUND_GROUNDED, true);
            this.tellWound(wound, "lame");
        }
        return hurt;
    }

    public boolean strike(UUID targetId) {
        return !this.isParalysed() && super.strike(targetId);
    }

    public boolean hop(double rise) {
        return !this.isParalysed() && super.hop(rise);
    }

    protected boolean canCall() {
        return super.canCall() && !this.isParalysed();
    }

    public void holdTrigger(boolean pressed) {
        LivingEntity livingEntity;
        if (pressed && this.isParalysed()) {
            return;
        }
        super.holdTrigger(pressed);
        if (pressed && !this.level().isClientSide() && (livingEntity = this.getControllingPassenger()) instanceof Player) {
            Player rider = (Player)livingEntity;
            DragonMilestones.reach(rider, "breath", this);
        }
    }

    public int touchHold(UUID courter) {
        return this.touchHandler.holdFor(courter);
    }

    public void startEating(ItemEntity foodItem) {
        FeedingComponent feeding = componentRegistry.get(FeedingComponent.class);
        if (feeding != null) {
            feeding.startEating(foodItem);
        }
    }

    public void startEatingCarried() {
        FeedingComponent feeding = componentRegistry.get(FeedingComponent.class);
        if (feeding != null) {
            feeding.startEatingCarried();
        }
    }

    public boolean isEating() {
        FeedingComponent feeding = componentRegistry.get(FeedingComponent.class);
        return feeding != null && feeding.isEating();
    }

    public TamingInteractionHandler getTouchHandler() {
        return touchHandler;
    }

    public List<net.magister.bookofdragons.entity.component.interaction.IFaunaInteractionHandler> buildInteractionHandlers() {
        ArrayList<net.magister.bookofdragons.entity.component.interaction.IFaunaInteractionHandler> chain = new ArrayList<>();
        for (Supplier<net.magister.bookofdragons.entity.component.interaction.IFaunaInteractionHandler> first : FIRST_HANDLERS) {
            chain.add(first.get());
        }
        chain.add(new WashingInteractionHandler());
        chain.add(new ShearingInteractionHandler());
        if (canRide()) {
            chain.add(new SaddleInteractionHandler());
        }
        chain.add(new FeedingInteractionHandler());
        chain.add(new SpeciesChannelInteractionHandler());
        chain.add(this.touchHandler);
        return chain;
    }

    protected void tickHostInteractions() {
        this.touchHandler.tickHolds(this);
    }

    protected void tickHost() {
        if (!this.level().isClientSide()) {
            this.tickRideMilestones();
            this.tickWound();
            if (this.tickCount % 20 == 0) {
                this.refuseOnTheGround();
            }
        }
    }
}