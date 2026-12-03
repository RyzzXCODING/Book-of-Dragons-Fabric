package net.magister.bookofdragons.entity.ai.behavior;

import net.magister.bookofdragons.entity.ai.BehaviorNode;
import net.magister.bookofdragons.entity.base.dragon.DragonBase;

public class SittingBehavior extends BehaviorNode {
    @Override
    public boolean shouldRun(DragonBase entity) {
        return entity.isTame() && entity.isSitting();
    }

    @Override
    public void run(DragonBase entity) {
        // Stay in place when sitting
        entity.getNavigation().stop();
    }
}