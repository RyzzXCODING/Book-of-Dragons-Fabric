package net.magister.bookofdragons.entity.base.dragon;

import net.magister.bookofdragons.entity.data.DragonType;

import java.util.EnumMap;
import java.util.Map;

public final class DragonNatures {
    private static final Map<DragonType, String> NATURES = new EnumMap<>(DragonType.class);

    private DragonNatures() {
    }

    public static void compose(DragonType type, String nature) {
        NATURES.put(type, nature);
    }

    public static String of(DragonType type) {
        String nature = NATURES.get(type);
        if (nature == null) {
            throw new IllegalStateException("no nature composed for " + type + " - add its line to DragonNatures");
        }
        return nature;
    }

    static {
        NATURES.put(DragonType.NIGHTFURY, "standard");
        NATURES.put(DragonType.DEADLY_NADDER, "standard");
        NATURES.put(DragonType.MONSTROUS_NIGHTMARE, "standard");
        NATURES.put(DragonType.GRONCKLE, "standard");
        NATURES.put(DragonType.HIDEOUS_ZIPPLEBACK, "standard");
        NATURES.put(DragonType.SKRILL, "standard");
        NATURES.put(DragonType.WHISPERING_DEATH, "standard");
        NATURES.put(DragonType.TERRIBLE_TERROR, "terror");
        NATURES.put(DragonType.HOBGOBBLER, "hobgobbler");
        NATURES.put(DragonType.SPEED_STINGER, "unrideable");
    }
}