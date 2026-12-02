package com.perigrine3.styleoversubstance.styleoversubstance.client.skin;

import net.minecraft.resources.ResourceLocation;

import java.util.EnumSet;

final class BodysuitSkinModifier extends SkinModifier {
    BodysuitSkinModifier(ResourceLocation wide, ResourceLocation slim, int color, boolean hideVanillaLayers,
                         EnumSet<HideVanilla> hideMask) {
        super(wide, slim, color, hideVanillaLayers, hideMask);
    }
}
