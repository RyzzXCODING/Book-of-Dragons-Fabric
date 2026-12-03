package net.magister.bookofdragons.entity.data;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.fabricmc.fabric.api.resource.IdentifiableResourceReloadListener;
import net.fabricmc.fabric.api.resource.ResourceManagerHelper;
import net.fabricmc.fabric.api.resource.SimpleSynchronousResourceReloadListener;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.tags.TagKey;
import net.minecraft.util.GsonHelper;
import net.minecraft.util.profiling.ProfilerFiller;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.function.Supplier;

public final class PaintKinds extends SimpleSynchronousResourceReloadListener {
    private static final net.minecraft.core.HolderLookup.Provider PROVIDER = null;
    private static volatile List<Kind> kinds = List.of();

    public PaintKinds() {
        super(new Gson(), "paint");
    }

    public static void init() {
        ResourceManagerHelper.get(ResourceKey.createRegistryKey(Registries.ITEM)).registerReloadListener(new PaintKinds());
    }

    public static Kind of(ItemStack stack) {
        for (Kind kind : kinds) {
            if (!kind.carries(stack)) continue;
            return kind;
        }
        return null;
    }

    public static Kind get(ResourceLocation id) {
        for (Kind kind : kinds) {
            if (!kind.id().equals(id)) continue;
            return kind;
        }
        return null;
    }

    @Override
    protected void apply(Map<ResourceLocation, JsonElement> files, ResourceManager manager, ProfilerFiller profiler) {
        ArrayList<Kind> loaded = new ArrayList<>();
        for (Map.Entry<ResourceLocation, JsonElement> file : files.entrySet()) {
            try {
                loaded.add(read(file.getKey(), GsonHelper.convertToJsonObject(file.getValue(), "paint")));
            } catch (RuntimeException malformed) {
                net.magister.bookofdragons.BookOfDragons.LOGGER.error("paint/{}.json is not read: {}", file.getKey().getPath(), malformed.getMessage());
            }
        }
        loaded.sort(Comparator.comparing(kind -> kind.id().toString()));
        kinds = List.copyOf(loaded);
    }

    private static Kind read(ResourceLocation id, JsonObject json) {
        String items = GsonHelper.getAsString(json, "items");
        TagKey<Item> tag = null;
        Item item = null;
        if (items.startsWith("#")) {
            ResourceLocation tagId = ResourceLocation.tryParse(items.substring(1));
            if (tagId == null) {
                throw new IllegalArgumentException("items is not a tag: " + items);
            }
            tag = TagKey.create(ResourceKey.createRegistryKey(Registries.ITEM), tagId);
        } else {
            ResourceLocation itemId = ResourceLocation.tryParse(items);
            if (itemId == null || !BuiltInRegistries.ITEM.containsKey(itemId)) {
                throw new IllegalArgumentException("items names no item: " + items);
            }
            item = BuiltInRegistries.ITEM.get(itemId);
        }
        JsonObject washes = GsonHelper.getAsJsonObject(json, "washes", new JsonObject());
        Kind kind = new Kind(id, tag, item, GsonHelper.getAsInt(json, "lasts_ticks"), GsonHelper.getAsBoolean(json, "keeps_from_despawn", true), GsonHelper.getAsBoolean(json, "tracked", true), GsonHelper.getAsInt(json, "glow_ticks", 0), GsonHelper.getAsBoolean(washes, "water", false), GsonHelper.getAsBoolean(washes, "rain", false), GsonHelper.getAsInt(washes, "ticks", 1), GsonHelper.getAsInt(json, "faded_ticks", 0));
        if (kind.lastsTicks() <= 0) {
            throw new IllegalArgumentException("lasts_ticks must be over zero");
        }
        if (kind.glowTicks() < 0 || kind.washTicks() < 1 || kind.fadedTicks() < 0) {
            throw new IllegalArgumentException("glow_ticks and faded_ticks must not be under zero, washes.ticks not under one");
        }
        return kind;
    }

    public record Kind(ResourceLocation id, TagKey<Item> tag, Item item, int lastsTicks, boolean keepsFromDespawn, boolean tracked, int glowTicks, boolean washesInWater, boolean washesInRain, int washTicks, int fadedTicks) {
        boolean carries(ItemStack stack) {
            return this.tag != null ? stack.is(this.tag) : this.item != null && stack.is(this.item);
        }
    }
}