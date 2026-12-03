package net.magister.bookofdragons.worldgen;

import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.magister.bookofdragons.block.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessor;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessorType;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;

import javax.annotation.Nullable;

public class DragonSpawnProcessor extends StructureProcessor {
    public static final MapCodec<DragonSpawnProcessor> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App) Codec.STRING.optionalFieldOf("archetype", "cliff").forGetter(p -> p.archetype)).apply((Applicative) instance, DragonSpawnProcessor::new));
    private final String archetype;

    public DragonSpawnProcessor(String archetype) {
        this.archetype = archetype;
    }

    public DragonSpawnProcessor() {
        this("cliff");
    }

    @Nullable
    @Override
    public StructureTemplate.StructureBlockInfo processBlock(LevelReader level, BlockPos pos, BlockPos pivot, StructureTemplate.StructureBlockInfo ignored, StructureTemplate.StructureBlockInfo blockInfo, StructurePlaceSettings settings) {
        BlockState state = blockInfo.state();
        if (state.is(Blocks.WHITE_WOOL)) {
            net.magister.bookofdragons.BookOfDragons.LOGGER.debug("=== ROOST CONTROLLER PLACEMENT === Archetype: {} at worldPos: {}", this.archetype, blockInfo.pos());
            BlockState controllerState = ModBlocks.ROOST_CONTROLLER.get().defaultBlockState();
            CompoundTag beTag = new CompoundTag();
            beTag.putString("Archetype", this.archetype);
            beTag.putString("id", "bookofdragons:roost_controller_entity");
            net.magister.bookofdragons.BookOfDragons.LOGGER.debug("Successfully returned RoostControllerBlock for placement at {}", blockInfo.pos());
            return new StructureTemplate.StructureBlockInfo(blockInfo.pos(), controllerState, beTag);
        }
        return blockInfo;
    }

    @Override
    protected StructureProcessorType<?> getType() {
        return ModStructureProcessors.DRAGON_SPAWN.get();
    }
}