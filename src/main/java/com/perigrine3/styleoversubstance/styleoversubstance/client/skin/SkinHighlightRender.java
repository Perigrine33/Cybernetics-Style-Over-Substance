package com.perigrine3.styleoversubstance.styleoversubstance.client.skin;

import net.minecraft.resources.ResourceLocation;

public final class SkinHighlightRender {

    private SkinHighlightRender() {}


    public static void apply(SkinModifierState state, boolean enabled, ResourceLocation wide, ResourceLocation slim, int color, boolean emissive) {
        apply(state, enabled, wide, slim, color, emissive, false);
    }

    public static void apply(SkinModifierState state, boolean enabled, ResourceLocation wide, ResourceLocation slim, int color, boolean emissive, boolean tintOnEmissive) {
        if (state == null) return;

        if (!enabled) {
            state.clearHighlights();
            return;
        }

        state.addHighlight(new SkinHighlight(wide, slim, color, emissive, tintOnEmissive));
    }
}
