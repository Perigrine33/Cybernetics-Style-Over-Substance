package com.perigrine3.styleoversubstance.styleoversubstance.client.skin;

import com.mojang.blaze3d.vertex.PoseStack;
import com.perigrine3.createcybernetics.client.render.CyberwareLimbHider;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.player.PlayerModelPart;

import java.util.BitSet;

public final class StyleFirstPersonOverlayRender {
    private StyleFirstPersonOverlayRender() {}

    public static void render(AbstractClientPlayer player, HumanoidArm side, ModelPart arm, ModelPart sleeve,
                              PoseStack poseStack, MultiBufferSource buffer, int light) {
        if (player.isInvisible() || !arm.visible) return;
        boolean right = side == HumanoidArm.RIGHT;
        if (right ? !CyberwareLimbHider.shouldRenderRightArm(player) : !CyberwareLimbHider.shouldRenderLeftArm(player)) return;

        SkinModifierState state = SkinModifierManager.getPlayerSkinState(player);
        if (state == null || (!state.hasModifiers() && !state.hasHighlights())) return;

        var model = player.getSkin().model();
        BitSet bodysuitCoverage = null;
        BitSet pantsCoverage = null;
        BitSet necklaceCoverage = null;
        var armOverlay = right ? SkinModifier.OverlayPart.RIGHT_ARM : SkinModifier.OverlayPart.LEFT_ARM;
        var sleeveOverlay = right ? SkinModifier.OverlayPart.RIGHT_SLEEVE : SkinModifier.OverlayPart.LEFT_SLEEVE;
        var sleeveOption = right ? PlayerModelPart.RIGHT_SLEEVE : PlayerModelPart.LEFT_SLEEVE;
        boolean previousSleeveVisibility = sleeve.visible;
        // Clothing sleeves follow the player's sleeve option even if a modifier hides vanilla sleeve pixels.
        sleeve.visible = SkinVanillaWearVisibility.isModelPartShownNow(player, sleeveOption);

        try {
            for (SkinModifier modifier : state.getModifiers()) {
                if (modifier instanceof PlasticCasingSkinModifier) continue;

                boolean drawArm = modifier.rendersOverlayPart(armOverlay);
                boolean drawSleeve = sleeve.visible && modifier.rendersOverlayPart(sleeveOverlay);
                if (!drawArm && !drawSleeve) continue;

                var texture = modifier.getTexture(model);
                if (modifier instanceof BodysuitSkinModifier) {
                    if (bodysuitCoverage == null) bodysuitCoverage = ClothingPixelMask.forBodysuit(player, model, state);
                    texture = ClothingPixelMask.mask(texture, bodysuitCoverage);
                } else if (state.isNecklaceModifier(modifier)) {
                    if (necklaceCoverage == null) necklaceCoverage = ClothingPixelMask.forNecklace(player, model, state);
                    texture = ClothingPixelMask.mask(texture, necklaceCoverage);
                } else if (state.isPantsModifier(modifier)) {
                    if (pantsCoverage == null) pantsCoverage = ClothingPixelMask.forPants(player, model, state);
                    texture = ClothingPixelMask.mask(texture, pantsCoverage);
                }
                var vertices = buffer.getBuffer(modifier.getRenderType(texture));
                if (drawArm) arm.render(poseStack, vertices, light, OverlayTexture.NO_OVERLAY, modifier.getColor());
                if (drawSleeve) sleeve.render(poseStack, vertices, light, OverlayTexture.NO_OVERLAY, modifier.getColor());

                if (modifier.hasGlint()) {
                    var glint = buffer.getBuffer(SkinRenderTypes.translucentGlintOverlay(texture));
                    if (drawArm) arm.render(poseStack, glint, light, OverlayTexture.NO_OVERLAY);
                    if (drawSleeve) sleeve.render(poseStack, glint, light, OverlayTexture.NO_OVERLAY);
                }
            }

            for (SkinHighlight highlight : state.getHighlights()) {
                var texture = highlight.getTexture(model);
                boolean tintedEmissive = highlight.isEmissive() && highlight.tintOnEmissive();
                var renderType = tintedEmissive ? SkinRenderTypes.emissiveTinted(texture) : RenderType.entityTranslucent(texture);
                int highlightLight = highlight.isEmissive() ? LightTexture.FULL_BRIGHT : light;
                int color = highlight.isEmissive() && !tintedEmissive ? -1 : highlight.getColor();
                var vertices = buffer.getBuffer(renderType);
                arm.render(poseStack, vertices, highlightLight, OverlayTexture.NO_OVERLAY, color);
                if (sleeve.visible) sleeve.render(poseStack, vertices, highlightLight, OverlayTexture.NO_OVERLAY, color);
            }
        } finally {
            sleeve.visible = previousSleeveVisibility;
        }
    }
}
