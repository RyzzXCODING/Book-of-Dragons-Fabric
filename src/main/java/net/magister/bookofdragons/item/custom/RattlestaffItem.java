package net.magister.bookofdragons.item.custom;

import net.magister.bookofdragons.advancement.DragonMilestones;
import net.magister.bookofdragons.entity.base.dragon.DragonBase;
import net.magister.bookofdragons.network.Strip;
import net.magister.bookofdragons.sound.ModSounds;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.StringTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.function.Predicate;
import javax.annotation.Nullable;

public class RattlestaffItem extends Item {
    private static final String TAG_BOUND_DRAGONS = "BoundDragons";
    private static final int HOLD_THRESHOLD_TICKS = 10;
    private static final double MAX_BLOCK_RANGE = 16.0;
    private static final double MAX_ENTITY_RANGE = 32.0;
    private static final double COMMAND_RANGE = 48.0;
    private static final double BIND_RANGE = 32.0;

    public RattlestaffItem(Item.Properties properties) {
        super(properties);
    }

    @Override
    public int getUseDuration(ItemStack stack) {
        return 72000;
    }

    @Override
    public int getUseDuration(ItemStack stack, LivingEntity entity) {
        return this.getUseDuration(stack);
    }

    @Override
    public UseAnim getUseAnimation(ItemStack stack) {
        return UseAnim.BOW;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack itemStack = player.getItemInHand(hand);
        if (hand == InteractionHand.OFF_HAND) {
            return InteractionResultHolder.pass(itemStack);
        }
        if (level.isClientSide) {
            // Client-side animation start
        }
        player.startUsingItem(hand);
        return InteractionResultHolder.consume(itemStack);
    }

    @Override
    public void releaseUsing(ItemStack stack, Level level, LivingEntity entity, int timeLeft) {
        if (!(entity instanceof Player)) {
            return;
        }
        Player player = (Player) entity;
        if (level.isClientSide) {
            return;
        }
        int useDuration = this.getUseDuration(stack) - timeLeft;
        boolean isHoldCommand = useDuration >= HOLD_THRESHOLD_TICKS;
        if (player.isShiftKeyDown()) {
            this.handleBindingRelease(player, stack, level, isHoldCommand);
            return;
        }
        List<DragonBase> dragonsToCommand = this.getDragonsToCommand(player, stack, level);
        if (dragonsToCommand.isEmpty()) {
            List<UUID> boundDragons = this.getBoundDragons(stack);
            if (boundDragons.isEmpty()) {
                Strip.say(player, Component.translatable("item.bookofdragons.rattlestaff.no_dragons_near"));
            } else {
                Strip.say(player, Component.translatable("item.bookofdragons.rattlestaff.no_bound_dragons_near"));
            }
            return;
        }
        TargetResult target = this.getTarget(player);
        if (target.entity != null) {
            this.executeEntityCommand(player, dragonsToCommand, target.entity, isHoldCommand, level);
        } else if (target.blockPos != null) {
            BlockEntity blockEntity;
            BlockPos hit = BlockPos.containing(target.blockPos).below();
            if (isHoldCommand && (blockEntity = level.getBlockEntity(hit)) instanceof net.magister.bookofdragons.block.entity.RoostBlockEntity) {
                net.magister.bookofdragons.block.entity.RoostBlockEntity roost = (net.magister.bookofdragons.block.entity.RoostBlockEntity) blockEntity;
                this.assignRoost(player, dragonsToCommand, roost);
            } else {
                this.executeMoveTo(player, dragonsToCommand, target.blockPos, isHoldCommand, level);
            }
        } else {
            this.executeDirectCommand(player, dragonsToCommand, isHoldCommand, level);
        }
        level.playSound(null, player.getX(), player.getY(), player.getZ(), ModSounds.RATTLESTAFF_USE.get(), SoundSource.PLAYERS, 0.5f, isHoldCommand ? 0.7f : 1.0f);
        player.getCooldowns().addCooldown(this, 20);
    }

