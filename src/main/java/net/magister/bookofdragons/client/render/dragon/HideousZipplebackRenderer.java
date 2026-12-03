package net.magister.bookofdragons.client.render.dragon;

import net.magister.bookofdragons.entity.custom.dragon.HideousZipplebackEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class HideousZipplebackRenderer extends MobRenderer<HideousZipplebackEntity, net.magister.bookofdragons.client.model.dragon.HideousZipplebackModel> {
    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath("bookofdragons", "textures/entity/dragon/hideous_zippleback.png");

    public HideousZipplebackRenderer(EntityRendererProvider.Context context) {
        super(context, new net.magister.bookofdragons.client.model.dragon.HideousZipplebackModel(context.bakeLayer(net.magister.bookofdragons.client.model.dragon.HideousZipplebackModel.LAYER_LOCATION)), 0.5f);
    }

    @Override
    public ResourceLocation getTextureLocation(HideousZipplebackEntity entity) {
        return TEXTURE;
    }
}