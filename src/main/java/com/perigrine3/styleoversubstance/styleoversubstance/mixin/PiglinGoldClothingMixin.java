package com.perigrine3.styleoversubstance.styleoversubstance.mixin;

import com.perigrine3.styleoversubstance.styleoversubstance.api.StyleClothingApi;
import com.perigrine3.styleoversubstance.styleoversubstance.util.ModTags;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.piglin.PiglinAi;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(PiglinAi.class)
abstract class PiglinGoldClothingMixin {
    @Inject(method = "isWearingGold", at = @At("RETURN"), cancellable = true)
    private static void styleoversubstance$checkGoldClothing(LivingEntity entity, CallbackInfoReturnable<Boolean> cir) {
        if (!cir.getReturnValueZ() && entity instanceof Player player
                && StyleClothingApi.hasEquipped(player, ModTags.Items.GOLD_CLOTHING)) {
            cir.setReturnValue(true);
        }
    }
}
