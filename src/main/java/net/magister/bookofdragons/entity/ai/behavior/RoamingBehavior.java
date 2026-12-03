package net.magister.bookofdragons.entity.ai.behavior;

import net.magister.bookofdragons.entity.ai.BehaviorNode;
import net.magister.bookofdragons.entity.base.dragon.DragonBase;

public class RoamingBehavior extends BehaviorNode {
    private int roamTimer = 0;

    @Override
    public boolean shouldRun(DragonBase entity) {
        return !entity.isTame() || (entity.isTame() && !entity.isSitting() && entity.getOwnerUUID() == null);
    }

    @Override
    public void run(DragonBase entity) {
        roamTimer--;
        if (roamTimer <= 0) {
            roamTimer = 100 + entity.getRandom().nextInt(100);
            
            // Pick a random position nearby to roam to
            double x = entity.getX() + (entity.getRandom().nextDouble() - 0.5) * 16.0;
            double y = entity.getY() + (entity.getRandom().nextDouble() - 0.5) * 8.0;
            double z = entity.getZ() + (entity.getRandom().nextDouble() - 0.5) * 16.0;
            
            entity.getNavigation().moveTo(x, y, z, 1.0);
        }
    }
}