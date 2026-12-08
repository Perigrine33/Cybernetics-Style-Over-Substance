package com.perigrine3.styleoversubstance.styleoversubstance.mixin.client;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.sugar.Share;
import com.llamalad7.mixinextras.sugar.ref.LocalRef;
import com.perigrine3.createcybernetics.client.animation.PlayerAnimationPoseState;
import com.perigrine3.createcybernetics.client.skin.SkinHighlight;
import com.perigrine3.createcybernetics.client.skin.SkinHighlightRender;
import com.perigrine3.styleoversubstance.styleoversubstance.client.skin.ClothingPixelMask;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.resources.PlayerSkin;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.neoforge.client.event.RenderArmEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.util.BitSet;

@Mixin(value = SkinHighlightRender.class, remap = false)
public abstract class CyberneticsFirstPersonHighlightMixin {
    @WrapOperation(method = "onRenderArm", at = @At(value = "INVOKE", target =
            "Lnet/minecraft/client/model/PlayerModel;setupAnim(Lnet/minecraft/world/entity/LivingEntity;FFFFF)V"))
    private static void styleoversubstance$setupFirstPersonHighlightPose(
            PlayerModel<?> model, LivingEntity entity, float limbSwing, float limbSwingAmount,
            float ageInTicks, float headYaw, float headPitch, Operation<Void> original) {
        PlayerAnimationPoseState.beginFirstPerson(model);
        try {
            original.call(model, entity, limbSwing, limbSwingAmount, ageInTicks, headYaw, headPitch);
        } finally {
            PlayerAnimationPoseState.endFirstPerson(model);
        }
    }

    @WrapOperation(method = "onRenderArm", at = @At(value = "INVOKE", target =
            "Lcom/perigrine3/createcybernetics/client/skin/SkinHighlight;getTexture(Lnet/minecraft/client/resources/PlayerSkin$Model;)Lnet/minecraft/resources/ResourceLocation;"))
    private static ResourceLocation styleoversubstance$maskHighlights(SkinHighlight highlight, PlayerSkin.Model model,
                                                                       Operation<ResourceLocation> original,
                                                                       @Local(argsOnly = true) RenderArmEvent event,
                                                                       @Share("clothingCoverage") LocalRef<BitSet> coverage) {
        if (coverage.get() == null) coverage.set(ClothingPixelMask.forPlayer(event.getPlayer(), model));
        return ClothingPixelMask.mask(original.call(highlight, model), coverage.get());
    }
}
