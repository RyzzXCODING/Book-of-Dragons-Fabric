package net.magister.bookofdragons.client.render.geckolib.dragon;

import com.mojang.blaze3d.vertex.PoseStack;
import net.magister.bookofdragons.client.model.geckolib.dragon.DragonGeoModel;
import net.magister.bookofdragons.entity.base.dragon.DragonBase;
import software.bernie.geckolib.animatable.GeoAnimatable;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.renderer.GeoEntityRenderer;
import software.bernie.geckolib.renderer.layer.GeoRenderLayer;

import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.resources.ResourceLocation;

public abstract class DragonGeoRenderer<T extends DragonBase> extends GeoEntityRenderer<T> {
    protected final DragonGeoModel<T> model;

    public DragonGeoRenderer(EntityRendererProvider.Context context, DragonGeoModel<T> model, float shadowRadius) {
        super(context, model);
        this.model = model;
        this.shadowRadius = shadowRadius;
    }

    @Override
    public void render(T entity, EntityRenderState state, float partialTick, PoseStack poseStack, MultiBufferSource bufferSource, int packedLight) {
        super.render(entity, state, partialTick, poseStack, bufferSource, packedLight);
    }

    @Override
    public void applyRotations(T entity, PoseStack poseStack, float ageInTicks, float rotationYaw, float partialTick) {
        super.applyRotations(entity, poseStack, ageInTicks, rotationYaw, partialTick);
    }

    @Override
    public ResourceLocation getTextureLocation(T entity) {
        return model.getTextureResource(entity);
    }
}