package net.magister.bookofdragons.client.render.dragon;

import net.magister.bookofdragons.entity.custom.dragon.MonstrousnightmareEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class MonstrousnightmareRenderer extends MobRenderer<MonstrousnightmareEntity, net.magister.bookofdragons.client.model.dragon.MonstrousnightmareModel> {
    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath("bookofdragons", "textures/entity/dragon/monstrous_nightmare.png");

    public MonstrousnightmareRenderer(EntityRendererProvider.Context context) {
        super(context, new net.magister.bookofdragons.client.model.dragon.MonstrousnightmareModel(context.bakeLayer(net.magister.bookofdragons.client.model.dragon.MonstrousnightmareModel.LAYER_LOCATION)), 0.5f);
    }

    @Override
    public ResourceLocation getTextureLocation(MonstrousnightmareEntity entity) {
        return TEXTURE;
    }
}