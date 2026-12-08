package com.perigrine3.styleoversubstance.styleoversubstance.mixin.client;

import com.perigrine3.styleoversubstance.styleoversubstance.compat.cybernetics.VisorHudAccess;
import net.minecraft.client.player.LocalPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(targets = "com.perigrine3.createcybernetics.screen.custom.hud.CyberwareHudLayer$CyberwareInstallQueries", remap = false)
abstract class VisorHudMixin {
    @Inject(method = "hasHudAccess", at = @At("RETURN"), cancellable = true)
    private static void styleoversubstance$allowVisor(LocalPlayer player, CallbackInfoReturnable<Boolean> cir) {
        if (!cir.getReturnValueZ() && VisorHudAccess.hasVisor(player)) {
            cir.setReturnValue(true);
        }
    }
}
