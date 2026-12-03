package net.magister.bookofdragons.item.custom;

import net.magister.bookofdragons.client.util.BookOfDragonsClientHelper;
import net.magister.bookofdragons.entity.base.dragon.DragonBase;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;

import java.util.List;

public class BookOfDragonsItem extends Item {
    public BookOfDragonsItem(Item.Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack itemStack = player.getItemInHand(hand);
        if (level.isClientSide()) {
            BookOfDragonsClientHelper.openBookScreen(null);
        }
        return InteractionResultHolder.success(itemStack);
    }

    @Override
    public InteractionResult interactLivingEntity(ItemStack stack, Player player, LivingEntity entity, InteractionHand hand) {
        DragonBase dragon;
        if (!(entity instanceof DragonBase && (dragon = (DragonBase) entity).isTame() && player.getUUID().equals(dragon.getOwnerUUID()))) {
            return InteractionResult.PASS;
        }
        if (player.isShiftKeyDown()) {
            if (!entity.level().isClientSide() && player instanceof ServerPlayer) {
                ServerPlayer serverPlayer = (ServerPlayer) player;
                dragon.openGui(serverPlayer);
            }
        } else if (entity.level().isClientSide()) {
            BookOfDragonsClientHelper.openBookScreen(dragon.getUUID());
        }
        return InteractionResult.SUCCESS;
    }

    @Override
    public void appendHoverText(ItemStack stack, Item.TooltipContext context, List<Component> tooltipComponents, TooltipFlag isAdvanced) {
        tooltipComponents.add(Component.translatable("item.bookofdragons.book_of_dragons.tooltip"));
        tooltipComponents.add(Component.translatable("item.bookofdragons.book_of_dragons.tooltip.shift_use"));
        super.appendHoverText(stack, context, tooltipComponents, isAdvanced);
    }
}