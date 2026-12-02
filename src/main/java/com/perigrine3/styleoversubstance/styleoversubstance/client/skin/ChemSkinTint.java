package com.perigrine3.styleoversubstance.styleoversubstance.client.skin;

import com.perigrine3.createcybernetics.api.CyberwareSlot;
import com.perigrine3.styleoversubstance.styleoversubstance.item.ModItems;
import com.perigrine3.styleoversubstance.styleoversubstance.network.ChemSkinColor;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.util.FastColor;

public final class ChemSkinTint {
    private ChemSkinTint() {}

    public static int apply(AbstractClientPlayer player, int originalColor) {
        int color = ChemSkinColor.get(player);
        if (color == ChemSkinColor.DEFAULT) return originalColor;

        var data = SkinModifierManager.getVisualCyberware(player);
        if (data == null || !data.hasSpecificItem(ModItems.SKINUPGRADES_CHEMSKIN.get(), CyberwareSlot.SKIN)) {
            return originalColor;
        }
        return FastColor.ARGB32.multiply(originalColor, 0xFF000000 | color);
    }
}
