package com.perigrine3.styleoversubstance.styleoversubstance.mixin.client;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.vertex.PoseStack;
import com.perigrine3.createcybernetics.compat.playeranimator.PlayerAnimatorFirstPersonOverlayCompat;
import com.perigrine3.styleoversubstance.styleoversubstance.client.skin.ClothingPixelMask;
import com.perigrine3.styleoversubstance.styleoversubstance.client.skin.SkinRenderTypes;
import com.perigrine3.styleoversubstance.styleoversubstance.client.skin.StyleFirstPersonOverlayRender;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.HumanoidArm;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

import java.util.BitSet;

@Mixin(value = PlayerAnimatorFirstPersonOverlayCompat.class, remap = false)
abstract class CyberneticsAnimatedArmOverlayMixin {
    @Unique
    private static final ThreadLocal<BitSet> styleoversubstance$coverage = new ThreadLocal<>();

    @WrapMethod(method = "renderFirstPersonPlayerOverlays")
    private static void styleoversubstance$maskAnimatedArms(AbstractClientPlayer player,
            PlayerModel<AbstractClientPlayer> model, PoseStack pose, MultiBufferSource buffer,
            int light, Operation<Void> original) {
        if (!PlayerAnimatorFirstPersonOverlayCompat.shouldRenderFirstPersonPlayerOverlay(player)) {
            original.call(player, model, pose, buffer, light);
            return;
        }
        styleoversubstance$withCoverage(player, () -> original.call(player, model, pose, buffer, light));
        // Cybernetics can return early when the player only has clothing equipped.
        if (model == null || pose == null || buffer == null) return;
        StyleFirstPersonOverlayRender.render(player, HumanoidArm.RIGHT, model.rightArm, model.rightSleeve, pose, buffer, light);
        StyleFirstPersonOverlayRender.render(player, HumanoidArm.LEFT, model.leftArm, model.leftSleeve, pose, buffer, light);
    }

    @WrapMethod(method = "renderVanillaFirstPersonArmOverlays")
    private static void styleoversubstance$maskVanillaArm(AbstractClientPlayer player, HumanoidArm arm,
            PlayerModel<AbstractClientPlayer> model, PoseStack pose, MultiBufferSource buffer,
            int light, Operation<Void> original) {
        styleoversubstance$withCoverage(player, () -> original.call(player, arm, model, pose, buffer, light));
    }

    @Unique
    private static void styleoversubstance$withCoverage(AbstractClientPlayer player, Runnable render) {
        BitSet previous = styleoversubstance$coverage.get();
        try {
            if (player != null) {
                styleoversubstance$coverage.set(ClothingPixelMask.forPlayer(player, player.getSkin().model()));
            }
            render.run();
        } finally {
            if (previous == null) styleoversubstance$coverage.remove();
            else styleoversubstance$coverage.set(previous);
        }
    }

    @ModifyExpressionValue(method = "renderArmModifiers", at = @At(value = "INVOKE", target =
            "Lcom/perigrine3/createcybernetics/client/skin/SkinModifier;getTexture(Lnet/minecraft/client/resources/PlayerSkin$Model;)Lnet/minecraft/resources/ResourceLocation;"))
    private static ResourceLocation styleoversubstance$maskModifier(ResourceLocation texture) {
        return styleoversubstance$mask(texture);
    }

    @ModifyExpressionValue(method = "renderArmHighlights", at = @At(value = "INVOKE", target =
            "Lcom/perigrine3/createcybernetics/client/skin/SkinHighlight;getTexture(Lnet/minecraft/client/resources/PlayerSkin$Model;)Lnet/minecraft/resources/ResourceLocation;"))
    private static ResourceLocation styleoversubstance$maskHighlight(ResourceLocation texture) {
        return styleoversubstance$mask(texture);
    }

    @ModifyExpressionValue(method = "renderArmModifiers", at = @At(value = "INVOKE", target =
            "Lnet/minecraft/client/renderer/RenderType;entityGlint()Lnet/minecraft/client/renderer/RenderType;"))
    private static RenderType styleoversubstance$maskGlint(RenderType original, @Local ResourceLocation texture) {
        BitSet coverage = styleoversubstance$coverage.get();
        return coverage == null || coverage.isEmpty() ? original : SkinRenderTypes.translucentGlintOverlay(texture);
    }

    @Unique
    private static ResourceLocation styleoversubstance$mask(ResourceLocation texture) {
        BitSet coverage = styleoversubstance$coverage.get();
        return coverage == null ? texture : ClothingPixelMask.mask(texture, coverage);
    }
}
