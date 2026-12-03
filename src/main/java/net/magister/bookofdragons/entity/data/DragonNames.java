package net.magister.bookofdragons.entity.data;

import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;

public final class DragonNames {
    private static final String KEY = "#";

    private DragonNames() {
    }

    public static String of(Entity entity) {
        return entity.hasCustomName() ? entity.getCustomName().getString() : DragonNames.of(entity.getType());
    }

    public static String of(EntityType<?> type) {
        return KEY + type.getDescriptionId();
    }

    public static boolean own(String stored) {
        return stored != null && !stored.isEmpty() && !stored.startsWith(KEY);
    }

    public static Component shown(String stored) {
        if (stored == null || stored.isEmpty()) {
            return Component.literal("?");
        }
        if (stored.startsWith(KEY)) {
            return Component.translatable(stored.substring(KEY.length()));
        }
        return Component.literal(stored);
    }
}