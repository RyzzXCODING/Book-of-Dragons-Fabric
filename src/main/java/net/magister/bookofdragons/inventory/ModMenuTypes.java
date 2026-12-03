package net.magister.bookofdragons.inventory;

import net.magister.bookofdragons.platform.Registrar;
import net.magister.bookofdragons.platform.RegistryEntry;
import net.magister.bookofdragons.platform.Services;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.inventory.MenuType;

public class ModMenuTypes {
    public static final Registrar<MenuType<?>> MENU_TYPES = Services.getInstance().registries().create(Registries.MENU, "bookofdragons");
    public static final RegistryEntry<MenuType<DragonInventoryMenu>> DRAGON_INVENTORY_MENU = MENU_TYPES.register("dragon_inventory", () -> Services.getInstance().menus().type(DragonInventoryMenu::new));

    public static void register() {
    }
}