package net.magister.bookofdragons.entity.component.interaction;

import net.magister.bookofdragons.entity.base.dragon.DragonBase;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

public class TamingInteractionHandler implements IFaunaInteractionHandler {
    public static class Hold {
        public final Player player;
        public final int duration;
        
        public Hold(Player player, int duration) {
            this.player = player;
            this.duration = duration;
        }
    }

    @Override
    public InteractionResult interact(DragonBase dragon, Player player, InteractionHand hand, ItemStack stack) {
        return InteractionResult.PASS;
    }

    @Override
    public boolean canInteract(DragonBase dragon, Player player, InteractionHand hand, ItemStack stack) {
        return false;
    }

    public void tickHolds(DragonBase dragon) {
        // Handle taming holds
    }

    public int holdFor(UUID courter) {
        return 0;
    }
}