package net.magister.bookofdragons.client.render.dragon;

import net.magister.bookofdragons.entity.custom.dragon.NightfuryEntity;
import net.magister.bookofdragons.entity.data.DragonType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class NightfuryRenderer extends MobRenderer<NightfuryEntity, net.magister.bookofdragons.client.model.dragon.NightfuryModel> {
    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath("bookofdragons", "textures/entity/dragon/nightfury.png");

    public NightfuryRenderer(EntityRendererProvider.Context context) {
        super(context, new net.magister.bookofdragons.client.model.dragon.NightfuryModel(context.bakeLayer(net.magister.bookofdragons.client.model.dragon.NightfuryModel.LAYER_LOCATION)), 0.5f);
    }

    @Override
    public ResourceLocation getTextureLocation(NightfuryEntity entity) {
        return TEXTURE;
    }
}