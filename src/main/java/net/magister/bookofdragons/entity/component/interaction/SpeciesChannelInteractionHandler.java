package net.magister.bookofdragons.entity.component.interaction;

import net.magister.bookofdragons.entity.base.dragon.DragonBase;
import net.minecraft.util.Hand;
import net.minecraft.util.ActionResult;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;

public class SpeciesChannelInteractionHandler implements IFaunaInteractionHandler {
    @Override
    public InteractionResult interact(DragonBase dragon, Player player, InteractionHand hand, ItemStack stack) {
        return InteractionResult.PASS;
    }

    @Override
    public boolean canInteract(DragonBase dragon, Player player, InteractionHand hand, ItemStack stack) {
        return false;
    }
}