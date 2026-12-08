package com.perigrine3.styleoversubstance.styleoversubstance.mixin.client;

import com.perigrine3.createcybernetics.item.ModItems;
import com.perigrine3.styleoversubstance.styleoversubstance.compat.cybernetics.VisorHudAccess;
import net.minecraft.client.player.LocalPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(targets = "com.perigrine3.createcybernetics.client.render.TrajectoryPreviewClient", remap = false)
abstract class VisorTrajectoryMixin {
    @Shadow private static boolean externalEnable;

    @Inject(method = "shouldRender", at = @At("RETURN"), cancellable = true)
    private static void styleoversubstance$allowVisor(LocalPlayer player, CallbackInfoReturnable<Boolean> cir) {
        if (!cir.getReturnValueZ() && externalEnable && VisorHudAccess.hasModule(player, ModItems.EYEUPGRADES_TRAJECTORYCALCULATOR.get())) {
            cir.setReturnValue(true);
        }
    }
}
