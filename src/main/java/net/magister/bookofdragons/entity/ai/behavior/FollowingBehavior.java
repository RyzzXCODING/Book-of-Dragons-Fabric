package net.magister.bookofdragons.entity.ai.behavior;

import net.magister.bookofdragons.entity.ai.BehaviorNode;
import net.magister.bookofdragons.entity.base.dragon.DragonBase;

public class FollowingBehavior extends BehaviorNode {
    @Override
    public boolean shouldRun(DragonBase entity) {
        return entity.isTame() && entity.getOwnerUUID() != null && entity.getOwner() != null;
    }

    @Override
    public void run(DragonBase entity) {
        // Follow owner when not riding and not sitting
        if (entity.isSitting()) {
            return;
        }
        
        if (entity.getControllingPassenger() != null) {
            return;
        }
        
        double followRange = entity.getAttributeValue(net.minecraft.world.entity.ai.attributes.Attributes.FOLLOW_RANGE);
        if (entity.distanceTo(entity.getOwner()) > followRange * 0.5) {
            entity.getNavigation().moveTo(entity.getOwner(), 1.0);
        }
    }
}