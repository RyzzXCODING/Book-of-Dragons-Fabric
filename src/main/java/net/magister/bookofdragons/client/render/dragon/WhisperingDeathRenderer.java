package net.magister.bookofdragons.client.render.dragon;

import net.magister.bookofdragons.entity.custom.dragon.WhisperingDeathEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class WhisperingDeathRenderer extends MobRenderer<WhisperingDeathEntity, net.magister.bookofdragons.client.model.dragon.WhisperingDeathModel> {
    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath("bookofdragons", "textures/entity/dragon/whispering_death.png");

    public WhisperingDeathRenderer(EntityRendererProvider.Context context) {
        super(context, new net.magister.bookofdragons.client.model.dragon.WhisperingDeathModel(context.bakeLayer(net.magister.bookofdragons.client.model.dragon.WhisperingDeathModel.LAYER_LOCATION)), 0.5f);
    }

    @Override
    public ResourceLocation getTextureLocation(WhisperingDeathEntity entity) {
        return TEXTURE;
    }
}