package com.perigrine3.styleoversubstance.styleoversubstance.mixin.client;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.sugar.Share;
import com.llamalad7.mixinextras.sugar.ref.LocalRef;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.perigrine3.styleoversubstance.styleoversubstance.client.model.PlayerAttachmentLayer;
import com.perigrine3.styleoversubstance.styleoversubstance.client.model.PlayerAttachmentManager;
import com.perigrine3.styleoversubstance.styleoversubstance.client.model.PlayerAttachmentState;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.MultiBufferSource;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(targets = "com.perigrine3.createcybernetics.client.render.SandevistanMirageTrail", remap = false)
abstract class SandevistanMirageTrailMixin {
    @WrapOperation(method = "renderTrailForPlayer", at = @At(value = "INVOKE", ordinal = 0, remap = false,
            target = "Lnet/minecraft/client/model/PlayerModel;renderToBuffer(Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/blaze3d/vertex/VertexConsumer;III)V"))
    private static void styleoversubstance$renderMirageClothing(
            PlayerModel<AbstractClientPlayer> model, PoseStack poseStack, VertexConsumer consumer,
            int light, int overlay, int color, Operation<Void> original,
            @Local(argsOnly = true) AbstractClientPlayer player,
            @Local(argsOnly = true) MultiBufferSource buffer,
            @Local(argsOnly = true) float partialTick,
            @Share("attachments") LocalRef<PlayerAttachmentState> attachments) {
        original.call(model, poseStack, consumer, light, overlay, color);
        if (attachments.get() == null) {
            attachments.set(PlayerAttachmentManager.getState(player));
        }
        PlayerAttachmentLayer.drawMirageAttachments(attachments.get(), player, model, poseStack, buffer,
                light, color, partialTick);
    }
}
