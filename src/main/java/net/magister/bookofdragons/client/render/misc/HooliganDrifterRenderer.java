package net.magister.bookofdragons.client.render.misc;

import net.magister.bookofdragons.entity.custom.HooliganDrifterEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.client.renderer.entity.layers.HumanoidArmorLayer;
import net.minecraft.resources.ResourceLocation;

public class HooliganDrifterRenderer extends HumanoidMobRenderer<HooliganDrifterEntity> {
    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath("bookofdragons", "textures/entity/misc/hooligan_drifter.png");

    public HooliganDrifterRenderer(EntityRendererProvider.Context context) {
        super(context, new net.minecraft.client.model.HumanoidModel<>(context.bakeLayer(net.minecraft.client.model.HumanoidModel.createMesh(CubeDeformation.NONE, 0.0f), HumanoidModel.ModelLayers.HUMANOID)), 0.5f);
        this.addLayer(new HumanoidArmorLayer(this, context.getModelManager(), context.getEquipmentRenderer()));
    }

    @Override
    public ResourceLocation getTextureLocation(HooliganDrifterEntity entity) {
        return TEXTURE;
    }
}