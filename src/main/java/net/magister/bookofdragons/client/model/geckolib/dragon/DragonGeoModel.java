package net.magister.bookofdragons.client.model.geckolib.dragon;

import net.magister.bookofdragons.entity.base.dragon.DragonBase;
import software.bernie.geckolib.constant.DataTickets;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.model.data.EntityModelData;
import software.bernie.geckolib.renderer.layer.GeoRenderLayer;
import software.bernie.geckolib.util.RenderUtils;

import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.resources.ResourceLocation;

public abstract class DragonGeoModel<T extends DragonBase> extends GeoModel<T> {
    private final ResourceLocation modelResource;
    private final ResourceLocation textureResource;
    private final ResourceLocation animationResource;

    public DragonGeoModel(String dragonName) {
        this.modelResource = ResourceLocation.fromNamespaceAndPath("bookofdragons", "geckolib/models/" + dragonName + ".geo.json");
        this.textureResource = ResourceLocation.fromNamespaceAndPath("bookofdragons", "textures/entity/dragon/" + dragonName + ".png");
        this.animationResource = ResourceLocation.fromNamespaceAndPath("bookofdragons", "geckolib/animations/" + dragonName + ".animation.json");
    }

    @Override
    public ResourceLocation getModelResource(T animatable) {
        return modelResource;
    }

    @Override
    public ResourceLocation getTextureResource(T animatable) {
        return textureResource;
    }

    @Override
    public ResourceLocation getAnimationResource(T animatable) {
        return animationResource;
    }

    @Override
    public void setCustomAnimations(T entity, long uniqueID, EntityRenderState renderState) {
        super.setCustomAnimations(entity, uniqueID, renderState);
        
        // Head tracking
        EntityModelData entityData = renderState.getData(DataTickets.ENTITY_MODEL_DATA);
        if (entityData != null) {
            // Head rotation will be handled by animation controller
        }
    }
}