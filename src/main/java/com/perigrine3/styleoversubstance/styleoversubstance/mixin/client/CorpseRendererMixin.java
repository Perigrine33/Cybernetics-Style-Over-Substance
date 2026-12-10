package com.perigrine3.styleoversubstance.styleoversubstance.mixin.client;

import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.vertex.PoseStack;
import com.perigrine3.styleoversubstance.styleoversubstance.compat.cybernetics.ClothingSnapshot;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Coerce;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Pseudo
@Mixin(targets = "de.maxhenkel.corpse.entities.CorpseRenderer")
abstract class CorpseRendererMixin {
    // The superclass and skeleton calls precede the player render.
    @Inject(method = "render(Lde/maxhenkel/corpse/entities/CorpseEntity;FFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V",
            remap = false, at = @At(value = "INVOKE", ordinal = 2, target =
            "Lnet/minecraft/client/renderer/entity/EntityRenderer;render(Lnet/minecraft/world/entity/Entity;FFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V"))
    private void styleoversubstance$applyDeathClothing(@Coerce Object corpse, float yaw, float partialTick,
                                                      PoseStack pose, MultiBufferSource buffers, int light,
                                                      CallbackInfo callback, @Local AbstractClientPlayer visualPlayer) {
        visualPlayer.setData(ClothingSnapshot.SNAPSHOT, ((Entity) corpse).getData(ClothingSnapshot.SNAPSHOT));
    }
}
