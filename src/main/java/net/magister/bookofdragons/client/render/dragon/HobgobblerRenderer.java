package net.magister.bookofdragons.client.render.dragon;

import net.magister.bookofdragons.entity.custom.dragon.HobgobblerEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class HobgobblerRenderer extends MobRenderer<HobgobblerEntity, net.magister.bookofdragons.client.model.dragon.HobgobblerModel> {
    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath("bookofdragons", "textures/entity/dragon/hobgobbler.png");

    public HobgobblerRenderer(EntityRendererProvider.Context context) {
        super(context, new net.magister.bookofdragons.client.model.dragon.HobgobblerModel(context.bakeLayer(net.magister.bookofdragons.client.model.dragon.HobgobblerModel.LAYER_LOCATION)), 0.5f);
    }

    @Override
    public ResourceLocation getTextureLocation(HobgobblerEntity entity) {
        return TEXTURE;
    }
}