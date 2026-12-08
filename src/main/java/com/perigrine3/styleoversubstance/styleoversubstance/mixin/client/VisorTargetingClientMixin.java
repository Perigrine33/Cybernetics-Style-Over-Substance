package com.perigrine3.styleoversubstance.styleoversubstance.mixin.client;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import com.perigrine3.createcybernetics.api.CyberwareSlot;
import com.perigrine3.createcybernetics.client.TargetingModuleClientOutline;
import com.perigrine3.createcybernetics.common.capabilities.ModAttachments;
import com.perigrine3.createcybernetics.common.cyberware.CyberwareVisualInterface;
import com.perigrine3.createcybernetics.item.ModItems;
import com.perigrine3.styleoversubstance.styleoversubstance.compat.cybernetics.VisorHudAccess;
import net.minecraft.client.player.LocalPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(value = TargetingModuleClientOutline.class, remap = false)
abstract class VisorTargetingClientMixin {
    @ModifyExpressionValue(method = "onRenderLevelStage", at = @At(value = "INVOKE", target =
            "Lit/unimi/dsi/fastutil/ints/IntSet;isEmpty()Z"))
    private static boolean styleoversubstance$requireActiveTargeting(boolean empty, @Local LocalPlayer player) {
        if (empty) return true;

        var module = ModItems.EYEUPGRADES_TARGETING.get();
        if (VisorHudAccess.hasModule(player, module)) return false;

        var data = player.getData(ModAttachments.CYBERWARE);
        if (CyberwareVisualInterface.isInstalledAndEnabled(data, module, CyberwareSlot.EYES)
                && (CyberwareVisualInterface.hasWorkingVisualInterface(data) || VisorHudAccess.hasVisor(player))) {
            return false;
        }
        TargetingModuleClientOutline.clearTarget();
        return true;
    }
}
