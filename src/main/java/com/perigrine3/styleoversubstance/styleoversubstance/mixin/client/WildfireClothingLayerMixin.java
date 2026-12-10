package com.perigrine3.styleoversubstance.styleoversubstance.mixin.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.perigrine3.styleoversubstance.styleoversubstance.client.skin.SkinModifier.OverlayPart;
import com.perigrine3.styleoversubstance.styleoversubstance.client.skin.WildfireClothingOverlay;
import com.wildfire.render.WildfireModelRenderer.BreastModelBox;
import com.wildfire.render.WildfireModelRenderer.ModelBox;
import com.wildfire.render.WildfireModelRenderer.OverlayModelBox;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Pseudo
@Mixin(targets = "com.wildfire.render.GenderLayer", remap = false)
public abstract class WildfireClothingLayerMixin {
    @Shadow private BreastModelBox lBreast;
    @Shadow private BreastModelBox rBreast;
    @Shadow @Final private static OverlayModelBox lBreastWear;
    @Shadow @Final private static OverlayModelBox rBreastWear;

    @Shadow
    private static void renderBox(ModelBox box, PoseStack pose, VertexConsumer vertices,
                                  int light, int overlay, int color) {
        throw new AssertionError();
    }

    @Unique
    private static final String STYLE_RENDER_BREAST = "renderBreast(Lnet/minecraft/world/entity/LivingEntity;"
            + "Lnet/minecraft/world/item/ItemStack;Lcom/mojang/blaze3d/vertex/PoseStack;"
            + "Lnet/minecraft/client/renderer/MultiBufferSource;Lnet/minecraft/client/renderer/RenderType;IIFZZ)V";

    @Inject(method = STYLE_RENDER_BREAST, at = @At(value = "INVOKE", ordinal = 0, shift = At.Shift.AFTER,
            target = "Lcom/wildfire/render/GenderLayer;renderBox(Lcom/wildfire/render/WildfireModelRenderer$ModelBox;"
                    + "Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/blaze3d/vertex/VertexConsumer;III)V"), require = 0)
    private void styleoversubstance$renderBodyClothing(LivingEntity entity, ItemStack armor, PoseStack pose,
            MultiBufferSource buffer, RenderType skinType, int light, int overlay, float alpha,
            boolean left, boolean hasJacket, CallbackInfo ci) {
        styleoversubstance$renderClothing(entity, pose, buffer, light, overlay, OverlayPart.BODY,
                left ? lBreast : rBreast);
    }

    @Inject(method = STYLE_RENDER_BREAST, at = @At(value = "INVOKE", ordinal = 1, shift = At.Shift.AFTER,
            target = "Lcom/wildfire/render/GenderLayer;renderBox(Lcom/wildfire/render/WildfireModelRenderer$ModelBox;"
                    + "Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/blaze3d/vertex/VertexConsumer;III)V"), require = 0)
    private void styleoversubstance$renderJacketClothing(LivingEntity entity, ItemStack armor, PoseStack pose,
            MultiBufferSource buffer, RenderType skinType, int light, int overlay, float alpha,
            boolean left, boolean hasJacket, CallbackInfo ci) {
        styleoversubstance$renderClothing(entity, pose, buffer, light, overlay, OverlayPart.JACKET,
                left ? lBreastWear : rBreastWear);
    }

    @Unique
    private static void styleoversubstance$renderClothing(LivingEntity entity, PoseStack pose, MultiBufferSource buffer,
            int light, int overlay, OverlayPart part, ModelBox box) {
        if (!(entity instanceof AbstractClientPlayer player)) return;

        WildfireClothingOverlay.render(player, buffer, light, part,
                (vertices, packedLight, color) -> renderBox(box, pose, vertices, packedLight, overlay, color));
    }
}
