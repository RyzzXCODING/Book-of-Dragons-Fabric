package net.magister.bookofdragons.item.custom;

import net.magister.bookofdragons.entity.projectile.PaintballEntity;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class PaintballItem extends Item {
    private static final int UNDYED = 0xF9FFFE;
    private final boolean glow;

    public PaintballItem(boolean glow, Item.Properties properties) {
        super(properties);
        this.glow = glow;
    }

    public boolean glow() {
        return this.glow;
    }

    public static int rgb(ItemStack stack) {
        // Simplified - in a full implementation, this would read the dye tint from the stack's NBT
        return 0xFFFFFF;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        level.playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.SNOWBALL_THROW, SoundSource.NEUTRAL, 0.5f, 0.4f / (level.getRandom().nextFloat() * 0.4f + 0.8f));
        if (!level.isClientSide()) {
            PaintballEntity ball = new PaintballEntity(level, player);
            ball.setItem(stack.copyWithCount(1));
            ball.shootFromRotation(player, player.getXRot(), player.getYRot(), 0.0f, 1.5f, 1.0f);
            level.addFreshEntity(ball);
        }
        player.awardStat(Stats.ITEM_USED.get(this));
        if (!player.getAbilities().instabuild) {
            stack.shrink(1);
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
    }
}