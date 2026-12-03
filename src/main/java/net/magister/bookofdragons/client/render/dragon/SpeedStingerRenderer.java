package net.magister.bookofdragons.client.render.dragon;

import net.magister.bookofdragons.entity.custom.dragon.SpeedStingerEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class SpeedStingerRenderer extends MobRenderer<SpeedStingerEntity, net.magister.bookofdragons.client.model.dragon.SpeedStingerModel> {
    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath("bookofdragons", "textures/entity/dragon/speed_stinger.png");

    public SpeedStingerRenderer(EntityRendererProvider.Context context) {
        super(context, new net.magister.bookofdragons.client.model.dragon.SpeedStingerModel(context.bakeLayer(net.magister.bookofdragons.client.model.dragon.SpeedStingerModel.LAYER_LOCATION)), 0.5f);
    }

    @Override
    public ResourceLocation getTextureLocation(SpeedStingerEntity entity) {
        return TEXTURE;
    }
}