package com.perigrine3.styleoversubstance.styleoversubstance.api;

import net.minecraft.world.item.ItemStack;

public interface IStyleClothingItem {
    default int getModSlots(ItemStack stack) {
        return GarmentData.MODIFIER_SLOT_COUNT;
    }
}
