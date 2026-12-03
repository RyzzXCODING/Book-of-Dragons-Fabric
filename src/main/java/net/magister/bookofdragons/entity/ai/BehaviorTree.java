package net.magister.bookofdragons.entity.ai;

import net.magister.bookofdragons.entity.base.dragon.DragonBase;

import java.util.ArrayList;
import java.util.List;

public class BehaviorTree {
    private final DragonBase entity;
    private final List<BehaviorNode> rootNodes = new ArrayList<>();
    private BehaviorNode currentNode;

    public BehaviorTree(DragonBase entity) {
        this.entity = entity;
    }

    public void addRootNode(BehaviorNode node) {
        rootNodes.add(node);
    }

    public void tick() {
        for (BehaviorNode node : rootNodes) {
            if (node.shouldRun(entity)) {
                node.run(entity);
                currentNode = node;
                break;
            }
        }
    }

    public BehaviorNode getCurrentNode() {
        return currentNode;
    }
}