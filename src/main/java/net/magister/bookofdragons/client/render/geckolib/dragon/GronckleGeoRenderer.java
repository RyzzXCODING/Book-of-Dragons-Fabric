package net.magister.bookofdragons.client.render.geckolib.dragon;

import net.magister.bookofdragons.client.model.geckolib.dragon.GronckleGeoModel;
import net.magister.bookofdragons.entity.custom.dragon.GronckleEntity;
import software.bernie.geckolib.renderer.GeoEntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

public class GronckleGeoRenderer extends DragonGeoRenderer<GronckleEntity> {
    public GronckleGeoRenderer(EntityRendererProvider.Context context) {
        super(context, new GronckleGeoModel(), 0.5f);
    }
}