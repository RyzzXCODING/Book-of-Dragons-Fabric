package net.magister.bookofdragons.client.render.dragon;

import net.magister.bookofdragons.entity.custom.dragon.SkrillEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class SkrillRenderer extends MobRenderer<SkrillEntity, net.magister.bookofdragons.client.model.dragon.SkrillModel> {
    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath("bookofdragons", "textures/entity/dragon/skrill.png");

    public SkrillRenderer(EntityRendererProvider.Context context) {
        super(context, new net.magister.bookofdragons.client.model.dragon.SkrillModel(context.bakeLayer(net.magister.bookofdragons.client.model.dragon.SkrillModel.LAYER_LOCATION)), 0.5f);
    }

    @Override
    public ResourceLocation getTextureLocation(SkrillEntity entity) {
        return TEXTURE;
    }
}