package net.magister.bookofdragons.client.render.geckolib.dragon;

import net.magister.bookofdragons.client.model.geckolib.dragon.NightfuryGeoModel;
import net.magister.bookofdragons.entity.custom.dragon.NightfuryEntity;
import software.bernie.geckolib.renderer.GeoEntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

public class NightfuryGeoRenderer extends DragonGeoRenderer<NightfuryEntity> {
    public NightfuryGeoRenderer(EntityRendererProvider.Context context) {
        super(context, new NightfuryGeoModel(), 0.5f);
    }
}