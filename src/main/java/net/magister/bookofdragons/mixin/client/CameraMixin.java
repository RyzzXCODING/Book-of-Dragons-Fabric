package net.magister.bookofdragons.mixin.client;

import net.magister.bookofdragons.config.ModClientConfig;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Camera.class)
public class CameraMixin {
    @Inject(method = "getPosition", at = @At("HEAD"), cancellable = true)
    private void onGetPosition(CallbackInfoReturnable<Vec3> cir) {
        Minecraft mc = Minecraft.getInstance();
        Entity entity = mc.getCameraEntity();
        if (entity instanceof LivingEntity living && ModClientConfig.SPEC.enableRideCameraShake && living.isPassenger()) {
            // Camera shake logic for dragon riding
        }
    }
}