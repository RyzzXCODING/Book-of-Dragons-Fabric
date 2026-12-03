package net.magister.bookofdragons.entity.component.state;

import net.magister.bookofdragons.entity.component.IFaunaComponent;
import net.magister.bookofdragons.entity.base.dragon.DragonBase;
import net.magister.bookofdragons.entity.component.locomotion.LocomotionMode;
import net.magister.bookofdragons.entity.component.locomotion.LocomotionComponent;

public class AnimationStateComponent implements IFaunaComponent {
    private final DragonBase entity;
    private String currentAnimation = "idle";
    private String previousAnimation = "idle";
    private int animationTicks = 0;
    private boolean animationChanged = false;
    private float transitionTicks = 2.0f;
    private boolean loop = true;

    public AnimationStateComponent(DragonBase entity) {
        this.entity = entity;
    }

    public String getCurrentAnimation() {
        return currentAnimation;
    }

    public void setAnimation(String animation) {
        if (!animation.equals(currentAnimation)) {
            previousAnimation = currentAnimation;
            currentAnimation = animation;
            animationTicks = 0;
            animationChanged = true;
        }
    }

    public void setAnimation(String animation, boolean loop) {
        this.loop = loop;
        setAnimation(animation);
    }

    public String getPreviousAnimation() {
        return previousAnimation;
    }

    public int getAnimationTicks() {
        return animationTicks;
    }

    public boolean isAnimationChanged() {
        return animationChanged;
    }

    public float getTransitionTicks() {
        return transitionTicks;
    }

    public boolean isLoop() {
        return loop;
    }

    public void updateFromLocomotion(LocomotionComponent locomotion) {
        if (locomotion.isSitting()) {
            setAnimation("sit");
        } else if (locomotion.isAirborne()) {
            if (locomotion.isBoosting()) {
                setAnimation("boost");
            } else if (locomotion.isDiving()) {
                setAnimation("dive");
            } else if (locomotion.isClimbing()) {
                setAnimation("flyup");
            } else if (locomotion.isHovering()) {
                setAnimation("hover");
            } else if (locomotion.isAccelerating()) {
                setAnimation("fly");
            } else {
                setAnimation("glide");
            }
        } else if (locomotion.isAquatic()) {
            setAnimation("swim");
        } else if (locomotion.getSpeed() > locomotion.getMaxRunSpeed() * 0.9) {
            setAnimation("run");
        } else if (locomotion.getSpeed() > locomotion.getMaxWalkSpeed() * 0.1) {
            setAnimation("walk");
        } else {
            setAnimation("idle");
        }
    }

    @Override
    public void onAdd() {
    }

    @Override
    public void onRemove() {
    }

    @Override
    public void tick() {
        animationTicks++;
        animationChanged = false;
    }

    @Override
    public void onSync() {
    }
}