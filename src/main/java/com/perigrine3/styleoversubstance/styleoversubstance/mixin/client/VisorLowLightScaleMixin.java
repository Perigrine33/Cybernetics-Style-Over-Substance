package com.perigrine3.styleoversubstance.styleoversubstance.mixin.client;

import com.perigrine3.styleoversubstance.styleoversubstance.compat.cybernetics.VisorHudAccess;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(GameRenderer.class)
abstract class VisorLowLightScaleMixin {
    @Inject(method = "getNightVisionScale", at = @At("HEAD"), cancellable = true)
    private static void styleoversubstance$useVisorLowLight(LivingEntity entity, float partialTick,
            CallbackInfoReturnable<Float> cir) {
        if (entity instanceof LocalPlayer player
                && VisorHudAccess.hasNightVision(player)) {
            cir.setReturnValue(1.0F);
        }
    }
}
