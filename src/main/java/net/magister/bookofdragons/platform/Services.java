package net.magister.bookofdragons.platform;

import net.magister.bookofdragons.platform.registry.Registrar;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public interface Services {
    void setInstance(Services instance);
    
    boolean isClient();
    
    boolean isProduction();
    
    RegistryAccess registries();
    
    ItemRegistry items();
    
    BlockRegistry blocks();
    
    Platform platform();
    
    String modId();
    
    interface RegistryAccess {
        <T> Registrar<T> create(ResourceKey<? extends net.minecraft.core.registries.Registry<T>> registryKey, String modId);
    }
    
    interface ItemRegistry {
        RegistryEntry<Item> spawnEgg(RegistryEntry<EntityType<?>> entityType, int primaryColor, int secondaryColor, net.minecraft.world.item.Item.Properties properties);
    }
    
    interface BlockRegistry {
        void registerStrippable(Block from, Block to);
        void registerFuel(Block block, int burnTime);
    }
    
    interface MenuRegistry {
        <T extends net.minecraft.world.inventory.AbstractContainerMenu> RegistryEntry<MenuType<T>> type(net.minecraft.world.inventory.MenuType.MenuSupplier<T> supplier);
    }
    
    MenuRegistry menus();
    
    interface Platform {
        boolean isClient();
        boolean isProduction();
    }
}