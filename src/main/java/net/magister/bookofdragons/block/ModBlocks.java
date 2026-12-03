package net.magister.bookofdragons.block;

import net.magister.bookofdragons.block.custom.PlaceableDragonScaleBlock;
import net.magister.bookofdragons.block.custom.RoostControllerBlock;
import net.magister.bookofdragons.block.custom.VikingAnvilBlock;
import net.magister.bookofdragons.item.ModItems;
import net.magister.bookofdragons.platform.Registrar;
import net.magister.bookofdragons.platform.RegistryEntry;
import net.magister.bookofdragons.platform.Services;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;

import java.util.function.Supplier;

public class ModBlocks {
    public static final Registrar<Block> BLOCKS = Services.getInstance().registries().create(Registries.BLOCK, "bookofdragons");
    public static final RegistryEntry<Block> VIKING_ANVIL = registerBlockWithItem("viking_anvil", () -> new VikingAnvilBlock(BlockBehaviour.Properties.of().strength(5.0f, 1200.0f).requiresCorrectToolForDrops().sound(SoundType.ANVIL).noOcclusion()));
    public static final RegistryEntry<Block> PLACEABLE_NIGHTFURY_SCALES = BLOCKS.register("placeable_nightfury_scales", () -> new PlaceableDragonScaleBlock(BlockBehaviour.Properties.of().instabreak().sound(SoundType.WOOL).noCollission().noOcclusion(), ModItems.NIGHTFURY_SCALES::get));
    public static final RegistryEntry<Block> PLACEABLE_NADDER_SCALES = BLOCKS.register("placeable_nadder_scales", () -> new PlaceableDragonScaleBlock(BlockBehaviour.Properties.of().instabreak().sound(SoundType.WOOL).noCollission().noOcclusion(), ModItems.DEADLYNADDER_SCALES::get));
    public static final RegistryEntry<Block> PLACEABLE_NIGHTMARE_SCALES = BLOCKS.register("placeable_nightmare_scales", () -> new PlaceableDragonScaleBlock(BlockBehaviour.Properties.of().instabreak().sound(SoundType.WOOL).noCollission().noOcclusion(), ModItems.MONSTROUSNIGHTMARE_SCALES::get));
    public static final RegistryEntry<Block> PLACEABLE_GRONCKLE_SCALES = BLOCKS.register("placeable_gronckle_scales", () -> new PlaceableDragonScaleBlock(BlockBehaviour.Properties.of().instabreak().sound(SoundType.WOOL).noCollission().noOcclusion(), ModItems.GRONCKLE_SCALES::get));
    public static final RegistryEntry<Block> PLACEABLE_ZIPPLEBACK_SCALES = BLOCKS.register("placeable_zippleback_scales", () -> new PlaceableDragonScaleBlock(BlockBehaviour.Properties.of().instabreak().sound(SoundType.WOOL).noCollission().noOcclusion(), ModItems.ZIPPLEBACK_SCALES::get));
    public static final RegistryEntry<Block> PLACEABLE_SKRILL_SCALES = BLOCKS.register("placeable_skrill_scales", () -> new PlaceableDragonScaleBlock(BlockBehaviour.Properties.of().instabreak().sound(SoundType.WOOL).noCollission().noOcclusion(), ModItems.SKRILL_SCALES::get));
    public static final RegistryEntry<Block> PLACEABLE_WHISPERINGDEATH_SCALES = BLOCKS.register("placeable_whisperingdeath_scales", () -> new PlaceableDragonScaleBlock(BlockBehaviour.Properties.of().instabreak().sound(SoundType.WOOL).noCollission().noOcclusion(), ModItems.WHISPERINGDEATH_SCALES::get));
    public static final RegistryEntry<Block> PLACEABLE_TERRIBLETERROR_SCALES = BLOCKS.register("placeable_terribleterror_scales", () -> new PlaceableDragonScaleBlock(BlockBehaviour.Properties.of().instabreak().sound(SoundType.WOOL).noCollission().noOcclusion(), ModItems.TERRIBLE_TERROR_SCALES::get));
    public static final RegistryEntry<Block> PLACEABLE_HOBGOBBLER_SCALES = BLOCKS.register("placeable_hobgobbler_scales", () -> new PlaceableDragonScaleBlock(BlockBehaviour.Properties.of().instabreak().sound(SoundType.WOOL).noCollission().noOcclusion(), ModItems.HOBGOBBLER_SCALES::get));
    public static final RegistryEntry<Block> PLACEABLE_SPEEDSTINGER_SCALES = BLOCKS.register("placeable_speedstinger_scales", () -> new PlaceableDragonScaleBlock(BlockBehaviour.Properties.of().instabreak().sound(SoundType.WOOL).noCollission().noOcclusion(), ModItems.SPEED_STINGER_SCALES::get));
    public static final RegistryEntry<Block> ROOST_CONTROLLER = registerBlockWithItem("roost_controller", () -> new RoostControllerBlock(BlockBehaviour.Properties.of().strength(1.5f).sound(SoundType.GRASS).noOcclusion()));

    private static <T extends Block> RegistryEntry<T> registerBlockWithItem(String name, Supplier<T> block) {
        RegistryEntry<T> toReturn = BLOCKS.register(name, block);
        ModItems.ITEMS.register(name, () -> new BlockItem(toReturn.get(), new Item.Properties()));
        return toReturn;
    }

    public static void register() {
    }
}