package net.magister.bookofdragons.entity.component.interaction;

import net.magister.bookofdragons.entity.base.dragon.DragonBase;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

public interface IFaunaInteractionHandler {
    InteractionResult interact(DragonBase dragon, Player player, InteractionHand hand, ItemStack stack);
    boolean canInteract(DragonBase dragon, Player player, InteractionHand hand, ItemStack stack);
    default void tick(DragonBase dragon) {}
}