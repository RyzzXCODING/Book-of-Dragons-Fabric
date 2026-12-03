package net.magister.bookofdragons.client.render.misc;

import net.magister.bookofdragons.entity.custom.toy.PlushKind;
import net.magister.bookofdragons.entity.custom.toy.PlushSkins;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.DyeColor;

import javax.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

final class PlushTints {
    private static final Map<String, ResourceLocation> MADE = new HashMap<>();

    private PlushTints() {
    }

    static ResourceLocation texture(PlushKind kind, @Nullable DyeColor color) {
        PlushSkins.Skins skins = PlushSkins.of(kind);
        if (skins != null) {
            ResourceLocation fallback = skins.fallback() == null ? kind.textureFile() : skins.fallback();
            return color == null ? fallback : skins.byDye().getOrDefault(color, fallback);
        }
        if (color == null || color == DyeColor.WHITE || !kind.dyeable()) {
            return kind.textureFile();
        }
        return MADE.computeIfAbsent(kind.id() + "_" + color.getName(), name -> make(kind, color, name));
    }

    static void clear() {
        for (ResourceLocation made : MADE.values()) {
            Minecraft.getInstance().getTextureManager().release(made);
        }
        MADE.clear();
    }

    private static ResourceLocation make(PlushKind kind, DyeColor color, String name) {
        // Simplified - returns the base texture for now
        // In a full implementation, this would dynamically dye the texture
        return kind.textureFile();
    }
}