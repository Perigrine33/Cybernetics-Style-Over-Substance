package com.perigrine3.styleoversubstance.styleoversubstance.mixin;

import com.perigrine3.createcybernetics.entity.custom.JackedInPlayerBodyEntity;
import com.perigrine3.styleoversubstance.styleoversubstance.api.EquippedStyleItem;
import com.perigrine3.styleoversubstance.styleoversubstance.compat.cybernetics.BodyClothing;
import com.perigrine3.styleoversubstance.styleoversubstance.compat.cybernetics.ClothingSnapshot;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.entity.IEntityWithComplexSpawn;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

@Mixin(JackedInPlayerBodyEntity.class)
abstract class JackedInPlayerBodyMixin implements BodyClothing, IEntityWithComplexSpawn {
    @Unique
    private List<EquippedStyleItem> styleoversubstance$clothing = List.of();

    @Inject(method = "initializeFromPlayer", at = @At("HEAD"), remap = false)
    private void styleoversubstance$captureClothing(ServerPlayer player, CallbackInfo ci) {
        styleoversubstance$clothing = ClothingSnapshot.capture(player);
    }

    @Override
    public List<EquippedStyleItem> styleoversubstance$getClothing() {
        return styleoversubstance$clothing;
    }

    @Inject(method = "addAdditionalSaveData", at = @At("TAIL"))
    private void styleoversubstance$saveClothing(CompoundTag tag, CallbackInfo ci) {
        styleoversubstance$writeClothing(tag);
    }

    @Inject(method = "readAdditionalSaveData", at = @At("TAIL"))
    private void styleoversubstance$loadClothing(CompoundTag tag, CallbackInfo ci) {
        styleoversubstance$readClothing(tag);
    }

    @Override
    public void writeSpawnData(RegistryFriendlyByteBuf buffer) {
        CompoundTag tag = new CompoundTag();
        styleoversubstance$writeClothing(tag);
        buffer.writeNbt(tag);
    }

    @Override
    public void readSpawnData(RegistryFriendlyByteBuf buffer) {
        CompoundTag tag = buffer.readNbt();
        styleoversubstance$readClothing(tag == null ? new CompoundTag() : tag);
    }

    @Unique
    private void styleoversubstance$writeClothing(CompoundTag tag) {
        var registries = ((JackedInPlayerBodyEntity) (Object) this).registryAccess();
        ClothingSnapshot.write(tag, styleoversubstance$clothing, registries);
    }

    @Unique
    private void styleoversubstance$readClothing(CompoundTag tag) {
        var registries = ((JackedInPlayerBodyEntity) (Object) this).registryAccess();
        styleoversubstance$clothing = ClothingSnapshot.read(tag, registries);
    }
}
