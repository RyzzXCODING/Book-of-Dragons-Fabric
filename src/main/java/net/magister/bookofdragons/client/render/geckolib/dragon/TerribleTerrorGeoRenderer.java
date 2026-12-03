package net.magister.bookofdragons.client.render.geckolib.dragon;

import net.magister.bookofdragons.client.model.geckolib.dragon.TerribleTerrorGeoModel;
import net.magister.bookofdragons.entity.custom.dragon.TerribleTerrorEntity;
import software.bernie.geckolib.renderer.GeoEntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

public class TerribleTerrorGeoRenderer extends DragonGeoRenderer<TerribleTerrorEntity> {
    public TerribleTerrorGeoRenderer(EntityRendererProvider.Context context) {
        super(context, new TerribleTerrorGeoModel(), 0.33f);
    }
}