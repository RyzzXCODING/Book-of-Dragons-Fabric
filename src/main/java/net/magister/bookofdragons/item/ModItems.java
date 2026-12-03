package net.magister.bookofdragons.item;

import net.magister.bookofdragons.block.ModBlocks;
import net.magister.bookofdragons.entity.ModEntities;
import net.magister.bookofdragons.entity.custom.toy.PlushEntity;
import net.magister.bookofdragons.entity.custom.toy.PlushKind;
import net.magister.bookofdragons.entity.data.DragonType;
import net.magister.bookofdragons.item.custom.BookOfDragonsItem;
import net.magister.bookofdragons.item.custom.DragonDebugTameStick;
import net.magister.bookofdragons.item.custom.DragonRoostMapItem;
import net.magister.bookofdragons.item.custom.DragonWhistleItem;
import net.magister.bookofdragons.item.custom.FireproofScalemailItem;
import net.magister.bookofdragons.item.custom.PaintballItem;
import net.magister.bookofdragons.item.custom.PlaceableFireproofScalesItem;
import net.magister.bookofdragons.item.custom.PlushItem;
import net.magister.bookofdragons.item.custom.RattlestaffItem;
import net.magister.bookofdragons.platform.Registrar;
import net.magister.bookofdragons.platform.RegistryEntry;
import net.magister.bookofdragons.platform.Services;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.levelgen.structure.Structure;

import java.util.List;
import java.util.function.Supplier;

