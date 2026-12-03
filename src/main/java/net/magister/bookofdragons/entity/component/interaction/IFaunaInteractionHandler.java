package net.magister.bookofdragons.entity.component.interaction;

import net.magister.bookofdragons.entity.base.dragon.DragonBase;
import net.minecraft.util.Hand;
import net.minecraft.util.ActionResult;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;

public interface IFaunaInteractionHandler {
    InteractionResult interact(DragonBase dragon, Player player, InteractionHand hand, ItemStack stack);
    boolean canInteract(DragonBase dragon, Player player, InteractionHand hand, ItemStack stack);
    default void tick(DragonBase dragon) {}
}