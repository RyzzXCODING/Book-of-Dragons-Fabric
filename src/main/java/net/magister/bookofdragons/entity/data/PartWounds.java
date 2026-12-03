package net.magister.bookofdragons.entity.data;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.fabricmc.fabric.api.resource.SimpleSynchronousResourceReloadListener;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.util.GsonHelper;
import net.minecraft.util.profiling.ProfilerFiller;

import java.util.HashMap;
import java.util.Map;

public final class PartWounds extends SimpleSynchronousResourceReloadListener {
    private static volatile Map<String, Wound> wounds = Map.of();

    public PartWounds() {
        super(new Gson(), "fauna/wounds");
    }

    public static void init() {
        net.fabricmc.fabric.api.resource.ResourceManagerHelper.get(net.minecraft.core.registries.Registries.ITEM).registerReloadListener(new PartWounds());
    }

    public static Wound of(String species) {
        return wounds.get(species);
    }

    @Override
    protected void apply(Map<ResourceLocation, JsonElement> files, ResourceManager manager, ProfilerFiller profiler) {
        HashMap<String, Wound> loaded = new HashMap<>();
        for (Map.Entry<ResourceLocation, JsonElement> file : files.entrySet()) {
            try {
                JsonObject json = GsonHelper.convertToJsonObject(file.getValue(), "wound");
                Wound wound = new Wound(GsonHelper.getAsString(json, "part"), GsonHelper.getAsFloat(json, "limit"), GsonHelper.getAsFloat(json, "mend_per_tick"), GsonHelper.getAsInt(json, "grounded_ticks"), GsonHelper.getAsString(json, "line"));
                if (wound.limit() <= 0.0f || wound.groundedTicks() <= 0 || wound.mendPerTick() < 0.0f) {
                    throw new IllegalArgumentException("limit and grounded_ticks must be over zero, mend_per_tick not under it");
                }
                loaded.put(file.getKey().getPath(), wound);
            } catch (RuntimeException malformed) {
                net.magister.bookofdragons.BookOfDragons.LOGGER.error("fauna/wounds/{}.json is not read: {}", file.getKey().getPath(), malformed.getMessage());
            }
        }
        wounds = Map.copyOf(loaded);
    }

    public record Wound(String part, float limit, float mendPerTick, int groundedTicks, String line) {
    }
}