public class ModItems {
    public static final Registrar<Item> ITEMS = Services.getInstance().registries().create(Registries.ITEM, "bookofdragons");
    public static final RegistryEntry<Item> RATTLE_STAFF = ITEMS.register("rattlestaff", () -> new RattlestaffItem(new Item.Properties().stacksTo(1)));
    public static final RegistryEntry<Item> DRAGON_WHISTLE = ITEMS.register("dragon_whistle", () -> new DragonWhistleItem(new Item.Properties().stacksTo(1)));
    public static final RegistryEntry<Item> BOOK_OF_DRAGONS = ITEMS.register("book_of_dragons", () -> new BookOfDragonsItem(new Item.Properties().stacksTo(1).fireResistant()));
    public static final RegistryEntry<Item> DEBUG_TAME_STICK = ITEMS.register("debug_tame_stick", () -> new DragonDebugTameStick(new Item.Properties().stacksTo(1)));
    public static final RegistryEntry<Item> SHEEP_PLUSH = plush("sheep_plush", ModEntities.SHEEP_PLUSH, PlushKind.SHEEP);
    public static final RegistryEntry<Item> FURY_PLUSH = plush("fury_plush", ModEntities.FURY_PLUSH, PlushKind.FURY);
    public static final RegistryEntry<Item> FISH_PLUSH = plush("fish_plush", ModEntities.FISH_PLUSH, PlushKind.FISH);
    public static final RegistryEntry<Item> STEAK_PLUSH = plush("steak_plush", ModEntities.STEAK_PLUSH, PlushKind.STEAK);
    public static final RegistryEntry<Item> BALL_PLUSH = plush("ball_plush", ModEntities.BALL_PLUSH, PlushKind.BALL);
    public static final RegistryEntry<Item> TERROR_PLUSH = plush("terror_plush", ModEntities.TERROR_PLUSH, PlushKind.TERROR);
    public static final RegistryEntry<Item> NIGHTMARE_PLUSH = plush("nightmare_plush", ModEntities.NIGHTMARE_PLUSH, PlushKind.NIGHTMARE);
    public static final RegistryEntry<Item> SPEEDSTINGER_PLUSH = plush("speedstinger_plush", ModEntities.SPEEDSTINGER_PLUSH, PlushKind.STINGER);
    public static final RegistryEntry<Item> SKRILL_PLUSH = plush("skrill_plush", ModEntities.SKRILL_PLUSH, PlushKind.SKRILL);
    public static final RegistryEntry<Item> GHAST_PLUSH = ModEntities.GHAST_PLUSH != null ? plush("ghast_plush", ModEntities.GHAST_PLUSH, PlushKind.GHAST) : null;
    public static final RegistryEntry<Item> PAINTBALL = ITEMS.register("paintball", () -> new PaintballItem(false, new Item.Properties().stacksTo(16)));
    public static final RegistryEntry<Item> GLOW_PAINTBALL = ITEMS.register("glow_paintball", () -> new PaintballItem(true, new Item.Properties().stacksTo(16)));
    public static final RegistryEntry<Item> ADVANCEMENT_ICON = ITEMS.register("advancement_icon", () -> new Item(new Item.Properties().stacksTo(1)));
    public static final RegistryEntry<Item> CLIFF_ROOST_MAP = roostMap("cliff_roost_map", "roost_cliff", "Cliff Roost", 7372944);
    public static final RegistryEntry<Item> STRIKE_ROOST_MAP = roostMap("strike_roost_map", "roost_strike", "Strike Roost", 4734347);
    public static final RegistryEntry<Item> CAVE_ROOST_MAP = roostMap("cave_roost_map", "roost_cave", "Cave Roost", 9127187);
    public static final RegistryEntry<Item> GLADE_ROOST_MAP = roostMap("glade_roost_map", "roost_glade", "Glade Roost", 0x228B22);
    public static final RegistryEntry<Item> WETLAND_ROOST_MAP = roostMap("wetland_roost_map", "roost_wetland", "Wetland Roost", 3050327);
    public static final RegistryEntry<Item> BARRENS_ROOST_MAP = roostMap("barrens_roost_map", "roost_barrens", "Barrens Roost", 16729344);
    public static final RegistryEntry<Item> NIGHTFURY_SCALES = scales("nightfury_scales", ModBlocks.PLACEABLE_NIGHTFURY_SCALES, DragonType.NIGHTFURY, 0x2C2C2C);
    public static final RegistryEntry<Item> DEADLYNADDER_SCALES = scales("deadlynadder_scales", ModBlocks.PLACEABLE_NADDER_SCALES, DragonType.DEADLY_NADDER, 16766720);
    public static final RegistryEntry<Item> MONSTROUSNIGHTMARE_SCALES = scales("monstrousnightmare_scales", ModBlocks.PLACEABLE_NIGHTMARE_SCALES, DragonType.MONSTROUS_NIGHTMARE, 16729344);
    public static final RegistryEntry<Item> GRONCKLE_SCALES = scales("gronckle_scales", ModBlocks.PLACEABLE_GRONCKLE_SCALES, DragonType.GRONCKLE, 9127187);
    public static final RegistryEntry<Item> ZIPPLEBACK_SCALES = scales("hideouszippleback_scales", ModBlocks.PLACEABLE_ZIPPLEBACK_SCALES, DragonType.HIDEOUS_ZIPPLEBACK, 3329330);
    public static final RegistryEntry<Item> SKRILL_SCALES = scales("skrill_scales", ModBlocks.PLACEABLE_SKRILL_SCALES, DragonType.SKRILL, 9662683);
    public static final RegistryEntry<Item> WHISPERINGDEATH_SCALES = scales("whisperingdeath_scales", ModBlocks.PLACEABLE_WHISPERINGDEATH_SCALES, DragonType.WHISPERING_DEATH, 9127187);
    public static final RegistryEntry<Item> TERRIBLE_TERROR_SCALES = scales("terrible_terror_scales", ModBlocks.PLACEABLE_TERRIBLETERROR_SCALES, DragonType.TERRIBLE_TERROR, 3050327);
    public static final RegistryEntry<Item> HOBGOBBLER_SCALES = scales("hobgobbler_scales", ModBlocks.PLACEABLE_HOBGOBBLER_SCALES, DragonType.HOBGOBBLER, 7048739);
    public static final RegistryEntry<Item> SPEED_STINGER_SCALES = scales("speed_stinger_scales", ModBlocks.PLACEABLE_SPEEDSTINGER_SCALES, DragonType.SPEED_STINGER, 16766720);
    public static final RegistryEntry<Item> FIREPROOF_SCALEMAIL = ITEMS.register("fireproof_scalemail", () -> new FireproofScalemailItem(new Item.Properties().stacksTo(16).fireResistant()));
    public static final RegistryEntry<Item> GRONCKLE_IRON = ITEMS.register("gronckle_iron", () -> new Item(new Item.Properties().stacksTo(64)));
    public static final RegistryEntry<Item> NIGHTFURY_SPAWN_EGG = spawnEgg(ModEntities.NIGHTFURY, 0xFFFFFF, 0xFFFFFF);
    public static final RegistryEntry<Item> DEADLYNADDER_SPAWN_EGG = spawnEgg(ModEntities.DEADLYNADDER, 0xFFFFFF, 0xFFFFFF);
    public static final RegistryEntry<Item> MONSTROUSNIGHTMARE_SPAWN_EGG = spawnEgg(ModEntities.MONSTROUSNIGHTMARE, 0xFFFFFF, 0xFFFFFF);
    public static final RegistryEntry<Item> GRONCKLE_SPAWN_EGG = spawnEgg(ModEntities.GRONCKLE, 0xFFFFFF, 0xFFFFFF);
    public static final RegistryEntry<Item> HIDEOUS_ZIPPLEBACK_SPAWN_EGG = spawnEgg(ModEntities.HIDEOUS_ZIPPLEBACK, 0xFFFFFF, 0xFFFFFF);
    public static final RegistryEntry<Item> SKRILL_SPAWN_EGG = spawnEgg(ModEntities.SKRILL, 0xFFFFFF, 0xFFFFFF);
    public static final RegistryEntry<Item> WHISPERING_DEATH_SPAWN_EGG = spawnEgg(ModEntities.WHISPERING_DEATH, 0xFFFFFF, 0xFFFFFF);
    public static final RegistryEntry<Item> TERRIBLE_TERROR_SPAWN_EGG = spawnEgg(ModEntities.TERRIBLE_TERROR, 0xFFFFFF, 0xFFFFFF);
    public static final RegistryEntry<Item> HOBGOBBLER_SPAWN_EGG = spawnEgg(ModEntities.HOBGOBBLER, 0xFFFFFF, 0xFFFFFF);
    public static final RegistryEntry<Item> SPEED_STINGER_SPAWN_EGG = spawnEgg(ModEntities.SPEED_STINGER, 0xFFFFFF, 0xFFFFFF);
    public static final List<RegistryEntry<Item>> SPAWN_EGGS = List.of(NIGHTFURY_SPAWN_EGG, DEADLYNADDER_SPAWN_EGG, MONSTROUSNIGHTMARE_SPAWN_EGG, GRONCKLE_SPAWN_EGG, HIDEOUS_ZIPPLEBACK_SPAWN_EGG, SKRILL_SPAWN_EGG, WHISPERING_DEATH_SPAWN_EGG, TERRIBLE_TERROR_SPAWN_EGG, HOBGOBBLER_SPAWN_EGG, SPEED_STINGER_SPAWN_EGG);