    @Override
    public InteractionResult interactLivingEntity(ItemStack stack, Player player, LivingEntity target, InteractionHand hand) {
        if (hand == InteractionHand.OFF_HAND) {
            return InteractionResult.PASS;
        }
        if (!(target instanceof DragonBase)) {
            return InteractionResult.PASS;
        }
        DragonBase dragon = (DragonBase) target;
        if (player.isShiftKeyDown()) {
            if (!player.level().isClientSide) {
                ItemStack heldStack = player.getItemInHand(hand);
                this.handleDragonBinding(player, dragon, heldStack, player.level());
            }
            return InteractionResult.SUCCESS;
        }
        return InteractionResult.PASS;
    }

    private TargetResult getTarget(Player player) {
        Vec3 eyePos = player.getEyePosition();
        Vec3 lookVec = player.getViewVector(1.0f);
        BlockHitResult blockHit = player.level().clip(new ClipContext(eyePos, eyePos.add(lookVec.scale(MAX_ENTITY_RANGE)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, player));
        double wall = blockHit.getType() == HitResult.Type.BLOCK ? eyePos.distanceTo(blockHit.getLocation()) : MAX_ENTITY_RANGE;
        Optional<LivingEntity> entityHit = this.getTargetedEntity(player, wall);
        if (entityHit.isPresent()) {
            LivingEntity entity = entityHit.get();
            if (entity instanceof DragonBase) {
                DragonBase dragon = (DragonBase) entity;
                if (dragon.isTame() && dragon.isOwnedBy(player)) {
                    return new TargetResult(null, null);
                }
            }
            return new TargetResult(entity, null);
        }
        if (blockHit.getType() == HitResult.Type.BLOCK && wall <= MAX_BLOCK_RANGE) {
            BlockPos hitPos = blockHit.getBlockPos();
            return new TargetResult(null, Vec3.atBottomCenterOf(hitPos.above()));
        }
        return new TargetResult(null, null);
    }

    private Optional<LivingEntity> getTargetedEntity(Player player, double range) {
        Vec3 eyePos = player.getEyePosition();
        Vec3 lookVec = player.getViewVector(1.0f);
        Vec3 endPos = eyePos.add(lookVec.scale(range));
        AABB searchBox = player.getBoundingBox().expandTowards(lookVec.scale(range)).inflate(1.0);
        Predicate<Entity> filter = e -> e instanceof LivingEntity && e != player && !e.isSpectator();
        LivingEntity closest = null;
        double closestDist = range;
        for (Entity entity : player.level().getEntities(player, searchBox, filter)) {
            AABB entityBox = entity.getBoundingBox().inflate(entity.getPickRadius());
            Optional<Vec3> intersection = entityBox.clip(eyePos, endPos);
            if (!intersection.isPresent()) continue;
            double dist = eyePos.distanceTo(intersection.get());
            if (dist < closestDist) {
                closest = (LivingEntity) entity;
                closestDist = dist;
            }
        }
        return Optional.ofNullable(closest);
    }

    private Optional<DragonBase> getTargetedDragonForBinding(Player player) {
        Optional<LivingEntity> entity = this.getTargetedEntity(player, BIND_RANGE);
        if (entity.isPresent() && entity.get() instanceof DragonBase) {
            return Optional.of((DragonBase) entity.get());
        }
        return Optional.empty();
    }

    private void executeEntityCommand(Player player, List<DragonBase> dragons, LivingEntity targetEntity, boolean attack, Level level) {
        int count = 0;
        for (DragonBase dragon : dragons) {
            if (dragon == targetEntity) continue;
            // dragon.urge(player, targetEntity, !attack);
            ++count;
        }
        if (level instanceof ServerLevel) {
            ServerLevel serverLevel = (ServerLevel) level;
            Vec3 at = new Vec3(targetEntity.getX(), targetEntity.getY() + targetEntity.getBbHeight(), targetEntity.getZ());
            if (attack) {
                serverLevel.sendParticles(ParticleTypes.ANGRY_VILLAGER, at.x, at.y, at.z, 5, 0.3, 0.3, 0.3, 0.02);
            } else {
                serverLevel.sendParticles(ParticleTypes.HEART, at.x, at.y, at.z, 3, 0.3, 0.3, 0.3, 0.02);
            }
        }
        String messageKey = attack ? "rattlestaff.attack" : "rattlestaff.stand_down";
        Strip.say(player, Component.translatable("item.bookofdragons." + messageKey, count, targetEntity.getName()).withStyle(attack ? ChatFormatting.RED : ChatFormatting.GREEN));
    }

    private void executeMoveTo(Player player, List<DragonBase> dragons, Vec3 targetPos, boolean sitAfterArrival, Level level) {
        // Simplified - in a full implementation, this would use CommandComponent
        double room = 1.0;
        for (DragonBase dragon : dragons) {
            room = Math.max(room, dragon.getBbWidth() + 0.5);
        }
        int obeyed = 0;
        for (int i = 0; i < dragons.size(); ++i) {
            Vec3 post = spotAround(level, targetPos, i, room);
            // if (!order(dragons.get(i), Stance.STAY, modifier, post)) continue;
            ++obeyed;
        }
        if (level instanceof ServerLevel) {
            ServerLevel serverLevel = (ServerLevel) level;
            serverLevel.sendParticles(ParticleTypes.END_ROD, targetPos.x, targetPos.y + 0.5, targetPos.z, 10, 0.3, 0.5, 0.3, 0.02);
        }
        String commandType = sitAfterArrival ? "rattlestaff.move_and_sit" : "rattlestaff.move_to";
        tell(player, Component.translatable("item.bookofdragons." + commandType, obeyed).withStyle(sitAfterArrival ? ChatFormatting.GOLD : ChatFormatting.GREEN), dragons.size() - obeyed);
    }

    private void executeDirectCommand(Player player, List<DragonBase> dragons, boolean sitCommand, Level level) {
        // Simplified - in a full implementation, this would use CommandComponent
        int obeyed = 0;
        for (DragonBase dragon : dragons) {
            // if (!order(dragon, stance, stance.defaultModifier(), null)) continue;
            ++obeyed;
        }
        String messageKey = sitCommand ? "command.bookofdragons.sitting" : "command.bookofdragons.following";
        tell(player, Component.translatable("item.bookofdragons.rattlestaff.command_all", obeyed, Component.translatable(messageKey)).withStyle(sitCommand ? ChatFormatting.GOLD : ChatFormatting.GREEN), dragons.size() - obeyed);
    }

    private static boolean order(DragonBase dragon, net.magister.bookofdragons.entity.component.interaction.Stance stance, net.magister.bookofdragons.entity.component.interaction.Modifier modifier, @Nullable Vec3 post) {
        // Simplified - would use CommandComponent in full implementation
        return true;
    }

    private void assignRoost(Player player, List<DragonBase> dragons, net.magister.bookofdragons.block.entity.RoostBlockEntity roost) {
        int taken = 0;
        for (DragonBase dragonBase : dragons) {
            // if (roost.assign(dragonBase) != null) continue;
            ++taken;
        }
        Level level = player.level();
        if (level instanceof ServerLevel) {
            ServerLevel serverLevel = (ServerLevel) level;
            BlockPos blockPos = roost.getBlockPos();
            serverLevel.sendParticles(ParticleTypes.HAPPY_VILLAGER, blockPos.getX() + 0.5, blockPos.getY() + 1.0, blockPos.getZ() + 0.5, 10, 0.4, 0.4, 0.4, 0.02);
        }
        tell(player, Component.translatable("item.bookofdragons.rattlestaff.roost", taken).withStyle(ChatFormatting.GREEN), dragons.size() - taken);
    }

    private static void tell(Player player, MutableComponent answer, int refused) {
        if (refused > 0) {
            answer = answer.append(" ").append(Component.translatable("item.bookofdragons.rattlestaff.refused", refused).withStyle(ChatFormatting.RED));
        }
        Strip.say(player, answer);
    }

    private static Vec3 spotAround(Level level, Vec3 place, int i, double room) {
        if (i == 0) {
            return place;
        }
        double angle = (double) i * 2.399963;
        double radius = room * Math.sqrt(i);
        BlockPos spot = BlockPos.containing(place.x + Math.cos(angle) * radius, place.y, place.z + Math.sin(angle) * radius);
        for (int dy : new int[]{0, 1, -1, 2, -2}) {
            BlockPos at = spot.above(dy);
            if (!level.getBlockState(at).getCollisionShape(level, at).isEmpty() || level.getBlockState(at.below()).getCollisionShape(level, at.below()).isEmpty()) continue;
            return Vec3.atBottomCenterOf(at);
        }
        return place;
    }

    private void handleDragonBinding(Player player, DragonBase dragon, ItemStack stack, Level level) {
        if (!dragon.isTame() || !dragon.isOwnedBy(player)) {
            Strip.say(player, Component.translatable("item.bookofdragons.rattlestaff.not_owner"));
            return;
        }
        UUID dragonUUID = dragon.getUUID();
        List<UUID> boundDragons = this.getBoundDragons(stack);
        if (boundDragons.contains(dragonUUID)) {
            boundDragons.remove(dragonUUID);
            this.setBoundDragons(stack, boundDragons);
            Strip.say(player, Component.translatable("item.bookofdragons.rattlestaff.unbound", dragon.getName()).withStyle(ChatFormatting.RED));
            level.playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.EXPERIENCE_ORB_PICKUP, SoundSource.PLAYERS, 0.5f, 0.5f);
        } else {
            boundDragons.add(dragonUUID);
            this.setBoundDragons(stack, boundDragons);
            DragonMilestones.reach(player, "bound", dragon);
            Strip.say(player, Component.translatable("item.bookofdragons.rattlestaff.bound", dragon.getName()).withStyle(ChatFormatting.GREEN));
            level.playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.EXPERIENCE_ORB_PICKUP, SoundSource.PLAYERS, 0.5f, 1.2f);
        }
    }

    private void handleBindingRelease(Player player, ItemStack stack, Level level, boolean wasHeld) {
        Optional<DragonBase> targetedDragon = this.getTargetedDragonForBinding(player);
        if (targetedDragon.isPresent()) {
            this.handleDragonBinding(player, targetedDragon.get(), stack, level);
            return;
        }
        List<UUID> boundDragons = this.getBoundDragons(stack);
        if (wasHeld) {
            if (boundDragons.isEmpty()) {
                Strip.say(player, Component.translatable("item.bookofdragons.rattlestaff.no_bindings").withStyle(ChatFormatting.GRAY));
            } else {
                int count = boundDragons.size();
                boundDragons.clear();
                this.setBoundDragons(stack, boundDragons);
                Strip.say(player, Component.translatable("item.bookofdragons.rattlestaff.all_unbound", count).withStyle(ChatFormatting.RED));
                level.playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.EXPERIENCE_ORB_PICKUP, SoundSource.PLAYERS, 0.5f, 0.3f);
            }
        } else if (boundDragons.isEmpty()) {
            Strip.say(player, Component.translatable("item.bookofdragons.rattlestaff.no_bindings").withStyle(ChatFormatting.GRAY));
        } else {
            Strip.say(player, Component.translatable("item.bookofdragons.rattlestaff.bindings_count", boundDragons.size()).withStyle(ChatFormatting.GOLD));
        }
    }

    private List<DragonBase> getDragonsToCommand(Player player, ItemStack stack, Level level) {
        List<UUID> boundDragons = this.getBoundDragons(stack);
        AABB area = new AABB(player.blockPosition()).inflate(COMMAND_RANGE);
        List<DragonBase> nearbyDragons = level.getEntitiesOfClass(DragonBase.class, area, d -> d.isTame() && d.isOwnedBy(player));
        if (boundDragons.isEmpty()) {
            return nearbyDragons;
        }
        return nearbyDragons.stream().filter(d -> boundDragons.contains(d.getUUID())).toList();
    }

    private List<UUID> getBoundDragons(ItemStack stack) {
        ArrayList<UUID> result = new ArrayList<>();
        CompoundTag tag = stack.getTag();
        if (tag != null && tag.contains(TAG_BOUND_DRAGONS, Tag.TAG_LIST)) {
            ListTag list = tag.getList(TAG_BOUND_DRAGONS, Tag.TAG_STRING);
            for (int i = 0; i < list.size(); ++i) {
                try {
                    result.add(UUID.fromString(list.getString(i)));
                } catch (IllegalArgumentException ignored) {
                }
            }
        }
        return result;
    }

    private void setBoundDragons(ItemStack stack, List<UUID> dragons) {
        CompoundTag tag = stack.getOrCreateTag();
        ListTag list = new ListTag();
        for (UUID uuid : dragons) {
            list.add(StringTag.valueOf(uuid.toString()));
        }
        tag.put(TAG_BOUND_DRAGONS, list);
    }

    @Override
    public void appendHoverText(ItemStack stack, Item.TooltipContext context, List<Component> tooltipComponents, TooltipFlag isAdvanced) {
        Level level = context.level();
        List<UUID> boundDragons = this.getBoundDragons(stack);
        if (boundDragons.isEmpty()) {
            tooltipComponents.add(Component.translatable("item.bookofdragons.rattlestaff.tooltip.all_dragons").withStyle(ChatFormatting.GRAY));
        } else {
            tooltipComponents.add(Component.translatable("item.bookofdragons.rattlestaff.tooltip.bound_count", boundDragons.size()).withStyle(ChatFormatting.GOLD));
            if (isAdvanced.isAdvanced() || net.minecraft.client.gui.screens.Screen.hasShiftDown()) {
                if (level != null) {
                    for (UUID uuid : boundDragons) {
                        Entity entity = null;
                        if (level.isClientSide) {
                            // Client-side entity lookup
                        }
                        if (entity != null) {
                            tooltipComponents.add(Component.literal("  \u2022 ").append(entity.getName()).withStyle(ChatFormatting.YELLOW));
                            continue;
                        }
                        String shortUUID = uuid.toString().substring(0, 8) + "...";
                        tooltipComponents.add(Component.literal("  \u2022 ").append(Component.translatable("item.bookofdragons.rattlestaff.tooltip.unloaded", shortUUID)).withStyle(ChatFormatting.DARK_GRAY));
                    }
                }
            } else {
                tooltipComponents.add(Component.translatable("item.bookofdragons.rattlestaff.tooltip.hold_shift").withStyle(ChatFormatting.DARK_GRAY, ChatFormatting.ITALIC));
            }
        }
        tooltipComponents.add(Component.translatable("item.bookofdragons.rattlestaff.tooltip.usage_click").withStyle(ChatFormatting.DARK_GRAY, ChatFormatting.ITALIC));
        tooltipComponents.add(Component.translatable("item.bookofdragons.rattlestaff.tooltip.usage_hold").withStyle(ChatFormatting.DARK_GRAY, ChatFormatting.ITALIC));
        tooltipComponents.add(Component.translatable("item.bookofdragons.rattlestaff.tooltip.shift_bind").withStyle(ChatFormatting.DARK_GRAY, ChatFormatting.ITALIC));
        super.appendHoverText(stack, context, tooltipComponents, isAdvanced);
    }

    private static class TargetResult {
        @Nullable
        final LivingEntity entity;
        @Nullable
        final Vec3 blockPos;

        TargetResult(@Nullable LivingEntity entity, @Nullable Vec3 blockPos) {
            this.entity = entity;
            this.blockPos = blockPos;
        }
    }
}