package net.magister.bookofdragons.client.render.misc;

import com.mojang.blaze3d.vertex.PoseStack;
import net.magister.bookofdragons.client.render.misc.PlushTints;
import net.magister.bookofdragons.entity.custom.toy.PlushEntity;
import net.magister.bookofdragons.entity.custom.toy.PlushKind;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class PlushRenderer extends MobRenderer<PlushEntity, net.magister.bookofdragons.client.model.toy.PlushModel> {
    private final PlushKind kind;

    public PlushRenderer(EntityRendererProvider.Context context, PlushKind kind) {
        super(context, new net.magister.bookofdragons.client.model.toy.PlushModel(context.bakeLayer(net.magister.bookofdragons.client.model.toy.PlushModel.LAYER_LOCATION)), 0.3f);
        this.kind = kind;
        this.shadowRadius = kind.width() * 0.45f;
    }

    @Override
    public ResourceLocation getTextureLocation(PlushEntity plush) {
        return PlushTints.texture(this.kind, plush.color());
    }

    @Override
    public RenderType getRenderType(PlushEntity plush, float partialTick, PoseStack poseStack, net.minecraft.client.renderer.MultiBufferSource bufferSource, int packedLight) {
        return RenderType.entityCutoutNoCull(this.getTextureLocation(plush));
    }

    @Override
    protected void scale(PlushEntity plush, PoseStack poseStack, float partialTick) {
        float middle = plush.getBbHeight() / 2.0f;
        poseStack.translate(0.0f, middle, 0.0f);
        // Apply orientation - simplified
        poseStack.translate(0.0f, -middle, 0.0f);
        float tall = 1.0f; // plush.squish(partialTick);
        float wide = 1.0f / (float)Math.sqrt(tall);
        poseStack.scale(wide, tall, wide);
    }

    @Override
    public boolean shouldShowName(PlushEntity plush) {
        return plush.hasCustomName() && plush == this.entityRenderDispatcher.crosshairPickEntity;
    }
}