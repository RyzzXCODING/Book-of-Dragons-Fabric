package net.magister.bookofdragons.entity.custom.toy;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;

public enum PlushKind {
    SHEEP("sheep_plush", "sheep_plush", "sheep_plush", 0.9f, 0.9f, 1.0f, Rest.ANY, "plush_low_squeak", 1.0f, true),
    FURY("fury_plush", "fury_plush", "nightfury_plush", 0.6f, 0.85f, 0.6f, Rest.ANY, "plush_squeak", 1.0f, true),
    FISH("fish_plush", "fish_plush", "fish_plush", 0.8f, 0.1875f, 0.5f, Rest.FLAT, "animal_squeak", 1.0f, false),
    STEAK("steak_plush", "steak_plush", "steak_plush", 0.55f, 0.5f, 0.7f, Rest.LYING, "animal_squeak", 1.0f, false),
    BALL("ball_plush", "ball_plush", "ball_plush", 0.875f, 0.875f, 0.6f, Rest.ANY, "ball_squeak", 1.0f, false, 0.85f, 0.93f),
    TERROR("terror_plush", "terror_plush", "terror_plush", 0.6f, 0.3f, 0.4f, Rest.ANY, "plush_squeak", 1.0f, true, 0.25f, 0.55f),
    NIGHTMARE("nightmare_plush", "nightmare_plush", "nightmare_plush", 0.9f, 0.55f, 0.9f, Rest.ANY, "plush_low_squeak", 1.0f, true, 0.25f, 0.55f),
    STINGER("speedstinger_plush", "speedstinger_plush", "speedstinger_plush", 0.8f, 1.2f, 0.7f, Rest.ANY, "plush_squeak", 1.0f, true, 0.25f, 0.55f),
    SKRILL("skrill_plush", "skrill_plush", "skrill_plush_purple", 0.9f, 0.55f, 0.9f, Rest.ANY, "plush_low_squeak", 1.0f, true, 0.25f, 0.55f),
    GHAST("ghast_plush", "ghast_plush", "ghast_plush", 4.5f, 4.5f, 4.0f, Rest.ANY, "plush_low_squeak", 0.6f, false);

    private final String id;
    private final String model;
    private final float width;
    private final float height;
    private final float mass;
    private final Rest rest;
    private final ResourceLocation squeak;
    private final float squeakPitch;
    private final boolean dyeable;
    private final float restitution;
    private final float grip;
    private final String modelKey;
    private final ResourceLocation textureFile;
    private final ResourceLocation woolFile;
    private final ResourceLocation rigFile;

    private PlushKind(String id, String model, String texture, float width, float height, float mass, Rest rest, String squeak, float squeakPitch, boolean dyeable) {
        this(id, model, texture, width, height, mass, rest, squeak, squeakPitch, dyeable, 0.55f, 0.7f);
    }

    private PlushKind(String id, String model, String texture, float width, float height, float mass, Rest rest, String squeak, float squeakPitch, boolean dyeable, float restitution, float grip) {
        this.restitution = restitution;
        this.grip = grip;
        this.id = id;
        this.model = model;
        this.width = width;
        this.height = height;
        this.mass = mass;
        this.rest = rest;
        this.squeak = squeak == null ? null : asset(squeak);
        this.squeakPitch = squeakPitch;
        this.dyeable = dyeable;
        this.modelKey = model;
        this.textureFile = asset("textures/entity/misc/" + texture + ".png");
        this.woolFile = asset("textures/entity/misc/" + texture + "_wool.png");
        this.rigFile = asset("rigs/" + model + ".json");
    }

    private static ResourceLocation asset(String path) {
        return ResourceLocation.fromNamespaceAndPath("bookofdragons", path);
    }

    public String id() {
        return this.id;
    }

    public boolean dragon() {
        return this == FURY || this == TERROR || this == NIGHTMARE || this == STINGER || this == SKRILL;
    }

    public String model() {
        return this.model;
    }

    public float width() {
        return this.width;
    }

    public float height() {
        return this.height;
    }

    public float mass() {
        return this.mass;
    }

    public Rest rest() {
        return this.rest;
    }

    public SoundEvent squeak() {
        return this.squeak == null ? null : BuiltInRegistries.SOUND_EVENT.get(this.squeak);
    }

    public ResourceLocation squeakId() {
        return this.squeak;
    }

    public float squeakPitch() {
        return this.squeakPitch;
    }

    public float restitution() {
        return this.restitution;
    }

    public float grip() {
        return this.grip;
    }

    public boolean dyeable() {
        return this.dyeable;
    }

    public String modelKey() {
        return this.modelKey;
    }

    public ResourceLocation textureFile() {
        return this.textureFile;
    }

    public ResourceLocation woolFile() {
        return this.woolFile;
    }

    public ResourceLocation rigFile() {
        return this.rigFile;
    }

    public Item item() {
        return BuiltInRegistries.ITEM.get(asset(this.id));
    }

    public boolean devOnly() {
        return this == GHAST;
    }

    public static PlushKind of(EntityType<?> type) {
        String path = EntityType.getKey(type).getPath();
        for (PlushKind kind : PlushKind.values()) {
            if (!kind.id.equals(path)) continue;
            return kind;
        }
        return SHEEP;
    }

    public enum Rest {
        ANY,
        LYING,
        FLAT;
    }
}