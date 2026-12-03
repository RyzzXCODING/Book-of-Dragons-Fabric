package net.magister.bookofdragons.compat;

import net.minecraft.entity.LivingEntity;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.ai.navigation.PathType;

public class PathCosts {
    public static void applyDragon(Mob mob) {
        PathNavigation navigation = mob.getNavigation();
        if (navigation != null) {
            // Set path costs for dragon movement
            navigation.setCanOpenDoors(false);
            navigation.setCanFloat(true);
            navigation.setCanPassDoors(true);
        }
    }
}