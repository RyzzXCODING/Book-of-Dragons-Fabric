package net.magister.bookofdragons.client.render.geckolib.dragon;

import net.magister.bookofdragons.client.model.geckolib.dragon.MonstrousnightmareGeoModel;
import net.magister.bookofdragons.entity.custom.dragon.MonstrousnightmareEntity;
import software.bernie.geckolib.renderer.GeoEntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

public class MonstrousnightmareGeoRenderer extends DragonGeoRenderer<MonstrousnightmareEntity> {
    public MonstrousnightmareGeoRenderer(EntityRendererProvider.Context context) {
        super(context, new MonstrousnightmareGeoModel(), 0.5f);
    }
}