package net.magister.bookofdragons.client.render.dragon;

import net.magister.bookofdragons.entity.custom.dragon.TerribleTerrorEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class TerribleTerrorRenderer extends MobRenderer<TerribleTerrorEntity, net.magister.bookofdragons.client.model.dragon.TerribleTerrorModel> {
    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath("bookofdragons", "textures/entity/dragon/terrible_terror.png");

    public TerribleTerrorRenderer(EntityRendererProvider.Context context) {
        super(context, new net.magister.bookofdragons.client.model.dragon.TerribleTerrorModel(context.bakeLayer(net.magister.bookofdragons.client.model.dragon.TerribleTerrorModel.LAYER_LOCATION)), 0.5f);
    }

    @Override
    public ResourceLocation getTextureLocation(TerribleTerrorEntity entity) {
        return TEXTURE;
    }
}