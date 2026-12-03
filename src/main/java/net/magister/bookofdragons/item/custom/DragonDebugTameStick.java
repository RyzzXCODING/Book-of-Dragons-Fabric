package net.magister.bookofdragons.item.custom;

import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class DragonDebugTameStick extends Item {
    public DragonDebugTameStick(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult interactLivingEntity(ItemStack stack, Player player, LivingEntity target, InteractionHand hand) {
        if (target instanceof net.magister.bookofdragons.entity.base.dragon.DragonBase) {
            net.magister.bookofdragons.entity.base.dragon.DragonBase dragon = (net.magister.bookofdragons.entity.base.dragon.DragonBase) target;
            if (player.level().isClientSide()) {
                return InteractionResult.SUCCESS;
            }
            dragon.setTamingRitualCompleted(true);
            dragon.adopt(player.getUUID());
            return InteractionResult.SUCCESS;
        }
        return InteractionResult.PASS;
    }
}