    private static RegistryEntry<Item> plush(String id, RegistryEntry<EntityType<PlushEntity>> toy, PlushKind kind) {
        return ITEMS.register(id, () -> new PlushItem(toy, kind, new Item.Properties().stacksTo(16)));
    }

    public static RegistryEntry<Item> scales(String id, RegistryEntry<Block> block, DragonType species, int colour) {
        return ITEMS.register(id, () -> new PlaceableFireproofScalesItem(block.get(), new Item.Properties().stacksTo(64).fireResistant(), species, colour));
    }

    private static RegistryEntry<Item> roostMap(String id, String structurePath, String name, int color) {
        TagKey<Structure> tag = TagKey.create(ResourceKey.createRegistryKey(Registries.STRUCTURE), ResourceLocation.fromNamespaceAndPath("bookofdragons", structurePath));
        return ITEMS.register(id, () -> new DragonRoostMapItem(tag, name, color, new Item.Properties().stacksTo(1)));
    }

    private static RegistryEntry<Item> spawnEgg(RegistryEntry<EntityType<?>> entityType, int primaryColor, int secondaryColor) {
        return ITEMS.register(entityType.id().getPath() + "_spawn_egg", () -> Services.getInstance().items().spawnEgg(entityType, primaryColor, secondaryColor, new Item.Properties()));
    }

    public static void register() {
    }
}