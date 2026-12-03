package net.magister.bookofdragons.entity.ai.behavior;

import net.magister.bookofdragons.entity.ai.BehaviorNode;
import net.magister.bookofdragons.entity.base.dragon.DragonBase;

public class FlyingBehavior extends BehaviorNode {
    @Override
    public boolean shouldRun(DragonBase entity) {
        return entity.canFly() && !entity.isSitting() && !entity.isIncacitated();
    }

    @Override
    public void run(DragonBase entity) {
        // Handle flying behavior - takeoff, land, dive, etc.
        if (entity.isOnGround() && entity.getRandom().nextInt(200) == 0) {
            // Randomly take off
            entity.getJumpControl().jump();
        }
        
        if (entity.isInAir() && entity.getRandom().nextInt(400) == 0) {
            // Randomly land
            entity.getNavigation().stop();
        }
    }
}