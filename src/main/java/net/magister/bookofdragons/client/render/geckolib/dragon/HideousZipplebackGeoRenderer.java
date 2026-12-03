package net.magister.bookofdragons.client.render.geckolib.dragon;

import net.magister.bookofdragons.client.model.geckolib.dragon.HideousZipplebackGeoModel;
import net.magister.bookofdragons.entity.custom.dragon.HideousZipplebackEntity;
import software.bernie.geckolib.renderer.GeoEntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

public class HideousZipplebackGeoRenderer extends DragonGeoRenderer<HideousZipplebackEntity> {
    public HideousZipplebackGeoRenderer(EntityRendererProvider.Context context) {
        super(context, new HideousZipplebackGeoModel(), 0.5f);
    }
}