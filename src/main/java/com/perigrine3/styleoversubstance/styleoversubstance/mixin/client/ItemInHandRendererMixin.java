package com.perigrine3.styleoversubstance.styleoversubstance.mixin.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.perigrine3.styleoversubstance.styleoversubstance.client.skin.SkinWatchLayer;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.ItemInHandRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ItemInHandRenderer.class)
public abstract class ItemInHandRendererMixin {

    @Inject(method = "renderArmWithItem", at = @At(value = "INVOKE", target =
            "Lnet/minecraft/client/renderer/ItemInHandRenderer;renderItem(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/item/ItemDisplayContext;ZLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V"))
    private void styleoversubstance$renderHeldItemWatch(AbstractClientPlayer player, float partialTick, float pitch,
                                                       InteractionHand hand, float swing, ItemStack stack, float equip,
                                                       PoseStack poseStack, MultiBufferSource buffer, int light,
                                                       CallbackInfo ci) {
        if (hand == InteractionHand.MAIN_HAND) SkinWatchLayer.renderWithHeldItem(player, poseStack, buffer);
    }
}
