package net.magister.bookofdragons.entity.component.locomotion;

import net.magister.bookofdragons.entity.component.IFaunaComponent;
import net.magister.bookofdragons.entity.base.dragon.DragonBase;

public class LocomotionComponent implements IFaunaComponent {
    private final DragonBase entity;
    private LocomotionMode currentMode = LocomotionMode.IDLE;
    private boolean isAirborne = false;
    private boolean isGrounded = true;
    private boolean isAquatic = false;
    private double speed = 0.0;
    private double maxWalkSpeed = 1.0;
    private double maxRunSpeed = 2.0;
    private double maxFlySpeed = 1.5;
    private double maxSwimSpeed = 0.6;
    private boolean isSitting = false;
    private boolean isIncacitated = false;
    private boolean isDiving = false;
    private boolean isHovering = false;
    private boolean isBoosting = false;
    private boolean isBraking = false;
    private boolean isAccelerating = false;
    private boolean isDodgeRolling = false;
    private boolean isWallHit = false;
    private boolean isClimbing = false;

    public LocomotionComponent(DragonBase entity) {
        this.entity = entity;
    }

    public LocomotionMode getCurrentMode() {
        return currentMode;
    }

    public void setMode(LocomotionMode mode) {
        this.currentMode = mode;
    }

    public boolean isAirborne() {
        return isAirborne;
    }

    public void setAirborne(boolean airborne) {
        this.isAirborne = airborne;
    }

    public boolean isGrounded() {
        return isGrounded;
    }

    public void setGrounded(boolean grounded) {
        this.isGrounded = grounded;
    }

    public boolean isAquatic() {
        return isAquatic;
    }

    public void setAquatic(boolean aquatic) {
        this.isAquatic = aquatic;
    }

    public double getSpeed() {
        return speed;
    }

    public void setSpeed(double speed) {
        this.speed = speed;
    }

    public double getMaxWalkSpeed() {
        return maxWalkSpeed;
    }

    public double getMaxRunSpeed() {
        return maxRunSpeed;
    }

    public double getMaxFlySpeed() {
        return maxFlySpeed;
    }

    public double getMaxSwimSpeed() {
        return maxSwimSpeed;
    }

    public boolean isSitting() {
        return isSitting;
    }

    public void setSitting(boolean sitting) {
        this.isSitting = sitting;
    }

    public boolean isIncacitated() {
        return isIncacitated;
    }

    public void setIncacitated(boolean incapacitated) {
        this.isIncacitated = incapacitated;
    }

    public boolean isDiving() {
        return isDiving;
    }

    public void setDiving(boolean diving) {
        this.isDiving = diving;
    }

    public boolean isHovering() {
        return isHovering;
    }

    public void setHovering(boolean hovering) {
        this.isHovering = hovering;
    }

    public boolean isBoosting() {
        return isBoosting;
    }

    public void setBoosting(boolean boosting) {
        this.isBoosting = boosting;
    }

    public boolean isBraking() {
        return isBraking;
    }

    public void setBraking(boolean braking) {
        this.isBraking = braking;
    }

    public boolean isAccelerating() {
        return isAccelerating;
    }

    public void setAccelerating(boolean accelerating) {
        this.isAccelerating = accelerating;
    }

    public boolean isDodgeRolling() {
        return isDodgeRolling;
    }

    public void setDodgeRolling(boolean dodgeRolling) {
        this.isDodgeRolling = dodgeRolling;
    }

    public boolean isWallHit() {
        return isWallHit;
    }

    public void setWallHit(boolean wallHit) {
        this.isWallHit = wallHit;
    }

    public boolean isClimbing() {
        return isClimbing;
    }

    public void setClimbing(boolean climbing) {
        this.isClimbing = climbing;
    }

    @Override
    public void onAdd() {
        // Initialize locomotion
    }

    @Override
    public void onRemove() {
        // Cleanup locomotion
    }

    @Override
    public void tick() {
        // Update locomotion state each tick
    }

    @Override
    public void onSync() {
        // Sync locomotion state to clients
    }
}