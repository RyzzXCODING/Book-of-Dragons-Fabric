package net.magister.bookofdragons.client.render.geckolib.dragon;

import net.magister.bookofdragons.client.model.geckolib.dragon.HobgobblerGeoModel;
import net.magister.bookofdragons.entity.custom.dragon.HobgobblerEntity;
import software.bernie.geckolib.renderer.GeoEntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

public class HobgobblerGeoRenderer extends DragonGeoRenderer<HobgobblerEntity> {
    public HobgobblerGeoRenderer(EntityRendererProvider.Context context) {
        super(context, new HobgobblerGeoModel(), 0.5f);
    }
}