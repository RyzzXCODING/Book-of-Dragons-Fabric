package net.magister.bookofdragons.block.custom;

import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.Hand;
import net.minecraft.util.ActionResult;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.world.World;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.BlockState;
import net.minecraft.state.property.Properties;
import net.minecraft.state.property.EnumProperty;
import net.minecraft.state.property.IntProperty;
import net.minecraft.util.shape.VoxelShape;

import java.util.function.Supplier;

public class PlaceableDragonScaleBlock extends Block {
    public static final IntProperty AMOUNT = IntProperty.create("amount", 1, 4);
    public static final EnumProperty<Direction> FACING = EnumProperty.of("facing", Direction.class);
    private static final VoxelShape SHAPE = Block.createCuboidShape(0.0, 0.0, 0.0, 16.0, 1.0, 16.0);
    private final Supplier<Item> scaleItem;

    public PlaceableDragonScaleBlock(AbstractBlock.Settings properties, Supplier<Item> scaleItem) {
        super(properties);
        this.scaleItem = scaleItem;
    }

    @Override
    public BlockState getStateForPlacement(ItemPlacementContext context) {
        int currentAmount;
        BlockState existingState = context.getWorld().getBlockState(context.getBlockPos());
        if (existingState.isOf(this) && (currentAmount = existingState.get(AMOUNT)) < 4) {
            return existingState.with(AMOUNT, currentAmount + 1);
        }
        Direction randomFacing = Direction.Type.HORIZONTAL.getRandom(context.getWorld().getRandom());
        return this.getDefaultState().with(AMOUNT, 1).with(FACING, randomFacing);
    }

    @Override
    public ActionResult useOn(ItemStack stack, BlockState state, World level, BlockPos pos, PlayerEntity player, Hand hand) {
        int currentAmount;
        ItemStack heldItem = player.getStackInHand(hand);
        if (heldItem.isOf(this.scaleItem.get()) && (currentAmount = state.get(AMOUNT)) < 4) {
            if (!level.isClient) {
                level.setBlockState(pos, state.with(AMOUNT, currentAmount + 1), 3);
                if (!player.isCreative()) {
                    heldItem.decrement(1);
                }
            }
            return ActionResult.success(level.isClient);
        }
        return ActionResult.FAIL;
    }

    @Override
    public boolean canBeReplaced(BlockState state, ItemPlacementContext context) {
        if (context.getStack().isOf(this.scaleItem.get())) {
            int currentAmount = state.get(AMOUNT);
            return currentAmount < 4;
        }
        return false;
    }

    @Override
    public boolean canSurvive(BlockState state, World level, BlockPos pos) {
        BlockPos below = pos.down();
        BlockState belowState = level.getBlockState(below);
        return belowState.isSideSolidFullSquare(level, below, Direction.UP);
    }

    @Override
    public BlockState updateShape(BlockState state, Direction direction, BlockState neighborState, World level, BlockPos currentPos, BlockPos neighborPos) {
        if (!state.canSurvive(level, currentPos)) {
            return Blocks.AIR.getDefaultState();
        }
        return super.updateShape(state, direction, neighborState, level, currentPos, neighborPos);
    }
}