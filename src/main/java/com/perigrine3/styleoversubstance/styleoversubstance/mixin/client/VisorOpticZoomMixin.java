package com.perigrine3.styleoversubstance.styleoversubstance.mixin.client;

import com.perigrine3.createcybernetics.item.ModItems;
import com.perigrine3.createcybernetics.item.cyberware.eyes.OpticZoomModuleItem;
import com.perigrine3.styleoversubstance.styleoversubstance.compat.cybernetics.VisorModuleToggles;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = OpticZoomModuleItem.class, remap = false)
abstract class VisorOpticZoomMixin {
    @Inject(method = "isZoomActiveForPlayer", at = @At("RETURN"), cancellable = true)
    private static void styleoversubstance$useVisorZoom(Player player, CallbackInfoReturnable<Boolean> cir) {
        if (!cir.getReturnValueZ() && VisorModuleToggles.hasActiveModule(player, ModItems.EYEUPGRADES_ZOOM.get())) {
            cir.setReturnValue(true);
        }
    }
}
