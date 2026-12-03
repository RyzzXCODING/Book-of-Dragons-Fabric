package net.magister.bookofdragons.entity.base.dragon;

import java.util.Locale;

public enum DragonClass {
    BOULDER,
    MYSTERY,
    SHARP,
    STOKER,
    STRIKE,
    TIDAL,
    TRACKER;

    public String getDisplayName() {
        return this.name().charAt(0) + this.name().substring(1).toLowerCase(Locale.ROOT);
    }

    public static DragonClass of(String word) {
        if (word == null) {
            return STRIKE;
        }
        for (DragonClass c : DragonClass.values()) {
            if (!c.name().equalsIgnoreCase(word)) continue;
            return c;
        }
        return STRIKE;
    }

    public static DragonClass ofSpecies(String speciesId) {
        // Simplified - would need a proper lookup in a real implementation
        return switch (speciesId) {
            case "gronckle" -> BOULDER;
            case "deadlynadder" -> SHARP;
            case "monstrousnightmare" -> STOKER;
            case "nightfury" -> STRIKE;
            case "hideous_zippleback" -> MYSTERY;
            case "skrill" -> STRIKE;
            case "whispering_death" -> TIDAL;
            case "terrible_terror" -> TRACKER;
            case "hobgobbler" -> MYSTERY;
            case "speed_stinger" -> SHARP;
            default -> STRIKE;
        };
    }
}