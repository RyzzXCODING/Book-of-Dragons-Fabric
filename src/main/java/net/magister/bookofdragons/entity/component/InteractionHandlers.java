package net.magister.bookofdragons.entity.component;

import net.magister.bookofdragons.entity.base.dragon.DragonBase;
import net.magister.bookofdragons.entity.component.interaction.*;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

import java.util.UUID;

public class InteractionHandlers {

    public static class TamingInteractionHandler implements IFaunaInteractionHandler {
        @Override
        public InteractionResult interact(DragonBase dragon, Player player, InteractionHand hand, ItemStack stack) {
            return InteractionResult.PASS;
        }

        @Override
        public boolean canInteract(DragonBase dragon, Player player, InteractionHand hand, ItemStack stack) {
            return false;
        }

        public void tickHolds(DragonBase dragon) {
            // Handle taming holds
        }

        public int holdFor(UUID courter) {
            return 0;
        }
    }

    public static class WashingInteractionHandler implements IFaunaInteractionHandler {
        @Override
        public InteractionResult interact(DragonBase dragon, Player player, InteractionHand hand, ItemStack stack) {
            return InteractionResult.PASS;
        }

        @Override
        public boolean canInteract(DragonBase dragon, Player player, InteractionHand hand, ItemStack stack) {
            return false;
        }
    }

    public static class ShearingInteractionHandler implements IFaunaInteractionHandler {
        @Override
        public InteractionResult interact(DragonBase dragon, Player player, InteractionHand hand, ItemStack stack) {
            return InteractionResult.PASS;
        }

        @Override
        public boolean canInteract(DragonBase dragon, Player player, InteractionHand hand, ItemStack stack) {
            return false;
        }
    }

    public static class SaddleInteractionHandler implements IFaunaInteractionHandler {
        @Override
        public InteractionResult interact(DragonBase dragon, Player player, InteractionHand hand, ItemStack stack) {
            return InteractionResult.PASS;
        }

        @Override
        public boolean canInteract(DragonBase dragon, Player player, InteractionHand hand, ItemStack stack) {
            return false;
        }
    }

    public static class FeedingInteractionHandler implements IFaunaInteractionHandler {
        @Override
        public InteractionResult interact(DragonBase dragon, Player player, InteractionHand hand, ItemStack stack) {
            return InteractionResult.PASS;
        }

        @Override
        public boolean canInteract(DragonBase dragon, Player player, InteractionHand hand, ItemStack stack) {
            return false;
        }
    }

    public static class SpeciesChannelInteractionHandler implements IFaunaInteractionHandler {
        @Override
        public InteractionResult interact(DragonBase dragon, Player player, InteractionHand hand, ItemStack stack) {
            return InteractionResult.PASS;
        }

        @Override
        public boolean canInteract(DragonBase dragon, Player player, InteractionHand hand, ItemStack stack) {
            return false;
        }
    }
}