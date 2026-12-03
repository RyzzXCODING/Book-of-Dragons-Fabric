package net.magister.bookofdragons.entity.ai;

import net.magister.bookofdragons.entity.base.dragon.DragonBase;

public abstract class BehaviorNode {
    public abstract boolean shouldRun(DragonBase entity);
    public abstract void run(DragonBase entity);
}