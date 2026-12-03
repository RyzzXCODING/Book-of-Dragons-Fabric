package net.magister.bookofdragons.entity.ai;

import net.magister.bookofdragons.entity.ai.behavior.*;
import net.magister.bookofdragons.entity.base.dragon.DragonBase;
import net.magister.bookofdragons.entity.component.IFaunaComponent;

public class DragonAIComponent implements IFaunaComponent {
    private final DragonBase entity;
    private final BehaviorTree behaviorTree;

    public DragonAIComponent(DragonBase entity) {
        this.entity = entity;
        this.behaviorTree = new BehaviorTree(entity);
        initializeBehaviors();
    }

    private void initializeBehaviors() {
        // Add behaviors in priority order (first matching wins)
        behaviorTree.addRootNode(new SittingBehavior());
        behaviorTree.addRootNode(new TamingBehavior());
        behaviorTree.addRootNode(new AttackingBehavior());
        behaviorTree.addRootNode(new FeedingBehavior());
        behaviorTree.addRootNode(new FollowingBehavior());
        behaviorTree.addRootNode(new FlyingBehavior());
        behaviorTree.addRootNode(new RoamingBehavior());
    }

    public BehaviorTree getBehaviorTree() {
        return behaviorTree;
    }

    @Override
    public void onAdd() {
    }

    @Override
    public void onRemove() {
    }

    @Override
    public void tick() {
        behaviorTree.tick();
    }

    @Override
    public void onSync() {
    }
}