package com.perigrine3.styleoversubstance.styleoversubstance.mixin.client;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.sugar.Share;
import com.llamalad7.mixinextras.sugar.ref.LocalRef;
import com.perigrine3.createcybernetics.client.skin.SkinLayerHandler;
import com.perigrine3.createcybernetics.client.skin.SkinModifier;
import com.perigrine3.styleoversubstance.styleoversubstance.client.skin.ClothingPixelMask;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.resources.PlayerSkin;
import net.minecraft.resources.ResourceLocation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.util.BitSet;

@Mixin(value = SkinLayerHandler.class, remap = false)
public abstract class CyberneticsSkinLayerMixin {
    @WrapOperation(method = "render", at = @At(value = "INVOKE", target =
            "Lcom/perigrine3/createcybernetics/client/skin/SkinModifier;getTexture(Lnet/minecraft/client/resources/PlayerSkin$Model;)Lnet/minecraft/resources/ResourceLocation;"))
    private ResourceLocation styleoversubstance$maskCyberware(SkinModifier modifier, PlayerSkin.Model model,
                                                               Operation<ResourceLocation> original,
                                                               @Local(argsOnly = true) AbstractClientPlayer player,
                                                               @Share("clothingCoverage") LocalRef<BitSet> coverage) {
        if (coverage.get() == null) coverage.set(ClothingPixelMask.forPlayer(player, model));
        return ClothingPixelMask.apply(original.call(modifier, model), coverage.get());
    }
}
