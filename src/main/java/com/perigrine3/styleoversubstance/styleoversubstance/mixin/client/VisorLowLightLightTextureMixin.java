package com.perigrine3.styleoversubstance.styleoversubstance.mixin.client;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.perigrine3.styleoversubstance.styleoversubstance.compat.cybernetics.VisorHudAccess;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffects;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(LightTexture.class)
abstract class VisorLowLightLightTextureMixin {
    @WrapOperation(method = "updateLightTexture", at = @At(value = "INVOKE", target =
            "Lnet/minecraft/client/player/LocalPlayer;hasEffect(Lnet/minecraft/core/Holder;)Z"))
    private boolean styleoversubstance$checkVisorLowLight(LocalPlayer entity, Holder<MobEffect> effect,
            Operation<Boolean> original) {
        return original.call(entity, effect) || effect.equals(MobEffects.NIGHT_VISION)
                && VisorHudAccess.hasNightVision(entity);
    }
}
