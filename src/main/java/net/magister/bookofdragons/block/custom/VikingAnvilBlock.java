package net.magister.bookofdragons.block.custom;

import net.minecraft.util.math.BlockPos;
import net.minecraft.block.Block;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.BlockState;
import net.minecraft.util.shape.VoxelShape;

public class VikingAnvilBlock extends Block {
    private static final VoxelShape SHAPE = Block.createCuboidShape(0.0, 0.0, 0.0, 16.0, 4.0, 16.0);

    public VikingAnvilBlock(AbstractBlock.Settings properties) {
        super(properties);
    }
}