package net.magister.bookofdragons.entity.data;

import java.util.Set;

public final class CompiledFolders {
    private static final String SADDLE = "_lvl1saddle";
    private static final Set<String> OWN = Set.of("", "_nbd", "_coat");
    private static final Set<String> PROJECTILES = Set.of("magma_shot", "plasma_bolt");

    private CompiledFolders() {
    }

    public static void install() {
        // Fabric doesn't use CompiledFiles, this is handled differently
    }

    static String folder(String key) {
        if (key.endsWith(SADDLE)) {
            return "equipment/saddles/" + key.substring(0, key.length() - SADDLE.length()) + "/";
        }
        if (key.endsWith("_plush")) {
            return "plush/";
        }
        if (PROJECTILES.contains(key)) {
            return "projectiles/";
        }
        for (DragonType type : DragonType.values()) {
            String id = type.getSerializedName();
            if (!key.startsWith(id)) continue;
            if (OWN.contains(key.substring(id.length()))) {
                return "dragons/";
            }
            if (!key.startsWith(id + "_")) continue;
            return "equipment/attachments/";
        }
        return null;
    }
}