package net.magister.bookofdragons.block.entity;

import net.magister.bookofdragons.block.ModBlocks;
import net.magister.bookofdragons.platform.Registrar;
import net.magister.bookofdragons.platform.RegistryEntry;
import net.magister.bookofdragons.platform.Services;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;

public class ModBlockEntities {
    public static final Registrar<BlockEntityType<?>> BLOCK_ENTITIES = Services.getInstance().registries().create(Registries.BLOCK_ENTITY_TYPE, "bookofdragons");
    public static final RegistryEntry<BlockEntityType<RoostControllerBlockEntity>> ROOST_CONTROLLER_ENTITY = BLOCK_ENTITIES.register("roost_controller_entity", () -> BlockEntityType.Builder.of(RoostControllerBlockEntity::new, ModBlocks.ROOST_CONTROLLER.get()).build(null));

    public static void register() {
    }
}