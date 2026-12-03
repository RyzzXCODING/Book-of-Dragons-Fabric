package net.magister.bookofdragons.entity.ai.behavior;

import net.magister.bookofdragons.entity.ai.BehaviorNode;
import net.magister.bookofdragons.entity.base.dragon.DragonBase;

public class FeedingBehavior extends BehaviorNode {
    @Override
    public boolean shouldRun(DragonBase entity) {
        return entity.isEating() || entity.isFood(entity.getItemInHand(net.minecraft.world.InteractionHand.MAIN_HAND));
    }

    @Override
    public void run(DragonBase entity) {
        // Handle feeding behavior
        if (!entity.isEating()) {
            // Start eating if food is available
            net.minecraft.world.item.ItemStack stack = entity.getItemInHand(net.minecraft.world.InteractionHand.MAIN_HAND);
            if (!stack.isEmpty() && entity.isFood(stack)) {
                entity.startEatingCarried();
            }
        }
    }
}