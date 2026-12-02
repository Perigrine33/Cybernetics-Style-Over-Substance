package com.perigrine3.styleoversubstance.styleoversubstance.mixin.client;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.perigrine3.createcybernetics.client.CyberspaceColorConfigClient;
import com.perigrine3.createcybernetics.client.gui.CyberspaceColorConfigScreen;
import com.perigrine3.styleoversubstance.styleoversubstance.client.gui.ChemSkinColorPicker;
import com.perigrine3.styleoversubstance.styleoversubstance.network.ChemSkinColor;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.Component;
import net.neoforged.neoforge.network.PacketDistributor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

import java.util.UUID;

@Mixin(value = CyberspaceColorConfigScreen.class, remap = false)
public abstract class CyberspaceColorConfigScreenMixin implements ChemSkinColorPicker {
    @Unique
    private boolean styleoversubstance$chemSkin;

    @Override
    public void styleoversubstance$useChemSkin() {
        styleoversubstance$chemSkin = true;
    }

    @WrapOperation(method = "init", at = @At(value = "INVOKE", target =
            "Lcom/perigrine3/createcybernetics/client/CyberspaceColorConfigClient;getLocalColor(Ljava/util/UUID;)I"))
    private int styleoversubstance$loadColor(UUID playerId, Operation<Integer> original) {
        if (!styleoversubstance$chemSkin) return original.call(playerId);
        LocalPlayer player = Minecraft.getInstance().player;
        return 0xFF000000 | (player == null ? ChemSkinColor.DEFAULT : ChemSkinColor.get(player));
    }

    @WrapOperation(method = "save", at = @At(value = "INVOKE", target =
            "Lcom/perigrine3/createcybernetics/client/CyberspaceColorConfigClient;saveAndSync(Lnet/minecraft/client/player/LocalPlayer;I)V"))
    private void styleoversubstance$saveColor(LocalPlayer player, int color, Operation<Void> original) {
        if (styleoversubstance$chemSkin) {
            ChemSkinColor.set(player, color);
            PacketDistributor.sendToServer(new ChemSkinColor.SetColor(color));
        } else {
            original.call(player, color);
        }
    }

    @ModifyConstant(method = "reset", constant = @Constant(intValue = CyberspaceColorConfigClient.DEFAULT_COLOR))
    private int styleoversubstance$resetColor(int color) {
        return styleoversubstance$chemSkin ? 0xFF000000 | ChemSkinColor.DEFAULT : color;
    }

    @ModifyArg(method = "render", at = @At(value = "INVOKE", target =
            "Lnet/minecraft/client/gui/GuiGraphics;drawCenteredString(Lnet/minecraft/client/gui/Font;Lnet/minecraft/network/chat/Component;III)V"), index = 1)
    private Component styleoversubstance$pickerTitle(Component title) {
        return styleoversubstance$chemSkin ? ChemSkinColorPicker.TITLE : title;
    }
}
