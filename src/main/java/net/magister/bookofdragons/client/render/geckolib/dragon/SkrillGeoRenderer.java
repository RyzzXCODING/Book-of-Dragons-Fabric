package net.magister.bookofdragons.client.render.geckolib.dragon;

import net.magister.bookofdragons.client.model.geckolib.dragon.SkrillGeoModel;
import net.magister.bookofdragons.entity.custom.dragon.SkrillEntity;
import software.bernie.geckolib.renderer.GeoEntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

public class SkrillGeoRenderer extends DragonGeoRenderer<SkrillEntity> {
    public SkrillGeoRenderer(EntityRendererProvider.Context context) {
        super(context, new SkrillGeoModel(), 0.5f);
    }
}