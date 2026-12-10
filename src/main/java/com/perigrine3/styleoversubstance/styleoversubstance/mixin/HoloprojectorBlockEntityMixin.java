package com.perigrine3.styleoversubstance.styleoversubstance.mixin;

import com.perigrine3.createcybernetics.block.entity.HoloprojectorBlockEntity;
import com.perigrine3.styleoversubstance.styleoversubstance.api.EquippedStyleItem;
import com.perigrine3.styleoversubstance.styleoversubstance.compat.cybernetics.BodyClothing;
import com.perigrine3.styleoversubstance.styleoversubstance.compat.cybernetics.ClothingSnapshot;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

@Mixin(HoloprojectorBlockEntity.class)
abstract class HoloprojectorBlockEntityMixin implements BodyClothing {
    @Unique
    private List<EquippedStyleItem> styleoversubstance$clothing = List.of();

    @Inject(method = "setProjectedPlayerFrom", at = @At("HEAD"), remap = false)
    private void styleoversubstance$captureClothing(ServerPlayer player, CallbackInfo callback) {
        styleoversubstance$clothing = player == null ? List.of() : ClothingSnapshot.capture(player);
    }

    @Inject(method = {"clearProjection", "setProjectedItem", "setProjectedEntity", "setProjectedPlayer"},
            at = @At(value = "INVOKE", target =
                    "Lcom/perigrine3/createcybernetics/block/entity/HoloprojectorBlockEntity;setChangedAndSync()V"),
            remap = false)
    private void styleoversubstance$clearClothing(CallbackInfo callback) {
        styleoversubstance$clothing = List.of();
    }

    @Inject(method = "saveAdditional", at = @At("TAIL"))
    private void styleoversubstance$saveClothing(CompoundTag tag, HolderLookup.Provider registries, CallbackInfo callback) {
        ClothingSnapshot.write(tag, styleoversubstance$clothing, registries);
    }

    @Inject(method = "loadAdditional", at = @At("TAIL"))
    private void styleoversubstance$loadClothing(CompoundTag tag, HolderLookup.Provider registries, CallbackInfo callback) {
        styleoversubstance$clothing = ClothingSnapshot.read(tag, registries);
    }

    @Override
    public List<EquippedStyleItem> styleoversubstance$getClothing() {
        return styleoversubstance$clothing;
    }
}
