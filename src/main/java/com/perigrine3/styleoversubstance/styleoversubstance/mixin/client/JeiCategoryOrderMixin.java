package com.perigrine3.styleoversubstance.styleoversubstance.mixin.client;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;

import java.util.Comparator;

@Pseudo
@Mixin(targets = "mezz.jei.library.config.RecipeCategorySortingConfig", remap = false)
abstract class JeiCategoryOrderMixin {
    // JEI 19.42 uses an instance method and 19.76 uses a static one. Both return the default comparator.
    @ModifyReturnValue(method = "getDefaultSortOrder()Ljava/util/Comparator;", at = @At("RETURN"), require = 0)
    private static Comparator<String> styleoversubstance$prioritizeTailoring(Comparator<String> original) {
        Comparator<String> priority = Comparator.comparingInt(id -> switch (id) {
            case "minecraft:crafting" -> 0;
            case "styleoversubstance:garment_table" -> 1;
            default -> 2;
        });
        return priority.thenComparing(original);
    }
}
