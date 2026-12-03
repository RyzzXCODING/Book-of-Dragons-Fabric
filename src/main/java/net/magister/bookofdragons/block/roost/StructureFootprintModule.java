package net.magister.bookofdragons.block.roost;

import net.magister.bookofdragons.BookOfDragons;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Vec3i;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

import java.util.ArrayDeque;
import java.util.HashSet;

public class StructureFootprintModule implements net.magister.liberanimalium.roost.RoostModule {
    private static final int RADIUS = 32;
    private boolean scanned;

    @Override
    public String id() {
        return "footprint";
    }

    @Override
    public void onHeartbeat(net.magister.liberanimalium.roost.RoostBlockEntity roost, ServerLevel level) {
        BlockPos origin;
        if (this.scanned || roost.placedByPlayer()) {
            return;
        }
        this.scanned = true;
        if (roost.hasFootprint()) {
            return;
        }
        BlockPos min = origin = roost.getBlockPos();
        BlockPos max = origin;
        HashSet<BlockPos> visited = new HashSet<>();
        ArrayDeque<BlockPos> queue = new ArrayDeque<>();
        queue.add(origin);
        while (!queue.isEmpty()) {
            BlockState state;
            BlockPos current = queue.poll();
            if (!visited.add(current) || current.distManhattan(origin) > RADIUS || (state = level.getBlockState(current)).isAir() || isNatural(state)) continue;
            min = new BlockPos(Math.min(min.getX(), current.getX()), Math.min(min.getY(), current.getY()), Math.min(min.getZ(), current.getZ()));
            max = new BlockPos(Math.max(max.getX(), current.getX()), Math.max(max.getY(), current.getY()), Math.max(max.getZ(), current.getZ()));
            for (Direction dir : Direction.values()) {
                queue.add(current.relative(dir));
            }
        }
        roost.setFootprint(min, max);
        BookOfDragons.LOGGER.debug("Roost at {} scanned: footprint {} to {}", origin, min, max);
    }

    private static boolean isNatural(BlockState state) {
        return state.is(BlockTags.DIRT) || state.is(BlockTags.BASE_STONE_OVERWORLD) || state.is(Blocks.GRASS_BLOCK) || state.is(Blocks.SAND) || state.is(Blocks.GRAVEL) || state.is(BlockTags.LEAVES) || state.is(BlockTags.LOGS) || state.is(Blocks.WATER) || state.is(Blocks.LAVA);
    }

    @Override
    public void save(CompoundTag tag) {
        tag.putBoolean("Scanned", this.scanned);
    }

    @Override
    public void load(CompoundTag tag) {
        this.scanned = tag.getBoolean("Scanned");
    }
}