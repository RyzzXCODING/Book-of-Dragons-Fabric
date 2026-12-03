package net.magister.bookofdragons.client.render.geckolib.dragon;

import net.magister.bookofdragons.client.model.geckolib.dragon.WhisperingDeathGeoModel;
import net.magister.bookofdragons.entity.custom.dragon.WhisperingDeathEntity;
import software.bernie.geckolib.renderer.GeoEntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

public class WhisperingDeathGeoRenderer extends DragonGeoRenderer<WhisperingDeathEntity> {
    public WhisperingDeathGeoRenderer(EntityRendererProvider.Context context) {
        super(context, new WhisperingDeathGeoModel(), 0.45f);
    }
}