package net.magister.bookofdragons.item.custom;

import net.magister.bookofdragons.entity.custom.toy.PlushEntity;
import net.magister.bookofdragons.entity.custom.toy.PlushKind;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class PlushItem extends Item {
    private final net.magister.bookofdragons.platform.RegistryEntry<net.minecraft.world.entity.EntityType<PlushEntity>> entityType;
    private final PlushKind kind;

    public PlushItem(net.magister.bookofdragons.platform.RegistryEntry<net.minecraft.world.entity.EntityType<PlushEntity>> entityType, PlushKind kind, Properties properties) {
        super(properties);
        this.entityType = entityType;
        this.kind = kind;
    }

    @Override
    public InteractionResult useOn(net.minecraft.world.item.context.UseOnContext context) {
        Level level = context.getLevel();
        if (level.isClientSide()) {
            return InteractionResult.SUCCESS;
        }
        Player player = context.getPlayer();
        ItemStack stack = context.getItemInHand();
        BlockPos pos = context.getClickedPos().relative(context.getClickedFace());
        PlushEntity plush = new PlushEntity(this.entityType.get(), level);
        plush.setPos(pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5);
        DyeColor color = this.getColor(stack);
        if (color != null) {
            plush.color(color);
        }
        level.addFreshEntity(plush);
        if (!player.isCreative()) {
            stack.shrink(1);
        }
        return InteractionResult.SUCCESS;
    }

    private DyeColor getColor(ItemStack stack) {
        CompoundTag tag = stack.getTag();
        if (tag != null && tag.contains("Color")) {
            return DyeColor.byId(tag.getByte("Color"));
        }
        return null;
    }
}