package com.perigrine3.styleoversubstance.styleoversubstance.client.skin;

import net.minecraft.resources.ResourceLocation;

final class BraceletSkinModifier extends SkinModifier {
    private final boolean overJacket;

    BraceletSkinModifier(ResourceLocation wide, ResourceLocation slim, boolean overJacket) {
        this(wide, slim, 0xFFFFFFFF, overJacket);
    }

    BraceletSkinModifier(ResourceLocation wide, ResourceLocation slim, int color, boolean overJacket) {
        super(wide, slim, color, false);
        this.overJacket = overJacket;
    }

    boolean overJacket() {
        return overJacket;
    }
}
