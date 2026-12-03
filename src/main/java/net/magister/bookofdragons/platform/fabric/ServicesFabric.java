package net.magister.bookofdragons.platform.fabric;

import net.fabricmc.fabric.api.registry.FuelRegistry;
import net.fabricmc.fabric.api.registry.StrippableBlockRegistry;
import net.magister.bookofdragons.platform.RegistryAccess;
import net.magister.bookofdragons.platform.RegistryEntry;
import net.magister.bookofdragons.platform.Registrar;
import net.magister.bookofdragons.platform.Services;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

import java.util.function.Supplier;

public class ServicesFabric implements Services {
    private static ServicesFabric INSTANCE;
    private static ServicesFabric CLIENT_INSTANCE;
    
    private final RegistrarFabric<Item> itemRegistrar;
    private final RegistrarFabric<Block> blockRegistrar;
    private final RegistrarFabric<EntityType<?>> entityTypeRegistrar;
    
    private boolean isClient = false;

    private ServicesFabric() {
        this.itemRegistrar = new RegistrarFabric<>(Registries.ITEM);
        this.blockRegistrar = new RegistrarFabric<>(Registries.BLOCK);
        this.entityTypeRegistrar = new RegistrarFabric<>(Registries.ENTITY_TYPE);
    }

    public static void init() {
        if (INSTANCE == null) {
            INSTANCE = new ServicesFabric();
            Services.setInstance(INSTANCE);
        }
    }

    public static void initClient() {
        if (CLIENT_INSTANCE == null) {
            CLIENT_INSTANCE = new ServicesFabric();
            CLIENT_INSTANCE.isClient = true;
            Services.setInstance(CLIENT_INSTANCE);
        }
    }

    public static ServicesFabric getInstance() {
        return INSTANCE != null ? INSTANCE : CLIENT_INSTANCE;
    }

    @Override
    public boolean isClient() {
        return isClient;
    }

    @Override
    public boolean isProduction() {
        return !isClient || !net.minecraft.client.Minecraft.getInstance().isLocalServer();
    }

    @Override
    public RegistryAccess registries() {
        return new RegistryAccess() {
            @Override
            public <T> Registrar<T> create(ResourceKey<? extends Registry<T>> registryKey, String modId) {
                if (registryKey == Registries.ITEM) {
                    return (Registrar<T>) itemRegistrar;
                } else if (registryKey == Registries.BLOCK) {
                    return (Registrar<T>) blockRegistrar;
                } else if (registryKey == Registries.ENTITY_TYPE) {
                    return (Registrar<T>) entityTypeRegistrar;
                }
                return new RegistrarFabric<>(registryKey);
            }
        };
    }

    @Override
    public ItemRegistry items() {
        return new ItemRegistry() {
            @Override
            public RegistryEntry<Item> spawnEgg(RegistryEntry<EntityType<?>> entityType, int primaryColor, int secondaryColor, net.minecraft.world.item.Item.Properties properties) {
                // Create a spawn egg item
                return new RegistryEntryFabric<>(new net.minecraft.world.item.SpawnEggItem(
                    entityType.get(), primaryColor, secondaryColor, properties
                ));
            }
        };
    }

    @Override
    public BlockRegistry blocks() {
        return new BlockRegistry() {
            @Override
            public void registerStrippable(Block from, Block to) {
                StrippableBlockRegistry.register(from, to);
            }

            @Override
            public void registerFuel(Block block, int burnTime) {
                FuelRegistry.INSTANCE.add(block.asItem(), burnTime);
            }
        };
    }

    @Override
    public Platform platform() {
        return new Platform() {
            @Override
            public boolean isClient() {
                return isClient;
            }

            @Override
            public boolean isProduction() {
                return ServicesFabric.this.isProduction();
            }
        };
    }

    @Override
    public MenuRegistry menus() {
        return new MenuRegistry() {
            @Override
            public <T extends net.minecraft.world.inventory.AbstractContainerMenu> RegistryEntry<net.minecraft.world.inventory.MenuType<T>> type(net.minecraft.world.inventory.MenuType.MenuSupplier<T> supplier) {
                // Create a menu type using Fabric's registry
                return new RegistryEntryFabric<>(net.minecraft.world.inventory.MenuType.supplier(supplier).type());
            }
        };
    }

    @Override
    public String modId() {
        return "bookofdragons";
    }

    // Registrar implementation
    private static class RegistrarFabric<T> implements Registrar<T> {
        private final ResourceKey<? extends Registry<T>> registryKey;
        private final java.util.Map<String, RegistryEntryFabric<T>> entries = new java.util.HashMap<>();

        public RegistrarFabric(ResourceKey<? extends Registry<T>> registryKey) {
            this.registryKey = registryKey;
        }

        @Override
        public <V extends T> RegistryEntry<V> register(String name, Supplier<V> supplier) {
            ResourceLocation id = ResourceLocation.fromNamespaceAndPath("bookofdragons", name);
            RegistryEntryFabric<V> entry = new RegistryEntryFabric<>(id, supplier);
            entries.put(name, entry);
            return entry;
        }

        @Override
        public <V extends T> RegistryEntry<V> register(String name, V value) {
            return register(name, () -> value);
        }
    }

    // RegistryEntry implementation
    private static class RegistryEntryFabric<T> implements RegistryEntry<T> {
        private final ResourceLocation id;
        private final Supplier<T> supplier;
        private T value;

        public RegistryEntryFabric(ResourceLocation id, Supplier<T> supplier) {
            this.id = id;
            this.supplier = supplier;
        }

        public RegistryEntryFabric(T value) {
            this.id = null;
            this.value = value;
            this.supplier = () -> value;
        }

        @Override
        public T get() {
            if (value == null && supplier != null) {
                value = supplier.get();
            }
            return value;
        }

        @Override
        public ResourceLocation id() {
            if (id != null) {
                return id;
            }
            // If we have a value, try to get its registry name
            if (value instanceof net.minecraft.core.Registry.Entry<?> entry) {
                return entry.registryKey().location();
            }
            return ResourceLocation.fromNamespaceAndPath("bookofdragons", "unknown");
        }

        @Override
        public String toString() {
            return "RegistryEntry[" + id() + "]";
        }
    }
}