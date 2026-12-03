package net.magister.bookofdragons.entity;

import net.magister.bookofdragons.entity.custom.HooliganDrifterEntity;
import net.magister.bookofdragons.entity.custom.dragon.DeadlynadderEntity;
import net.magister.bookofdragons.entity.custom.dragon.GronckleEntity;
import net.magister.bookofdragons.entity.custom.dragon.HideousZipplebackEntity;
import net.magister.bookofdragons.entity.custom.dragon.HobgobblerEntity;
import net.magister.bookofdragons.entity.custom.dragon.MonstrousnightmareEntity;
import net.magister.bookofdragons.entity.custom.dragon.NightfuryEntity;
import net.magister.bookofdragons.entity.custom.dragon.SkrillEntity;
import net.magister.bookofdragons.entity.custom.dragon.SpeedStingerEntity;
import net.magister.bookofdragons.entity.custom.dragon.TerribleTerrorEntity;
import net.magister.bookofdragons.entity.custom.dragon.WhisperingDeathEntity;
import net.magister.bookofdragons.entity.custom.toy.PlushEntity;
import net.magister.bookofdragons.entity.custom.toy.PlushKind;
import net.magister.bookofdragons.entity.projectile.PaintballEntity;
import net.magister.bookofdragons.entity.projectile.SpikeProjectile;
import net.magister.bookofdragons.platform.registry.Registrar;
import net.magister.bookofdragons.platform.registry.RegistryEntry;
import net.magister.bookofdragons.platform.Services;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

