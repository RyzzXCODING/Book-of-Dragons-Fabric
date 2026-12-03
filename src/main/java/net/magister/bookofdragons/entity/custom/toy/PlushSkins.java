package net.magister.bookofdragons.entity.custom.toy;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import net.fabricmc.fabric.api.resource.SimpleSynchronousResourceReloadListener;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.util.profiling.ProfilerFiller;
import net.minecraft.world.item.DyeColor;

import java.util.EnumMap;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.annotation.Nullable;

public final class PlushSkins extends SimpleSynchronousResourceReloadListener {
    private static volatile Map<String, Skins> tables = Map.of();
    private static volatile Map<String, String> raw = Map.of();

    public PlushSkins() {
        super(new Gson(), "plush");
    }

    public static void init() {
        net.fabricmc.fabric.api.resource.ResourceManagerHelper.get(net.minecraft.core.registries.Registries.ITEM).registerReloadListener(new PlushSkins());
    }

    @Override
    protected void apply(Map<ResourceLocation, JsonElement> files, ResourceManager manager, ProfilerFiller profiler) {
        LinkedHashMap<String, String> read = new LinkedHashMap<>();
        for (Map.Entry<ResourceLocation, JsonElement> file : files.entrySet()) {
            read.put(file.getKey().getPath(), file.getValue().toString());
        }
        install(read);
    }

    public static Map<String, String> raw() {
        return raw;
    }

    public static void install(Map<String, String> files) {
        HashMap<String, Skins> read = new HashMap<>();
        for (Map.Entry<String, String> file : files.entrySet()) {
            try {
                read.put(file.getKey(), parse(file.getKey(), JsonParser.parseString(file.getValue()).getAsJsonObject()));
            } catch (RuntimeException malformed) {
                net.magister.bookofdragons.BookOfDragons.LOGGER.warn("plush/{}.json is not a skins table: {}", file.getKey(), malformed.toString());
            }
        }
        tables = Map.copyOf(read);
        raw = Map.copyOf(files);
    }

    private static Skins parse(String toy, JsonObject json) {
        ResourceLocation fallback = json.has("default") ? ResourceLocation.tryParse(json.get("default").getAsString()) : null;
        EnumMap<DyeColor, ResourceLocation> byDye = new EnumMap<>(DyeColor.class);
        if (json.has("skins")) {
            for (Map.Entry<String, JsonElement> skin : json.getAsJsonObject("skins").entrySet()) {
                DyeColor dye = DyeColor.byName(skin.getKey(), null);
                ResourceLocation texture = ResourceLocation.tryParse(skin.getValue().getAsString());
                if (dye == null || texture == null) {
                    net.magister.bookofdragons.BookOfDragons.LOGGER.warn("plush/{}.json: '{}' is not a dye with a texture", toy, skin.getKey());
                    continue;
                }
                byDye.put(dye, texture);
            }
        }
        return new Skins(fallback, byDye);
    }

    @Nullable
    public static Skins of(PlushKind kind) {
        return tables.get(kind.id());
    }

    public static boolean takes(PlushKind kind, DyeColor dye) {
        Skins skins = of(kind);
        return skins == null || skins.byDye().containsKey(dye);
    }

    public record Skins(@Nullable ResourceLocation fallback, Map<DyeColor, ResourceLocation> byDye) {
    }
}