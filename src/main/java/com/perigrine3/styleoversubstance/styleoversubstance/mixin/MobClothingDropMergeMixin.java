package com.perigrine3.styleoversubstance.styleoversubstance.mixin;

import com.perigrine3.styleoversubstance.styleoversubstance.event.ClothingAdvancements;
import net.minecraft.world.entity.item.ItemEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ItemEntity.class)
abstract class MobClothingDropMergeMixin {
    @Inject(method = "tryToMerge", at = @At("HEAD"), cancellable = true)
    private void styleoversubstance$preserveDropSource(ItemEntity other, CallbackInfo ci) {
        if (ClothingAdvancements.isMobClothingDrop((ItemEntity) (Object) this)
                != ClothingAdvancements.isMobClothingDrop(other)) {
            ci.cancel();
        }
    }
}
