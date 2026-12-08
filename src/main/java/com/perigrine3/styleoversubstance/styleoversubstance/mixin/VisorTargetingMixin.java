package com.perigrine3.styleoversubstance.styleoversubstance.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import com.perigrine3.createcybernetics.common.events.TargetingModuleServerEvents;
import com.perigrine3.createcybernetics.item.ModItems;
import com.perigrine3.styleoversubstance.styleoversubstance.compat.cybernetics.VisorHudAccess;
import net.minecraft.server.level.ServerPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(value = TargetingModuleServerEvents.class, remap = false)
abstract class VisorTargetingMixin {
    @ModifyExpressionValue(method = "onDamageDealt", at = @At(value = "INVOKE", target =
            "Lnet/minecraft/server/level/ServerPlayer;hasData(Lnet/neoforged/neoforge/attachment/AttachmentType;)Z"))
    private static boolean styleoversubstance$allowExternalModule(boolean hasCyberware, @Local ServerPlayer player) {
        return hasCyberware || VisorHudAccess.hasModule(player, ModItems.EYEUPGRADES_TARGETING.get());
    }

    @ModifyExpressionValue(method = "onDamageDealt", at = @At(value = "INVOKE", target =
            "Lcom/perigrine3/createcybernetics/common/cyberware/CyberwareVisualInterface;isInstalledAndEnabled(Lcom/perigrine3/createcybernetics/common/capabilities/PlayerCyberwareData;Lnet/minecraft/world/item/Item;Lcom/perigrine3/createcybernetics/api/CyberwareSlot;)Z"))
    private static boolean styleoversubstance$allowVisorModule(boolean installed, @Local ServerPlayer player) {
        return installed || VisorHudAccess.hasModule(player, ModItems.EYEUPGRADES_TARGETING.get());
    }

    @ModifyExpressionValue(method = "onDamageDealt", at = @At(value = "INVOKE", target =
            "Lcom/perigrine3/createcybernetics/common/cyberware/CyberwareVisualInterface;hasWorkingVisualInterface(Lcom/perigrine3/createcybernetics/common/capabilities/PlayerCyberwareData;)Z"))
    private static boolean styleoversubstance$allowVisorDisplay(boolean active, @Local ServerPlayer player) {
        return active || VisorHudAccess.hasVisor(player);
    }
}
