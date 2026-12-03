package net.magister.bookofdragons.entity.ai.behavior;

import net.magister.bookofdragons.entity.ai.BehaviorNode;
import net.magister.bookofdragons.entity.base.dragon.DragonBase;

public class TamingBehavior extends BehaviorNode {
    @Override
    public boolean shouldRun(DragonBase entity) {
        return entity.isTame() && entity.getOwnerUUID() != null;
    }

    @Override
    public void run(DragonBase entity) {
        // Tamed dragon behavior - follow owner, respond to commands
        if (entity.getControllingPassenger() != null) {
            // Dragon is being ridden
            return;
        }
        
        // Check if owner is nearby
        if (entity.getOwner() != null && entity.distanceTo(entity.getOwner()) > 48.0) {
            // Owner is far away, try to follow
            entity.getNavigation().moveTo(entity.getOwner(), 1.0);
        }
    }
}