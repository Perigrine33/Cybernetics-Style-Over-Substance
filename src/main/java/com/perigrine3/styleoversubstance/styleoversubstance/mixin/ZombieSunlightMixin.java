package com.perigrine3.styleoversubstance.styleoversubstance.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.perigrine3.styleoversubstance.styleoversubstance.event.SunlightClothingDrops;
import net.minecraft.world.entity.monster.Zombie;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Zombie.class)
abstract class ZombieSunlightMixin {
    @WrapOperation(method = "aiStep", at = @At(value = "INVOKE", target =
            "Lnet/minecraft/world/entity/monster/Zombie;igniteForSeconds(F)V"))
    private void styleoversubstance$trackSunlight(Zombie mob, float seconds, Operation<Void> original) {
        int previousFireTicks = mob.getRemainingFireTicks();
        original.call(mob, seconds);
        SunlightClothingDrops.markIgnition(mob, previousFireTicks);
    }
}
