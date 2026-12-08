package com.perigrine3.styleoversubstance.styleoversubstance.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import com.perigrine3.createcybernetics.item.ModItems;
import com.perigrine3.createcybernetics.network.payload.BiomonitorScanRequestPayload;
import com.perigrine3.styleoversubstance.styleoversubstance.compat.cybernetics.VisorHudAccess;
import net.minecraft.server.level.ServerPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(value = BiomonitorScanRequestPayload.class, remap = false)
abstract class VisorBiomonitorServerMixin {
    @ModifyExpressionValue(method = "handle", at = @At(value = "INVOKE", target =
            "Lcom/perigrine3/createcybernetics/common/capabilities/PlayerCyberwareData;hasSpecificItem(Lnet/minecraft/world/item/Item;[Lcom/perigrine3/createcybernetics/api/CyberwareSlot;)Z"))
    private static boolean styleoversubstance$allowVisor(boolean installed, @Local(argsOnly = true) ServerPlayer player) {
        return installed || VisorHudAccess.hasModule(player, ModItems.EYEUPGRADES_BIOMONITOR.get());
    }
}
