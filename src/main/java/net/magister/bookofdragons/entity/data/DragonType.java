package net.magister.bookofdragons.entity.data;

import net.magister.bookofdragons.entity.ModEntities;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public enum DragonType {
    NIGHTFURY(() -> ModEntities.NIGHTFURY.get()),
    DEADLY_NADDER(() -> ModEntities.DEADLYNADDER.get()),
    MONSTROUS_NIGHTMARE(() -> ModEntities.MONSTROUSNIGHTMARE.get()),
    GRONCKLE(() -> ModEntities.GRONCKLE.get()),
    HIDEOUS_ZIPPLEBACK(() -> ModEntities.HIDEOUS_ZIPPLEBACK.get()),
    SKRILL(() -> ModEntities.SKRILL.get()),
    WHISPERING_DEATH(() -> ModEntities.WHISPERING_DEATH.get()),
    TERRIBLE_TERROR(() -> ModEntities.TERRIBLE_TERROR.get()),
    HOBGOBBLER(() -> ModEntities.HOBGOBBLER.get(), true),
    SPEED_STINGER(() -> ModEntities.SPEED_STINGER.get()),
    DEATHGRIPPER(() -> registered("deathgripper"));

    private final EntityTypeSupplier entityTypeSupplier;
    private final boolean secret;
    private final String serializedName = this.name().toLowerCase(Locale.ROOT);

    private DragonType(EntityTypeSupplier entityTypeSupplier) {
        this(entityTypeSupplier, false);
    }

    private DragonType(EntityTypeSupplier entityTypeSupplier, boolean secret) {
        this.entityTypeSupplier = entityTypeSupplier;
        this.secret = secret;
    }

    public boolean secret() {
        return this.secret;
    }

    public EntityType<? extends Mob> getEntityType() {
        return this.entityTypeSupplier.get();
    }

    public boolean inGame() {
        return this.entityTypeSupplier.get() != null;
    }

    public static List<DragonType> present() {
        ArrayList<DragonType> out = new ArrayList<>();
        for (DragonType type : DragonType.values()) {
            if (!type.inGame()) continue;
            out.add(type);
        }
        return out;
    }

    private static EntityType<? extends Mob> registered(String path) {
        return BuiltInRegistries.ENTITY_TYPE.getOptional(ResourceLocation.fromNamespaceAndPath("bookofdragons", path)).orElse(null);
    }

    public String getSerializedName() {
        return this.serializedName;
    }

    public static DragonType fromString(String name) {
        for (DragonType type : DragonType.values()) {
            if (!type.getSerializedName().equalsIgnoreCase(name)) continue;
            return type;
        }
        return NIGHTFURY;
    }

    @FunctionalInterface
    public static interface EntityTypeSupplier {
        EntityType<? extends Mob> get();
    }
}