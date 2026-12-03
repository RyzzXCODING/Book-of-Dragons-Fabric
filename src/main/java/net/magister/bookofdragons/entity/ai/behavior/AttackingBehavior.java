package net.magister.bookofdragons.entity.ai.behavior;

import net.magister.bookofdragons.entity.ai.BehaviorNode;
import net.magister.bookofdragons.entity.base.dragon.DragonBase;

public class AttackingBehavior extends BehaviorNode {
    @Override
    public boolean shouldRun(DragonBase entity) {
        return entity.getTarget() != null && entity.isAttacking();
    }

    @Override
    public void run(DragonBase entity) {
        // Attack target
        if (entity.getTarget() != null) {
            entity.getLookControl().lookAt(entity.getTarget(), 30.0f, 30.0f);
            entity.getNavigation().moveTo(entity.getTarget(), 1.2);
            
            if (entity.distanceTo(entity.getTarget()) < 2.0) {
                entity.attack(entity.getTarget());
            }
        }
    }
}