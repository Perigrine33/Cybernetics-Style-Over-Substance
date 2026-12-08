package com.perigrine3.styleoversubstance.styleoversubstance.mixin;

import com.perigrine3.createcybernetics.item.ModItems;
import com.perigrine3.styleoversubstance.styleoversubstance.compat.cybernetics.VisorHudAccess;
import net.minecraft.server.level.ServerPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(targets = "com.perigrine3.createcybernetics.common.navigation.SharedNavigationServerManager", remap = false)
abstract class VisorNavigationServerMixin {
    @Inject(method = "hasFunctioningNavigationChip", at = @At("RETURN"), cancellable = true)
    private static void styleoversubstance$allowVisor(ServerPlayer player, CallbackInfoReturnable<Boolean> cir) {
        if (!cir.getReturnValueZ() && VisorHudAccess.hasModule(player, ModItems.EYEUPGRADES_NAVIGATIONCHIP.get())) {
            cir.setReturnValue(true);
        }
    }
}
