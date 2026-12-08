package com.perigrine3.styleoversubstance.styleoversubstance.mixin;

import com.perigrine3.styleoversubstance.styleoversubstance.event.SunlightClothingDrops;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Mob;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Entity.class)
abstract class SunlightFireDurationMixin {
    @Inject(method = "setRemainingFireTicks", at = @At("HEAD"))
    private void styleoversubstance$clearReplacedFire(int ticks, CallbackInfo ci) {
        if ((Object) this instanceof Mob mob) {
            SunlightClothingDrops.clearIfFireReplaced(mob, ticks);
        }
    }
}
