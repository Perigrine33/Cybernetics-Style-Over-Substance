package com.perigrine3.styleoversubstance.styleoversubstance.mixin.client;

import com.llamalad7.mixinextras.sugar.Local;
import com.perigrine3.createcybernetics.block.entity.HoloprojectorBlockEntity;
import com.perigrine3.createcybernetics.block.entity.HoloprojectorBlockEntityRenderer;
import com.perigrine3.styleoversubstance.styleoversubstance.compat.cybernetics.BodyClothing;
import com.perigrine3.styleoversubstance.styleoversubstance.compat.cybernetics.ClothingSnapshot;
import net.minecraft.client.player.RemotePlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(HoloprojectorBlockEntityRenderer.class)
abstract class HoloprojectorRendererMixin {
    @Inject(method = "renderPlayer", remap = false, at = @At(value = "INVOKE", target =
            "Lcom/perigrine3/createcybernetics/block/entity/HoloprojectorBlockEntityRenderer;forceOuterLayersOn(Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/entity/player/Player;)V"))
    private void styleoversubstance$applyProjectedClothing(CallbackInfo callback,
                                                           @Local(argsOnly = true) HoloprojectorBlockEntity projector,
                                                           @Local RemotePlayer hologram) {
        hologram.setData(ClothingSnapshot.SNAPSHOT, ((BodyClothing) projector).styleoversubstance$getClothing());
    }
}
