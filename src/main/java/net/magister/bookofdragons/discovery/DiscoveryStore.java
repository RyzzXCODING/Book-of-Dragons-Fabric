package net.magister.bookofdragons.discovery;

import net.magister.bookofdragons.datagen.data.DragonDiscoveryData;
import net.minecraft.world.entity.player.Player;

import java.util.Objects;
import java.util.Optional;
import java.util.function.Function;

public final class DiscoveryStore {
    private static volatile Function<Player, Optional<DragonDiscoveryData>> lookup;

    private DiscoveryStore() {
    }

    public static Optional<DragonDiscoveryData> get(Player player) {
        Function<Player, Optional<DragonDiscoveryData>> installed = lookup;
        if (installed == null) {
            throw new IllegalStateException("no discovery store installed: the mod's entry installs one while the mod is built");
        }
        return installed.apply(player);
    }

    public static void install(Function<Player, Optional<DragonDiscoveryData>> lookup) {
        DiscoveryStore.lookup = Objects.requireNonNull(lookup, "lookup");
    }
    
    public static class FabricFinder {
        public static Optional<DragonDiscoveryData> find(Player player) {
            // Fabric implementation would use player.getData(DRAGON_DISCOVERY_ATTACHMENT)
            return Optional.empty();
        }
    }
}