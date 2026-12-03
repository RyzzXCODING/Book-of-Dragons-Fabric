package net.magister.bookofdragons.block.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.function.Supplier;

public class PlaceableDragonScaleBlock extends Block {
    public static final IntegerProperty AMOUNT = IntegerProperty.create("amount", 1, 4);
    public static final DirectionProperty FACING = BlockStateProperties.HORIZONTAL_FACING;
    private static final VoxelShape SHAPE = Block.box(0.0, 0.0, 0.0, 16.0, 1.0, 16.0);
    private final Supplier<Item> scaleItem;

    public PlaceableDragonScaleBlock(BlockBehaviour.Properties properties, Supplier<Item> scaleItem) {
        super(properties);
        this.scaleItem = scaleItem;
        this.registerDefaultState(this.stateDefinition.any().setValue(AMOUNT, 1).setValue(FACING, Direction.NORTH));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(AMOUNT, FACING);
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        int currentAmount;
        BlockState existingState = context.getLevel().getBlockState(context.getClickedPos());
        if (existingState.is(this) && (currentAmount = existingState.getValue(AMOUNT)) < 4) {
            return existingState.setValue(AMOUNT, currentAmount + 1);
        }
        Direction randomFacing = Direction.Plane.HORIZONTAL.getRandomDirection(context.getLevel().getRandom());
        return this.defaultBlockState().setValue(AMOUNT, 1).setValue(FACING, randomFacing);
    }

    @Override
    protected ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
        int currentAmount;
        ItemStack heldItem = player.getItemInHand(hand);
        if (heldItem.is(this.scaleItem.get()) && (currentAmount = state.getValue(AMOUNT)) < 4) {
            if (!level.isClientSide()) {
                level.setBlock(pos, state.setValue(AMOUNT, currentAmount + 1), 3);
                if (!player.isCreative()) {
                    heldItem.shrink(1);
                }
            }
            return ItemInteractionResult.sidedSuccess(level.isClientSide());
        }
        return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
    }

    @Override
    public boolean canBeReplaced(BlockState state, BlockPlaceContext context) {
        if (context.getItemInHand().is(this.scaleItem.get())) {
            int currentAmount = state.getValue(AMOUNT);
            return currentAmount < 4;
        }
        return false;
    }

    @Override
    public boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        BlockPos below = pos.below();
        BlockState belowState = level.getBlockState(below);
        return belowState.isFaceSturdy(level, below, Direction.UP);
    }

    @Override
    public BlockState updateShape(BlockState state, Direction direction, BlockState neighborState, LevelAccessor level, BlockPos currentPos, BlockPos neighborPos) {
        return !state.canSurvive(level, currentPos) ? Blocks.AIR.defaultBlockState() : super.updateShape(state, direction, neighborState, level, currentPos, neighborPos);
    }
}