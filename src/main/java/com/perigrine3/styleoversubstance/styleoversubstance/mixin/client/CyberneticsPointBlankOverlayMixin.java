package com.perigrine3.styleoversubstance.styleoversubstance.mixin.client;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.mojang.blaze3d.vertex.PoseStack;
import com.perigrine3.createcybernetics.compat.pointblank.PointBlankFirstPersonOverlayCompat;
import com.perigrine3.styleoversubstance.styleoversubstance.client.skin.ClothingPixelMask;
import com.perigrine3.styleoversubstance.styleoversubstance.client.skin.StyleFirstPersonOverlayRender.PointBlankFrame;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = PointBlankFirstPersonOverlayCompat.class, remap = false)
abstract class CyberneticsPointBlankOverlayMixin {
    @Shadow
    private static void captureCube(PoseStack pose, Object cube, RenderType type, int light, int overlay, int color) {
        throw new AssertionError();
    }

    @Inject(method = "beginFrame", at = @At("TAIL"))
    private static void styleoversubstance$prepareClothing(CallbackInfo ci) {
        PointBlankFrame.begin(Minecraft.getInstance().player);
    }

    @ModifyExpressionValue(method = "captureCubeOverlays", at = {
            @At(value = "INVOKE", target = "Lcom/perigrine3/createcybernetics/client/skin/SkinModifier;getTexture(Lnet/minecraft/client/resources/PlayerSkin$Model;)Lnet/minecraft/resources/ResourceLocation;"),
            @At(value = "INVOKE", target = "Lcom/perigrine3/createcybernetics/client/skin/SkinHighlight;getTexture(Lnet/minecraft/client/resources/PlayerSkin$Model;)Lnet/minecraft/resources/ResourceLocation;")
    })
    private static ResourceLocation styleoversubstance$maskCyberware(ResourceLocation texture) {
        return ClothingPixelMask.mask(texture, PointBlankFrame.current().coverage());
    }

    @Inject(method = "captureCubeOverlays", at = @At("RETURN"))
    private static void styleoversubstance$captureClothing(PoseStack pose, Object cube, int light, int overlay, CallbackInfo ci) {
        if (pose == null || cube == null) return;
        for (var layer : PointBlankFrame.current().layers()) {
            captureCube(pose, cube, layer.type(), layer.emissive() ? LightTexture.FULL_BRIGHT : light, overlay, layer.color());
        }
    }

    @Inject(method = "flush", at = @At("RETURN"))
    private static void styleoversubstance$clearClothing(MultiBufferSource buffer, CallbackInfo ci) {
        PointBlankFrame.clear();
    }
}
