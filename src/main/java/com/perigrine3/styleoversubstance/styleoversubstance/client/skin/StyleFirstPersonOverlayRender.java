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

import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;
import java.util.Set;


public final class StyleFirstPersonOverlayRender {
    private StyleFirstPersonOverlayRender() {}

    public static void render(AbstractClientPlayer player, HumanoidArm side, ModelPart arm, ModelPart sleeve,
                              PoseStack poseStack, MultiBufferSource buffer, int light) {
        render(player, side, arm, sleeve, poseStack, buffer, light, SkinModifierManager.getPlayerSkinState(player));
    }

    public static void render(AbstractClientPlayer player, HumanoidArm side, ModelPart arm, ModelPart sleeve,
                              PoseStack poseStack, MultiBufferSource buffer, int light, SkinModifierState state) {
        if (player.isInvisible() || !arm.visible) return;
        boolean right = side == HumanoidArm.RIGHT;
        if (right ? !CyberwareLimbHider.shouldRenderRightArm(player) : !CyberwareLimbHider.shouldRenderLeftArm(player)) return;

        if (state == null || (!state.hasModifiers() && !state.hasHighlights())) return;

        var armOverlay = right ? SkinModifier.OverlayPart.RIGHT_ARM : SkinModifier.OverlayPart.LEFT_ARM;
        var sleeveOverlay = right ? SkinModifier.OverlayPart.RIGHT_SLEEVE : SkinModifier.OverlayPart.LEFT_SLEEVE;
        var sleeveOption = right ? PlayerModelPart.RIGHT_SLEEVE : PlayerModelPart.LEFT_SLEEVE;
        boolean previousSleeveVisibility = sleeve.visible;
        // Clothing sleeves follow the player's sleeve option even if a modifier hides vanilla sleeve pixels.
        sleeve.visible = SkinVanillaWearVisibility.isModelPartShownNow(player, sleeveOption);

        try {
            visitLayers(player, state, (modifier, type, emissive, color) -> {
                boolean drawArm = modifier == null || modifier.rendersOverlayPart(armOverlay);
                boolean drawSleeve = sleeve.visible && (modifier == null || modifier.rendersOverlayPart(sleeveOverlay));
                if (!drawArm && !drawSleeve) return;
                var vertices = buffer.getBuffer(type);
                int layerLight = emissive ? LightTexture.FULL_BRIGHT : light;
                if (drawArm) arm.render(poseStack, vertices, layerLight, OverlayTexture.NO_OVERLAY, color);
                if (drawSleeve) sleeve.render(poseStack, vertices, layerLight, OverlayTexture.NO_OVERLAY, color);
            });
        } finally {
            sleeve.visible = previousSleeveVisibility;
        }
    }

    public record CubeLayer(RenderType type, boolean emissive, int color) {}

    // The skin draw and the queued overlays must use the same equipment snapshot.
    public record PointBlankFrame(List<CubeLayer> layers, BitSet coverage, Set<SkinModifier.HideVanilla> hidden) {
        private static final PointBlankFrame EMPTY = new PointBlankFrame(List.of(), new BitSet(), Set.of());
        private static PointBlankFrame current = EMPTY;

        public static PointBlankFrame current() {
            return current;
        }

        public static void begin(AbstractClientPlayer player) {
            clear();
            if (player == null || player.isInvisible()) return;
            SkinModifierState state = SkinModifierManager.getPlayerSkinState(player);
            if (state == null) return;
            current = new PointBlankFrame(cubeLayers(player, state),
                    ClothingPixelMask.forPlayer(player, player.getSkin().model(), state), state.getHideMask());
        }

        public static void clear() {
            current = EMPTY;
        }
    }

    // Point Blank supplies posed arm cubes with their own skin UVs instead of vanilla ModelParts.
    private static List<CubeLayer> cubeLayers(AbstractClientPlayer player, SkinModifierState state) {
        List<CubeLayer> layers = new ArrayList<>();
        visitLayers(player, state, (modifier, type, emissive, color) -> {
            if (modifier == null || modifier.rendersOverlayPart(SkinModifier.OverlayPart.RIGHT_ARM)
                    || modifier.rendersOverlayPart(SkinModifier.OverlayPart.LEFT_ARM)
                    || modifier.rendersOverlayPart(SkinModifier.OverlayPart.RIGHT_SLEEVE)
                    || modifier.rendersOverlayPart(SkinModifier.OverlayPart.LEFT_SLEEVE)) {
                layers.add(new CubeLayer(type, emissive, color));
            }
        });
        return layers;
    }

    @FunctionalInterface
    private interface LayerConsumer {
        void accept(SkinModifier modifier, RenderType type, boolean emissive, int color);
    }

    private static void visitLayers(AbstractClientPlayer player, SkinModifierState state, LayerConsumer consumer) {
        var masks = new ClothingPixelMask.LayerMasks(player, player.getSkin().model(), state);
        for (SkinModifier modifier : state.getModifiers()) {
            if (modifier instanceof PlasticCasingSkinModifier) continue;
            var texture = masks.texture(modifier);
            consumer.accept(modifier, modifier.getRenderType(texture), false, modifier.getColor());
            if (modifier.hasGlint()) {
                consumer.accept(modifier, SkinRenderTypes.translucentGlintOverlay(texture), false, -1);
            }
        }

        for (SkinHighlight highlight : state.getHighlights()) {
            var texture = masks.texture(highlight);
            boolean tintedEmissive = highlight.isEmissive() && highlight.tintOnEmissive();
            var type = tintedEmissive ? SkinRenderTypes.emissiveTinted(texture) : RenderType.entityTranslucent(texture);
            int color = highlight.isEmissive() && !tintedEmissive ? -1 : highlight.getColor();
            consumer.accept(null, type, highlight.isEmissive(), color);
        }
    }
}
