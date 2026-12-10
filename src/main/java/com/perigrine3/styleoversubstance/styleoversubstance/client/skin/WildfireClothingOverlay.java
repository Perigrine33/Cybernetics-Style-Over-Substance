package com.perigrine3.styleoversubstance.styleoversubstance.client.skin;

import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;

import static com.perigrine3.styleoversubstance.styleoversubstance.client.skin.SkinRenderTypes.WildfirePass.*;

public final class WildfireClothingOverlay {
    private WildfireClothingOverlay() {}

    public static void render(AbstractClientPlayer player, MultiBufferSource buffer, int light,
                              SkinModifier.OverlayPart part, MeshRenderer mesh) {
        if (!SkinLayerHandler.shouldRenderOverlaysFor(player)) return;

        var state = SkinModifierManager.getPlayerSkinState(player);
        var masks = new ClothingPixelMask.LayerMasks(player, player.getSkin().model(), state);

        for (SkinModifier modifier : state.getModifiers()) {
            if (modifier instanceof PlasticCasingSkinModifier || !modifier.rendersOverlayPart(part)) continue;

            var texture = masks.texture(modifier);
            mesh.render(buffer.getBuffer(SkinRenderTypes.wildfireOverlay(texture, COLOR)), light, modifier.getColor());
            if (modifier.hasGlint()) {
                mesh.render(buffer.getBuffer(SkinRenderTypes.wildfireOverlay(texture, GLINT)), light, -1);
            }
        }

        for (SkinHighlight highlight : state.getJacketHighlights()) {
            var texture = masks.texture(highlight);
            boolean emissive = highlight.isEmissive();
            boolean tinted = highlight.tintOnEmissive();
            var type = SkinRenderTypes.wildfireOverlay(texture, emissive && tinted ? EMISSIVE_TINTED : COLOR);
            mesh.render(buffer.getBuffer(type), emissive ? LightTexture.FULL_BRIGHT : light,
                    emissive && !tinted ? -1 : highlight.getColor());
        }
    }

    @FunctionalInterface
    public interface MeshRenderer {
        void render(VertexConsumer vertices, int light, int color);
    }
}
