package net.magister.bookofdragons.entity.rendering;

import net.magister.bookofdragons.entity.base.dragon.DragonBase;
import net.magister.bookofdragons.entity.component.IFaunaComponent;
import net.minecraft.resources.ResourceLocation;

public class DynamicTextureComponent implements IFaunaComponent {
    private final DragonBase entity;
    private ResourceLocation dynamicTexture = null;
    private boolean textureDirty = true;

    public DynamicTextureComponent(DragonBase entity) {
        this.entity = entity;
    }

    public ResourceLocation getDynamicTexture() {
        return dynamicTexture;
    }

    public void setDynamicTexture(ResourceLocation texture) {
        this.dynamicTexture = texture;
        this.textureDirty = true;
    }

    public void clearDynamicTexture() {
        this.dynamicTexture = null;
        this.textureDirty = true;
    }

    public boolean hasDynamicTexture() {
        return dynamicTexture != null;
    }

    public boolean isTextureDirty() {
        return textureDirty;
    }

    public void markTextureClean() {
        this.textureDirty = false;
    }

    @Override
    public void onAdd() {
    }

    @Override
    public void onRemove() {
    }

    @Override
    public void tick() {
    }

    @Override
    public void onSync() {
    }
}