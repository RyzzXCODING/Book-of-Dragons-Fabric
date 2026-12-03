package net.magister.bookofdragons.client.render.geckolib.dragon;

import net.magister.bookofdragons.client.model.geckolib.dragon.DeadlynadderGeoModel;
import net.magister.bookofdragons.entity.custom.dragon.DeadlynadderEntity;
import software.bernie.geckolib.renderer.GeoEntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

public class DeadlynadderGeoRenderer extends DragonGeoRenderer<DeadlynadderEntity> {
    public DeadlynadderGeoRenderer(EntityRendererProvider.Context context) {
        super(context, new DeadlynadderGeoModel(), 0.5f);
    }
}