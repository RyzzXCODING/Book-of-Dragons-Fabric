package net.magister.bookofdragons.mixin.entity;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public class LivingEntityMixin {
    @Inject(method = "getAttributeValue", at = @At("HEAD"), cancellable = true)
    private void onGetAttributeValue(net.minecraft.world.entity.ai.attributes.Attribute attribute, CallbackInfoReturnable<Double> cir) {
        LivingEntity entity = (LivingEntity) (Object) this;
        if (entity.getType().getCategory() == net.minecraft.world.entity.MobCategory.CREATURE && attribute == Attributes.MAX_HEALTH) {
            // Custom health handling for dragons
        }
    }
}