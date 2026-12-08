package com.perigrine3.styleoversubstance.styleoversubstance.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.perigrine3.styleoversubstance.styleoversubstance.event.SunlightClothingDrops;
import net.minecraft.world.entity.monster.AbstractSkeleton;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(AbstractSkeleton.class)
abstract class AbstractSkeletonSunlightMixin {
    @WrapOperation(method = "aiStep", at = @At(value = "INVOKE", target =
            "Lnet/minecraft/world/entity/monster/AbstractSkeleton;igniteForSeconds(F)V"))
    private void styleoversubstance$trackSunlight(AbstractSkeleton mob, float seconds, Operation<Void> original) {
        int previousFireTicks = mob.getRemainingFireTicks();
        original.call(mob, seconds);
        SunlightClothingDrops.markIgnition(mob, previousFireTicks);
    }
}
