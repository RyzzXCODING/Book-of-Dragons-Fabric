package net.magister.bookofdragons.discovery;

import net.magister.bookofdragons.datagen.data.DragonDiscoveryData;
import net.magister.bookofdragons.entity.data.DragonType;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public final class Lore {
    public static final String ASK = "ask:";
    public static final String FOOD = "food:";
    public static final String DISLIKE = "dislike:";
    public static final String GIFT = "gift:";
    public static final String PHASE = "phase:";
    public static final String SEEN = "seen:";
    public static final String PREY = "prey";
    public static final String FEAR = "fear";
    public static final String FOE = "foe";
    public static final float FULL = 0.75f;
    private static final Set<String> PLAIN_STEPS = Set.of("approach", "meal");
    private static final List<String> PHASES = List.of("tolerates", "accepted", "familiar");

    private Lore() {
    }

    public static String step(net.magister.bookofdragons.entity.base.dragon.Check check) {
        String id = check.id();
        return id.substring(id.indexOf(':') + 1);
    }

    public static List<net.minecraft.resources.ResourceLocation> sorted(Set<net.minecraft.resources.ResourceLocation> ids) {
        ArrayList<net.minecraft.resources.ResourceLocation> out = new ArrayList<>(ids);
        out.sort(null);
        return out;
    }

    public static Set<String> all(String species) {
        // Simplified - in a full implementation, this would use SpeciesProfile
        return new LinkedHashSet<>();
    }

    public static Set<String> all(List<String> steps, List<net.minecraft.resources.ResourceLocation> foods, List<net.minecraft.resources.ResourceLocation> dislikes, List<net.minecraft.resources.ResourceLocation> hoard, List<String> seen) {
        LinkedHashSet<String> out = new LinkedHashSet<>();
        for (String step : steps) {
            out.add(ASK + step);
        }
        for (net.minecraft.resources.ResourceLocation food : foods) {
            out.add(FOOD + food);
        }
        for (net.minecraft.resources.ResourceLocation food : dislikes) {
            out.add(DISLIKE + food);
        }
        for (net.minecraft.resources.ResourceLocation item : hoard) {
            out.add(GIFT + item);
        }
        if (!steps.isEmpty()) {
            for (String phase : PHASES) {
                out.add(PHASE + phase);
            }
        }
        for (String kind : seen) {
            out.add(SEEN + kind);
        }
        return out;
    }

    public static Set<String> plain() {
        LinkedHashSet<String> out = new LinkedHashSet<>();
        for (String step : PLAIN_STEPS) {
            out.add(ASK + step);
        }
        return out;
    }

    private static boolean met(DragonDiscoveryData data, DragonType type) {
        return data.hasEncountered(type) || data.hasKilled(type) || data.hasTamed(type) || data.isBonded(type);
    }

    public static Set<String> known(DragonDiscoveryData data, DragonType type) {
        if (!met(data, type)) {
            return Set.of();
        }
        String species = type.getSerializedName();
        return known(all(species), plain(), data.facts(type));
    }

    static Set<String> known(Set<String> all, Set<String> plain, Set<String> learned) {
        LinkedHashSet<String> out = new LinkedHashSet<>(plain);
        out.addAll(learned);
        out.retainAll(all);
        return out;
    }

    public static float progress(DragonDiscoveryData data, DragonType type) {
        return share(all(type.getSerializedName()).size(), known(data, type).size());
    }

    static float share(int all, int known) {
        return all == 0 ? 0.0f : (float) known / (float) all;
    }

    static boolean full(float share) {
        return share >= FULL;
    }

    public static int tier(DragonDiscoveryData data, DragonType type) {
        if (!met(data, type)) {
            return 0;
        }
        return full(progress(data, type)) ? 2 : 1;
    }
}