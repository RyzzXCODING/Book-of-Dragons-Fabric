package net.magister.bookofdragons.client.render.geckolib.dragon;

import net.magister.bookofdragons.client.model.geckolib.dragon.SpeedStingerGeoModel;
import net.magister.bookofdragons.entity.custom.dragon.SpeedStingerEntity;
import software.bernie.geckolib.renderer.GeoEntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

public class SpeedStingerGeoRenderer extends DragonGeoRenderer<SpeedStingerEntity> {
    public SpeedStingerGeoRenderer(EntityRendererProvider.Context context) {
        super(context, new SpeedStingerGeoModel(), 0.5f);
    }
}