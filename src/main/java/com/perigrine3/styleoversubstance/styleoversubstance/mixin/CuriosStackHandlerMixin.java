package com.perigrine3.styleoversubstance.styleoversubstance.mixin;

import com.perigrine3.styleoversubstance.styleoversubstance.api.GarmentData;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.items.ItemStackHandler;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(targets = "top.theillusivec4.curios.common.inventory.DynamicStackHandler", remap = false)
abstract class CuriosStackHandlerMixin extends ItemStackHandler {
    @Override
    protected int getStackLimit(int slot, ItemStack stack) {
        return GarmentData.isGarment(stack) ? 1 : super.getStackLimit(slot, stack);
    }
}
