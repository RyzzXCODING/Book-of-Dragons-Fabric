package net.magister.bookofdragons.client.render.dragon;

import net.magister.bookofdragons.entity.custom.dragon.DeadlynadderEntity;
import net.magister.bookofdragons.entity.data.DragonType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class DeadlynadderRenderer extends MobRenderer<DeadlynadderEntity, net.magister.bookofdragons.client.model.dragon.DeadlynadderModel> {
    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath("bookofdragons", "textures/entity/dragon/deadlynadder.png");

    public DeadlynadderRenderer(EntityRendererProvider.Context context) {
        super(context, new net.magister.bookofdragons.client.model.dragon.DeadlynadderModel(context.bakeLayer(net.magister.bookofdragons.client.model.dragon.DeadlynadderModel.LAYER_LOCATION)), 0.5f);
    }

    @Override
    public ResourceLocation getTextureLocation(DeadlynadderEntity entity) {
        return TEXTURE;
    }
}