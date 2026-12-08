package com.perigrine3.styleoversubstance.styleoversubstance.mixin;

import com.perigrine3.styleoversubstance.styleoversubstance.api.GarmentData;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.items.IItemHandler;
import net.neoforged.neoforge.items.SlotItemHandler;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(targets = "top.theillusivec4.curios.common.inventory.CurioSlot", remap = false)
abstract class CurioSlotMixin extends SlotItemHandler {
    CurioSlotMixin(IItemHandler handler, int index, int x, int y) {
        super(handler, index, x, y);
    }

    @Override
    public int getMaxStackSize() {
        return GarmentData.isGarment(getItem()) ? 1 : super.getMaxStackSize();
    }

    @Override
    public int getMaxStackSize(ItemStack stack) {
        return GarmentData.isGarment(stack) ? 1 : super.getMaxStackSize(stack);
    }
}
