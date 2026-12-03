package net.magister.bookofdragons.block.roost;

import net.magister.bookofdragons.block.ModBlocks;
import net.magister.bookofdragons.block.custom.PlaceableDragonScaleBlock;
import net.magister.bookofdragons.entity.base.dragon.DragonBase;
import net.magister.bookofdragons.entity.data.DragonType;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;

import java.util.Iterator;

public class ScaleDecorationModule implements net.magister.liberanimalium.roost.RoostModule {
    private static final int MIN_PILES = 2;
    private static final int MAX_PILES = 6;
    private static final int SPREAD = 15;
    private static final int HEIGHT = 6;

    @Override
    public String id() {
        return "scales";
    }

    @Override
    public void onClaim(net.magister.liberanimalium.roost.RoostBlockEntity roost, ServerLevel level, net.magister.liberanimalium.chassis.FaunaBase claimant) {
        if (!(claimant instanceof DragonBase)) {
            return;
        }
        DragonBase dragon = (DragonBase) claimant;
        Block scales = scalesOf(dragon.getDragonType());
        if (scales == null) {
            return;
        }
        BlockPos origin = roost.getBlockPos();
        int clusters = Math.min(2 + level.random.nextInt(5), 6 - piles(level, origin));
        for (int i = 0; i < clusters; ++i) {
            BlockPos target = origin.offset(level.random.nextInt(31) - 15, 0, level.random.nextInt(31) - 15);
            BlockPos floor = floorNear(level, target, origin.getY());
            if (floor == null) continue;
            BlockState state = scales.defaultBlockState()
                .setValue(PlaceableDragonScaleBlock.AMOUNT, 1 + level.random.nextInt(4))
                .setValue(PlaceableDragonScaleBlock.FACING, Direction.Plane.HORIZONTAL.getRandomDirection(level.random));
            level.setBlock(floor, state, 3);
        }
    }

    private static int piles(ServerLevel level, BlockPos origin) {
        int found = 0;
        Iterator<BlockPos> iterator = BlockPos.betweenClosedStream(origin.offset(-15, -6, -15), origin.offset(15, 6, 15)).iterator();
        while (iterator.hasNext()) {
            BlockPos at = iterator.next();
            if (level.getBlockState(at).getBlock() instanceof PlaceableDragonScaleBlock) {
                if (++found >= 6) break;
            }
        }
        return found;
    }

    private static BlockPos floorNear(ServerLevel level, BlockPos column, int roostY) {
        for (int dy = 6; dy >= -6; --dy) {
            BlockPos at = column.atY(roostY + dy);
            BlockPos below = at.below();
            if (!level.getBlockState(at).isAir() || !level.getBlockState(below).isFaceSturdy(level, below, Direction.UP)) continue;
            return at;
        }
        return null;
    }

    private static Block scalesOf(DragonType type) {
        return switch (type) {
            case NIGHTFURY -> ModBlocks.PLACEABLE_NIGHTFURY_SCALES.get();
            case DEADLY_NADDER -> ModBlocks.PLACEABLE_NADDER_SCALES.get();
            case MONSTROUS_NIGHTMARE -> ModBlocks.PLACEABLE_NIGHTMARE_SCALES.get();
            case GRONCKLE -> ModBlocks.PLACEABLE_GRONCKLE_SCALES.get();
            case HIDEOUS_ZIPPLEBACK -> ModBlocks.PLACEABLE_ZIPPLEBACK_SCALES.get();
            case SKRILL -> ModBlocks.PLACEABLE_SKRILL_SCALES.get();
            case WHISPERING_DEATH -> ModBlocks.PLACEABLE_WHISPERINGDEATH_SCALES.get();
            case TERRIBLE_TERROR -> ModBlocks.PLACEABLE_TERRIBLETERROR_SCALES.get();
            case SPEED_STINGER -> ModBlocks.PLACEABLE_SPEEDSTINGER_SCALES.get();
            default -> null;
        };
    }
}