public class ModEntities {
    private static final int DRAGON_TRACKING = 16;
    public static final Registrar<EntityType<?>> ENTITY_TYPES = Services.getInstance().registries().create(Registries.ENTITY_TYPE, "bookofdragons");
    public static final RegistryEntry<EntityType<NightfuryEntity>> NIGHTFURY = ENTITY_TYPES.register("nightfury", () -> EntityType.Builder.of(NightfuryEntity::new, MobCategory.CREATURE).clientTrackingRange(16).sized(0.9f, 1.8f).build(ResourceLocation.fromNamespaceAndPath("bookofdragons", "nightfury").toString()));
    public static final RegistryEntry<EntityType<DeadlynadderEntity>> DEADLYNADDER = ENTITY_TYPES.register("deadlynadder", () -> EntityType.Builder.of(DeadlynadderEntity::new, MobCategory.CREATURE).clientTrackingRange(16).sized(1.8f, 2.8f).build(ResourceLocation.fromNamespaceAndPath("bookofdragons", "deadlynadder").toString()));
    public static final RegistryEntry<EntityType<SkrillEntity>> SKRILL = ENTITY_TYPES.register("skrill", () -> EntityType.Builder.of(SkrillEntity::new, MobCategory.CREATURE).clientTrackingRange(16).sized(1.8f, 2.5f).build(ResourceLocation.fromNamespaceAndPath("bookofdragons", "skrill").toString()));
    public static final RegistryEntry<EntityType<MonstrousnightmareEntity>> MONSTROUSNIGHTMARE = ENTITY_TYPES.register("monstrousnightmare", () -> EntityType.Builder.of(MonstrousnightmareEntity::new, MobCategory.CREATURE).clientTrackingRange(16).sized(1.8f, 2.0f).build(ResourceLocation.fromNamespaceAndPath("bookofdragons", "monstrousnightmare").toString()));
    public static final RegistryEntry<EntityType<GronckleEntity>> GRONCKLE = ENTITY_TYPES.register("gronckle", () -> EntityType.Builder.of(GronckleEntity::new, MobCategory.CREATURE).clientTrackingRange(16).sized(1.8f, 1.8f).build(ResourceLocation.fromNamespaceAndPath("bookofdragons", "gronckle").toString()));
    public static final RegistryEntry<EntityType<HideousZipplebackEntity>> HIDEOUS_ZIPPLEBACK = ENTITY_TYPES.register("hideous_zippleback", () -> EntityType.Builder.of(HideousZipplebackEntity::new, MobCategory.CREATURE).clientTrackingRange(16).sized(1.8f, 1.8f).build(ResourceLocation.fromNamespaceAndPath("bookofdragons", "hideous_zippleback").toString()));
    public static final RegistryEntry<EntityType<WhisperingDeathEntity>> WHISPERING_DEATH = ENTITY_TYPES.register("whispering_death", () -> EntityType.Builder.of(WhisperingDeathEntity::new, MobCategory.CREATURE).clientTrackingRange(16).sized(0.9f, 1.3f).build(ResourceLocation.fromNamespaceAndPath("bookofdragons", "whispering_death").toString()));
    public static final RegistryEntry<EntityType<TerribleTerrorEntity>> TERRIBLE_TERROR = ENTITY_TYPES.register("terrible_terror", () -> EntityType.Builder.of(TerribleTerrorEntity::new, MobCategory.CREATURE).clientTrackingRange(16).sized(0.33f, 0.7f).build(ResourceLocation.fromNamespaceAndPath("bookofdragons", "terrible_terror").toString()));
    public static final RegistryEntry<EntityType<HobgobblerEntity>> HOBGOBBLER = ENTITY_TYPES.register("hobgobbler", () -> EntityType.Builder.of(HobgobblerEntity::new, MobCategory.CREATURE).clientTrackingRange(16).sized(0.8f, 1.1f).build(ResourceLocation.fromNamespaceAndPath("bookofdragons", "hobgobbler").toString()));
    public static final RegistryEntry<EntityType<SpeedStingerEntity>> SPEED_STINGER = ENTITY_TYPES.register("speed_stinger", () -> EntityType.Builder.of(SpeedStingerEntity::new, MobCategory.CREATURE).clientTrackingRange(16).sized(0.6f, 1.5f).build(ResourceLocation.fromNamespaceAndPath("bookofdragons", "speed_stinger").toString()));
    public static final RegistryEntry<EntityType<HooliganDrifterEntity>> HOOLIGAN_DRIFTER = ENTITY_TYPES.register("hooligan_drifter", () -> EntityType.Builder.of(HooliganDrifterEntity::new, MobCategory.CREATURE).sized(0.6f, 1.95f).build(ResourceLocation.fromNamespaceAndPath("bookofdragons", "hooligan_drifter").toString()));
    public static final RegistryEntry<EntityType<SpikeProjectile>> SPIKE_PROJECTILE = ENTITY_TYPES.register("spike_projectile", () -> EntityType.Builder.of(SpikeProjectile::new, MobCategory.MISC).sized(0.5f, 0.5f).clientTrackingRange(4).updateInterval(1).build("spike_projectile"));
    public static final RegistryEntry<EntityType<PaintballEntity>> PAINTBALL = ENTITY_TYPES.register("paintball", () -> EntityType.Builder.of(PaintballEntity::new, MobCategory.MISC).sized(0.25f, 0.25f).clientTrackingRange(4).updateInterval(10).build("paintball"));
    public static final RegistryEntry<EntityType<PlushEntity>> SHEEP_PLUSH = plush(PlushKind.SHEEP);
    public static final RegistryEntry<EntityType<PlushEntity>> FURY_PLUSH = plush(PlushKind.FURY);
    public static final RegistryEntry<EntityType<PlushEntity>> FISH_PLUSH = plush(PlushKind.FISH);
    public static final RegistryEntry<EntityType<PlushEntity>> STEAK_PLUSH = plush(PlushKind.STEAK);
    public static final RegistryEntry<EntityType<PlushEntity>> BALL_PLUSH = plush(PlushKind.BALL);
    public static final RegistryEntry<EntityType<PlushEntity>> TERROR_PLUSH = plush(PlushKind.TERROR);
    public static final RegistryEntry<EntityType<PlushEntity>> NIGHTMARE_PLUSH = plush(PlushKind.NIGHTMARE);
    public static final RegistryEntry<EntityType<PlushEntity>> SPEEDSTINGER_PLUSH = plush(PlushKind.STINGER);
    public static final RegistryEntry<EntityType<PlushEntity>> SKRILL_PLUSH = plush(PlushKind.SKRILL);
    public static final RegistryEntry<EntityType<PlushEntity>> GHAST_PLUSH = Services.getInstance().isProduction() ? null : plush(PlushKind.GHAST);

    private static RegistryEntry<EntityType<PlushEntity>> plush(PlushKind kind) {
        return ENTITY_TYPES.register(kind.id(), () -> EntityType.Builder.of(PlushEntity::new, MobCategory.MISC).sized(kind.width(), kind.height()).fireImmune().clientTrackingRange(8).updateInterval(1).build(ResourceLocation.fromNamespaceAndPath("bookofdragons", kind.id()).toString()));
    }

    public static void register() {
    }
}