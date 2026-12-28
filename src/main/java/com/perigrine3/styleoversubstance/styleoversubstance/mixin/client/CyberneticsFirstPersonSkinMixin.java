package com.perigrine3.styleoversubstance.styleoversubstance.mixin.client;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.sugar.Share;
import com.llamalad7.mixinextras.sugar.ref.LocalRef;
import com.perigrine3.createcybernetics.client.skin.SkinModifier;
import com.perigrine3.createcybernetics.client.skin.SkinLayerRender.FirstPersonSkinOverlayRenderer;
import com.perigrine3.styleoversubstance.styleoversubstance.client.skin.ChemSkinTint;
import com.perigrine3.styleoversubstance.styleoversubstance.client.skin.ClothingPixelMask;
import com.perigrine3.styleoversubstance.styleoversubstance.client.skin.SkinModifierManager;
import com.perigrine3.styleoversubstance.styleoversubstance.client.skin.SkinModifierState;
import com.perigrine3.styleoversubstance.styleoversubstance.client.skin.StyleFirstPersonOverlayRender;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.resources.PlayerSkin;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.client.event.RenderArmEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.Slice;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.BitSet;

@Mixin(value = FirstPersonSkinOverlayRenderer.class, remap = false)
public abstract class CyberneticsFirstPersonSkinMixin {
    @Unique
    private static SkinModifierState styleoversubstance$clothing(RenderArmEvent event, LocalRef<SkinModifierState> state) {
        if (state.get() == null) state.set(SkinModifierManager.getPlayerSkinState(event.getPlayer()));
        return state.get();
    }

    // Cybernetics checks this separately for the base skin and the player-skin underlay.
    @ModifyExpressionValue(method = "onRenderArm", at = @At(value = "INVOKE", target =
            "Lcom/perigrine3/createcybernetics/client/skin/SkinLayerRender$FirstPersonArmRenderRequest;shouldRenderVanillaSleeve()Z"))
    private static boolean styleoversubstance$showSkinSleeve(boolean visible, @Local(argsOnly = true) RenderArmEvent event,
            @Share("clothing") LocalRef<SkinModifierState> clothing) {
        return visible && !styleoversubstance$clothing(event, clothing).hidesVanillaSleeve(event.getArm());
    }

    @WrapOperation(method = "onRenderArm", at = @At(value = "INVOKE", target =
            "Lcom/perigrine3/createcybernetics/client/skin/SkinModifier;getTexture(Lnet/minecraft/client/resources/PlayerSkin$Model;)Lnet/minecraft/resources/ResourceLocation;"))
    private static ResourceLocation styleoversubstance$maskCyberware(SkinModifier modifier, PlayerSkin.Model model,
                                                                      Operation<ResourceLocation> original,
                                                                      @Local(argsOnly = true) RenderArmEvent event,
                                                                      @Share("clothingCoverage") LocalRef<BitSet> coverage,
                                                                      @Share("clothing") LocalRef<SkinModifierState> clothing) {
        if (coverage.get() == null) {
            coverage.set(ClothingPixelMask.forPlayer(event.getPlayer(), model, styleoversubstance$clothing(event, clothing)));
        }
        return ClothingPixelMask.mask(original.call(modifier, model), coverage.get());
    }

    // Draw the clothes before Cybernetics restores the arm pose and removes its first-person scale.
    @Inject(method = "onRenderArm", at = @At(value = "INVOKE", ordinal = 0, target =
            "Lcom/perigrine3/createcybernetics/client/animation/PlayerAnimationPoseState;endFirstPerson(Lnet/minecraft/client/model/PlayerModel;)V"))
    private static void styleoversubstance$renderClothing(RenderArmEvent event, CallbackInfo ci,
                                                         @Local(ordinal = 0) ModelPart arm,
                                                         @Local(ordinal = 1) ModelPart sleeve,
                                                         @Share("clothing") LocalRef<SkinModifierState> clothing) {
        StyleFirstPersonOverlayRender.render(event.getPlayer(), event.getArm(), arm, sleeve,
                event.getPoseStack(), event.getMultiBufferSource(), event.getPackedLight(), styleoversubstance$clothing(event, clothing));
    }

    // Tint the player texture and its underlay, before the cyberware overlay loop.
    @ModifyArg(method = "onRenderArm", index = 4,
            slice = @Slice(
                    from = @At(value = "INVOKE", target = "Lnet/minecraft/client/resources/PlayerSkin;texture()Lnet/minecraft/resources/ResourceLocation;", ordinal = 0),
                    to = @At(value = "INVOKE", target = "Lcom/perigrine3/createcybernetics/client/skin/SkinModifierState;getModifiers()Ljava/util/List;")),
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/model/geom/ModelPart;render(Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/blaze3d/vertex/VertexConsumer;III)V"))
    private static int styleoversubstance$tintBaseArm(int color, @Local(argsOnly = true) RenderArmEvent event) {
        return ChemSkinTint.apply(event.getPlayer(), color);
    }
}
