package com.perigrine3.styleoversubstance.styleoversubstance.mixin.client;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.sugar.Share;
import com.llamalad7.mixinextras.sugar.ref.LocalRef;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.perigrine3.styleoversubstance.styleoversubstance.client.skin.ChemSkinTint;
import com.perigrine3.styleoversubstance.styleoversubstance.client.skin.PlasticCasingSkinModifier;
import com.perigrine3.styleoversubstance.styleoversubstance.client.skin.SkinModifierManager;
import com.perigrine3.styleoversubstance.styleoversubstance.client.skin.SkinModifierState;
import com.perigrine3.styleoversubstance.styleoversubstance.client.skin.SkinWatchLayer;
import com.perigrine3.styleoversubstance.styleoversubstance.client.skin.StyleFirstPersonOverlayRender;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.player.PlayerRenderer;
import net.minecraft.world.entity.HumanoidArm;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerRenderer.class)
public abstract class PlayerRendererMixin {

    @WrapOperation(method = "renderHand", at = @At(value = "INVOKE", target =
            "Lnet/minecraft/client/model/geom/ModelPart;render(Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/blaze3d/vertex/VertexConsumer;II)V"))
    private void styleoversubstance$renderHandSkin(ModelPart part, PoseStack pose, VertexConsumer vertices, int light,
            int overlay, Operation<Void> original, @Local(argsOnly = true) AbstractClientPlayer player,
            @Local(argsOnly = true, ordinal = 1) ModelPart sleeve, @Share("clothing") LocalRef<SkinModifierState> clothing) {
        // Better Combat bypasses RenderArmEvent. Skip only the skin draw, leaving the sleeve posed for clothing.
        if (part == sleeve) {
            var model = ((PlayerRenderer) (Object) this).getModel();
            HumanoidArm side = sleeve == model.rightSleeve ? HumanoidArm.RIGHT : HumanoidArm.LEFT;
            clothing.set(SkinModifierManager.getPlayerSkinState(player));
            if (clothing.get().hidesVanillaSleeve(side)) return;
        }
        int color = ChemSkinTint.apply(player, -1);
        if (color == -1) {
            original.call(part, pose, vertices, light, overlay);
        } else {
            part.render(pose, vertices, light, overlay, color);
        }
    }

    @Inject(method = "renderHand", at = @At("TAIL"))
    private void styleoversubstance$renderSkinOverlays(PoseStack poseStack, MultiBufferSource buffer, int light,
                                                      AbstractClientPlayer player, ModelPart arm, ModelPart sleeve,
                                                      CallbackInfo ci, @Share("clothing") LocalRef<SkinModifierState> clothing) {
        var model = ((PlayerRenderer) (Object) this).getModel();
        HumanoidArm side = arm == model.rightArm ? HumanoidArm.RIGHT : HumanoidArm.LEFT;
        var state = clothing.get() != null ? clothing.get() : SkinModifierManager.getPlayerSkinState(player);
        PlasticCasingSkinModifier.renderHand(player, poseStack, buffer, light, arm, sleeve, !state.hidesVanillaSleeve(side));
        StyleFirstPersonOverlayRender.render(player, side, arm, sleeve, poseStack, buffer, light, state);
    }

    @Inject(method = "renderRightHand", at = @At("TAIL"))
    private void styleoversubstance$renderRightWatch(PoseStack poseStack, MultiBufferSource buffer, int light,
                                                    AbstractClientPlayer player, CallbackInfo ci) {
        var model = ((PlayerRenderer) (Object) this).getModel();
        SkinWatchLayer.renderFirstPerson(player, model, model.rightArm, poseStack, buffer);
    }

    @Inject(method = "renderLeftHand", at = @At("TAIL"))
    private void styleoversubstance$renderLeftWatch(PoseStack poseStack, MultiBufferSource buffer, int light,
                                                   AbstractClientPlayer player, CallbackInfo ci) {
        var model = ((PlayerRenderer) (Object) this).getModel();
        SkinWatchLayer.renderFirstPerson(player, model, model.leftArm, poseStack, buffer);
    }
}
