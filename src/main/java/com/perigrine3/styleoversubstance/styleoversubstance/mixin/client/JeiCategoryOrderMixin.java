package com.perigrine3.styleoversubstance.styleoversubstance.mixin.client;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Comparator;

@Pseudo
@Mixin(targets = "mezz.jei.library.config.RecipeCategorySortingConfig", remap = false)
abstract class JeiCategoryOrderMixin {
    // JEI applies saved category positions separately, preserving custom orders.
    @Inject(method = "getDefaultSortOrder", at = @At("RETURN"), cancellable = true, require = 0)
    private void styleoversubstance$prioritizeTailoring(CallbackInfoReturnable<Comparator<String>> cir) {
        Comparator<String> priority = Comparator.comparingInt(id -> switch (id) {
            case "minecraft:crafting" -> 0;
            case "styleoversubstance:garment_table" -> 1;
            default -> 2;
        });
        cir.setReturnValue(priority.thenComparing(cir.getReturnValue()));
    }
}
