package net.magister.bookofdragons.item;

import net.magister.bookofdragons.block.ModBlocks;
import net.magister.bookofdragons.platform.Registrar;
import net.magister.bookofdragons.platform.RegistryEntry;
import net.magister.bookofdragons.platform.Services;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Supplier;

public class ModCreativeModeTabs {
    public static final Registrar<CreativeModeTab> CREATIVE_MODE_TABS = Services.getInstance().registries().create(Registries.CREATIVE_MODE_TAB, "bookofdragons");
    public static final List<Supplier<? extends ItemLike>> EXTRA = new CopyOnWriteArrayList<>();
    public static final RegistryEntry<CreativeModeTab> BOOK_OF_DRAGONS_TAB = CREATIVE_MODE_TABS.register("bookofdragons_tab", () -> CreativeModeTab.builder()
        .icon(() -> new ItemStack(ModItems.RATTLE_STAFF.get()))
        .title(Component.translatable("creativetab.bookofdragons_tab"))
        .displayItems((parameters, output) -> {
            output.accept(ModItems.RATTLE_STAFF.get());
            output.accept(ModItems.DRAGON_WHISTLE.get());
            output.accept(ModItems.BOOK_OF_DRAGONS.get());
            output.accept(ModBlocks.VIKING_ANVIL.get());
            output.accept(ModBlocks.ROOST_CONTROLLER.get());
            if (parameters.hasPermissions()) {
                output.accept(ModItems.DEBUG_TAME_STICK.get());
            }
            output.accept(ModItems.SHEEP_PLUSH.get());
            output.accept(ModItems.FURY_PLUSH.get());
            output.accept(ModItems.FISH_PLUSH.get());
            output.accept(ModItems.STEAK_PLUSH.get());
            output.accept(ModItems.BALL_PLUSH.get());
            output.accept(ModItems.TERROR_PLUSH.get());
            output.accept(ModItems.NIGHTMARE_PLUSH.get());
            output.accept(ModItems.SPEEDSTINGER_PLUSH.get());
            output.accept(ModItems.SKRILL_PLUSH.get());
            if (ModItems.GHAST_PLUSH != null) {
                output.accept(ModItems.GHAST_PLUSH.get());
            }
            output.accept(ModItems.PAINTBALL.get());
            output.accept(ModItems.GLOW_PAINTBALL.get());
            output.accept(ModItems.CLIFF_ROOST_MAP.get());
            output.accept(ModItems.CAVE_ROOST_MAP.get());
            output.accept(ModItems.GLADE_ROOST_MAP.get());
            output.accept(ModItems.WETLAND_ROOST_MAP.get());
            output.accept(ModItems.BARRENS_ROOST_MAP.get());
            output.accept(ModItems.NIGHTFURY_SCALES.get());
            output.accept(ModItems.DEADLYNADDER_SCALES.get());
            output.accept(ModItems.MONSTROUSNIGHTMARE_SCALES.get());
            output.accept(ModItems.GRONCKLE_SCALES.get());
            output.accept(ModItems.ZIPPLEBACK_SCALES.get());
            output.accept(ModItems.SKRILL_SCALES.get());
            output.accept(ModItems.WHISPERINGDEATH_SCALES.get());
            output.accept(ModItems.TERRIBLE_TERROR_SCALES.get());
            output.accept(ModItems.HOBGOBBLER_SCALES.get());
            output.accept(ModItems.SPEED_STINGER_SCALES.get());
            output.accept(ModItems.FIREPROOF_SCALEMAIL.get());
            output.accept(ModItems.GRONCKLE_IRON.get());
            for (RegistryEntry<Item> regEntry : ModItems.SPAWN_EGGS) {
                output.accept(regEntry.get());
            }
            for (Supplier supplier : EXTRA) {
                output.accept(supplier.get());
            }
        })
        .build());

    public static void register() {
    }
}