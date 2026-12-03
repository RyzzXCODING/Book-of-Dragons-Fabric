package net.magister.bookofdragons.item.custom;

import net.magister.bookofdragons.advancement.DragonMilestones;
import net.magister.bookofdragons.datagen.data.DragonRegistryData;
import net.magister.bookofdragons.datagen.data.DragonRegistryEntry;
import net.magister.bookofdragons.entity.base.dragon.DragonBase;
import net.magister.bookofdragons.entity.data.DragonNames;
import net.magister.bookofdragons.network.Strip;
import net.magister.bookofdragons.sound.ModSounds;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.level.Level;

import java.util.List;
import java.util.UUID;

public class DragonWhistleItem extends Item {
    private static final String TAG_BOUND_DRAGON_UUID = "BoundDragonUUID";
    private static final String TAG_BOUND_DRAGON_NAME = "BoundDragonName";
    private static final int USE_DURATION = 20;

    public DragonWhistleItem(Item.Properties properties) {
        super(properties);
    }

    @Override
    public int getUseDuration(ItemStack stack, LivingEntity entity) {
        return USE_DURATION;
    }

    @Override
    public UseAnim getUseAnimation(ItemStack stack) {
        return UseAnim.TOOT_HORN;
    }

    @Override
    public InteractionResult interactLivingEntity(ItemStack stack, Player player, LivingEntity target, InteractionHand hand) {
        if (!(target instanceof DragonBase)) {
            return InteractionResult.PASS;
        }
        DragonBase dragon = (DragonBase) target;
        if (player.level().isClientSide()) {
            return InteractionResult.SUCCESS;
        }
        if (!dragon.isTame() || !dragon.isOwnedBy(player)) {
            say(player, "not_owner", ChatFormatting.RED);
            return InteractionResult.FAIL;
        }
        ItemStack heldStack = player.getItemInHand(hand);
        UUID bound = getBoundDragonUUID(heldStack);
        if (bound != null && !bound.equals(dragon.getUUID())) {
            say(player, "already_bound", ChatFormatting.YELLOW);
            return InteractionResult.FAIL;
        }
        if (bound == null) {
            setBoundDragon(heldStack, dragon.getUUID(), DragonNames.of(dragon));
            DragonMilestones.reach(player, "bound", dragon);
        }
        say(player, "bound", ChatFormatting.GREEN);
        return InteractionResult.SUCCESS;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (level.isClientSide()) {
            if (!player.isShiftKeyDown() && hasBoundDragon(stack)) {
                player.startUsingItem(hand);
            }
            return InteractionResultHolder.success(stack);
        }
        ServerPlayer server = (ServerPlayer) player;
        DragonRegistryData registry = DragonRegistryData.get(server.getServer());
        if (player.isShiftKeyDown()) {
            if (hasBoundDragon(stack)) {
                clearBoundDragon(stack);
                say(player, "unbound", ChatFormatting.GOLD);
                level.playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.EXPERIENCE_ORB_PICKUP, SoundSource.PLAYERS, 0.5f, 0.5f);
            } else {
                List<DragonRegistryData.Stored> kept2 = registry.storedOf(player.getUUID());
                if (kept2.isEmpty()) {
                    say(player, "none_stored", ChatFormatting.GRAY);
                } else {
                    DragonRegistryData.Stored next = kept2.get(0);
                    setBoundDragon(stack, next.dragon(), next.name());
                    say(player, "bound", ChatFormatting.GREEN);
                }
            }
            return InteractionResultHolder.success(stack);
        }
        UUID id = getBoundDragonUUID(stack);
        if (id == null) {
            say(player, "tooltip.unbound", ChatFormatting.GRAY);
            return InteractionResultHolder.fail(stack);
        }
        DragonBase live = net.magister.bookofdragons.item.custom.WhistleStable.find(server.getServer(), id);
        DragonRegistryEntry entry = registry.getDragon(id);
        boolean mine = live != null ? live.isTame() && live.isOwnedBy(player) : (registry.isStored(id) ? registry.storedOf(player.getUUID()).stream().anyMatch(kept -> kept.dragon().equals(id)) : (entry == null || player.getUUID().equals(entry.getOwnerUUID())));
        if (!mine) {
            clearBoundDragon(stack);
            say(player, "not_yours", ChatFormatting.RED);
            return InteractionResultHolder.fail(stack);
        }
        if (!isValidSummonLocation(level, player)) {
            say(player, "not_outside", ChatFormatting.RED);
            return InteractionResultHolder.fail(stack);
        }
        whistle(level, player);
        net.magister.bookofdragons.item.custom.WhistleStable.call(server, (ServerLevel) level, id);
        net.magister.bookofdragons.item.custom.WhistleStable.tell(server, id, getBoundDragonName(stack));
        player.getCooldowns().addCooldown(this, 100);
        player.startUsingItem(hand);
        return InteractionResultHolder.consume(stack);
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity entity) {
        return stack;
    }

    private static void whistle(Level level, Player player) {
        level.playSound(null, player.getX(), player.getY(), player.getZ(), ModSounds.DRAGON_WHISTLE.get(), SoundSource.PLAYERS, 1.0f, 1.0f);
    }

    private static void say(Player player, String key, ChatFormatting style) {
        Strip.say(player, Component.translatable("item.bookofdragons.dragon_whistle." + key).withStyle(style));
    }

    private boolean isValidSummonLocation(Level level, Player player) {
        if (!level.dimension().equals(Level.OVERWORLD)) {
            return false;
        }
        BlockPos playerPos = player.blockPosition();
        return level.canSeeSky(playerPos) || level.canSeeSky(playerPos.above());
    }

    private boolean hasBoundDragon(ItemStack stack) {
        CompoundTag tag = stack.getTag();
        return tag != null && tag.contains(TAG_BOUND_DRAGON_UUID);
    }

    public UUID getBoundDragonUUID(ItemStack stack) {
        CompoundTag tag = stack.getTag();
        if (tag != null && tag.contains(TAG_BOUND_DRAGON_UUID)) {
            try {
                return UUID.fromString(tag.getString(TAG_BOUND_DRAGON_UUID));
            } catch (IllegalArgumentException e) {
                return null;
            }
        }
        return null;
    }

    public String getBoundDragonName(ItemStack stack) {
        CompoundTag tag = stack.getTag();
        if (tag != null && tag.contains(TAG_BOUND_DRAGON_NAME)) {
            return tag.getString(TAG_BOUND_DRAGON_NAME);
        }
        return null;
    }

    private void setBoundDragon(ItemStack stack, UUID dragon, String name) {
        CompoundTag tag = stack.getOrCreateTag();
        tag.putString(TAG_BOUND_DRAGON_UUID, dragon.toString());
        tag.putString(TAG_BOUND_DRAGON_NAME, name);
    }

    private void clearBoundDragon(ItemStack stack) {
        CompoundTag tag = stack.getTag();
        if (tag != null) {
            tag.remove(TAG_BOUND_DRAGON_UUID);
            tag.remove(TAG_BOUND_DRAGON_NAME);
        }
    }

    @Override
    public void appendHoverText(ItemStack stack, Item.TooltipContext context, List<Component> tooltipComponents, TooltipFlag isAdvanced) {
        if (hasBoundDragon(stack)) {
            String dragonName = getBoundDragonName(stack);
            if (dragonName != null) {
                tooltipComponents.add(Component.translatable("item.bookofdragons.dragon_whistle.tooltip.bound", DragonNames.shown(dragonName)).withStyle(ChatFormatting.GREEN));
            }
            tooltipComponents.add(Component.translatable("item.bookofdragons.dragon_whistle.tooltip.shift_unbind").withStyle(ChatFormatting.DARK_GRAY, ChatFormatting.ITALIC));
        } else {
            tooltipComponents.add(Component.translatable("item.bookofdragons.dragon_whistle.tooltip.unbound").withStyle(ChatFormatting.GRAY));
        }
        super.appendHoverText(stack, context, tooltipComponents, isAdvanced);
    }
}