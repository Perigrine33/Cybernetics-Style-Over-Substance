package com.perigrine3.styleoversubstance.styleoversubstance.mixin.client;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.perigrine3.styleoversubstance.styleoversubstance.compat.cybernetics.VisorHudAccess;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.FogRenderer;
import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(FogRenderer.class)
abstract class VisorLowLightFogRendererMixin {
    @WrapOperation(method = "setupColor", at = @At(value = "INVOKE", target =
            "Lnet/minecraft/world/entity/LivingEntity;hasEffect(Lnet/minecraft/core/Holder;)Z"))
    private static boolean styleoversubstance$checkVisorLowLight(LivingEntity entity, Holder<MobEffect> effect,
            Operation<Boolean> original) {
        return original.call(entity, effect) || effect.equals(MobEffects.NIGHT_VISION)
                && entity instanceof LocalPlayer player
                && VisorHudAccess.hasNightVision(player);
    }
}
