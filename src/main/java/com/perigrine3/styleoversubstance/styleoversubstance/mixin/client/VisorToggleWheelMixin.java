package com.perigrine3.styleoversubstance.styleoversubstance.mixin.client;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.perigrine3.createcybernetics.api.CyberwareSlot;
import com.perigrine3.createcybernetics.api.InstalledCyberware;
import com.perigrine3.createcybernetics.common.capabilities.PlayerCyberwareData;
import com.perigrine3.createcybernetics.network.payload.CyberwareTogglePayloads.ToggleCyberwarePayload;
import com.perigrine3.createcybernetics.screen.custom.toggle_wheel.CyberwareToggleWheelScreen;
import com.perigrine3.styleoversubstance.styleoversubstance.compat.cybernetics.VisorHudAccess;
import com.perigrine3.styleoversubstance.styleoversubstance.compat.cybernetics.VisorModuleToggles;
import com.perigrine3.styleoversubstance.styleoversubstance.network.VisorModuleTogglePayload;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.network.PacketDistributor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.util.Arrays;
import java.util.EnumMap;
import java.util.Map;

@Mixin(value = CyberwareToggleWheelScreen.class, remap = false)
abstract class VisorToggleWheelMixin {
    @WrapOperation(method = "rebuildEntries", at = @At(value = "INVOKE", target =
            "Lnet/minecraft/client/player/LocalPlayer;hasData(Lnet/neoforged/neoforge/attachment/AttachmentType;)Z"))
    private static boolean styleoversubstance$allowVisorWheel(LocalPlayer player, AttachmentType<?> type,
            Operation<Boolean> original) {
        return original.call(player, type) || VisorHudAccess.hasVisor(player);
    }

    @WrapOperation(method = "rebuildEntries", at = @At(value = "INVOKE", target =
            "Lcom/perigrine3/createcybernetics/common/capabilities/PlayerCyberwareData;getAll()Ljava/util/Map;"))
    private static Map<CyberwareSlot, InstalledCyberware[]> styleoversubstance$addVisorModules(
            PlayerCyberwareData data, Operation<Map<CyberwareSlot, InstalledCyberware[]>> original) {
        var installed = original.call(data);
        var mounted = VisorModuleToggles.mountedModules(Minecraft.getInstance().player);
        if (mounted.isEmpty()) return installed;

        // Extra eye indices exist only in this view for the radial menu.
        InstalledCyberware[] eyes = installed.get(CyberwareSlot.EYES);
        int size = mounted.getLast().wheelIndex() + 1;
        var wheelEntries = eyes == null ? new InstalledCyberware[size] : Arrays.copyOf(eyes, Math.max(size, eyes.length));
        for (var module : mounted) {
            var icon = module.stack().copy();
            icon.set(DataComponents.CUSTOM_NAME,
                    Component.translatable("gui.styleoversubstance.visor_module", icon.getHoverName()));
            wheelEntries[module.wheelIndex()] = new InstalledCyberware(icon, CyberwareSlot.EYES, module.wheelIndex(), 0);
        }
        Map<CyberwareSlot, InstalledCyberware[]> wheelData = new EnumMap<>(CyberwareSlot.class);
        wheelData.putAll(installed);
        wheelData.put(CyberwareSlot.EYES, wheelEntries);
        return wheelData;
    }

    @WrapOperation(method = {"isEntryEnabled", "toggleSelected"}, at = @At(value = "INVOKE", target =
            "Lcom/perigrine3/createcybernetics/common/capabilities/PlayerCyberwareData;isEnabled(Lcom/perigrine3/createcybernetics/api/CyberwareSlot;I)Z"))
    private static boolean styleoversubstance$readToggle(PlayerCyberwareData data, CyberwareSlot slot, int index,
            Operation<Boolean> original) {
        return VisorModuleToggles.isVisorIndex(slot, index)
                ? VisorModuleToggles.isEnabled(Minecraft.getInstance().player, index) : original.call(data, slot, index);
    }

    @WrapOperation(method = "toggleSelected", at = @At(value = "INVOKE", target =
            "Lnet/neoforged/neoforge/network/PacketDistributor;sendToServer(Lnet/minecraft/network/protocol/common/custom/CustomPacketPayload;[Lnet/minecraft/network/protocol/common/custom/CustomPacketPayload;)V"))
    private static void styleoversubstance$sendVisorToggle(CustomPacketPayload payload, CustomPacketPayload[] more,
            Operation<Void> original) {
        if (payload instanceof ToggleCyberwarePayload toggle && CyberwareSlot.EYES.name().equals(toggle.slotName())
                && VisorModuleToggles.isVisorIndex(CyberwareSlot.EYES, toggle.index())) {
            boolean enabled = VisorModuleToggles.isEnabled(Minecraft.getInstance().player, toggle.index());
            PacketDistributor.sendToServer(new VisorModuleTogglePayload(toggle.index(), !enabled));
            return;
        }
        original.call(payload, more);
    }
}
