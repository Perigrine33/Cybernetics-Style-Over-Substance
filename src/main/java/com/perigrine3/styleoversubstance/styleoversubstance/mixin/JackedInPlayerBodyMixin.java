package com.perigrine3.styleoversubstance.styleoversubstance.mixin;

import com.perigrine3.createcybernetics.entity.custom.JackedInPlayerBodyEntity;
import com.perigrine3.styleoversubstance.styleoversubstance.api.EquippedStyleItem;
import com.perigrine3.styleoversubstance.styleoversubstance.api.GarmentData;
import com.perigrine3.styleoversubstance.styleoversubstance.api.StyleClothingApi;
import com.perigrine3.styleoversubstance.styleoversubstance.compat.cybernetics.BodyClothing;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.entity.IEntityWithComplexSpawn;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.ArrayList;
import java.util.List;

@Mixin(JackedInPlayerBodyEntity.class)
abstract class JackedInPlayerBodyMixin implements BodyClothing, IEntityWithComplexSpawn {
    @Unique
    private static final String STYLEOVERSUBSTANCE_CLOTHING = "styleoversubstance:clothing";

    @Unique
    private List<EquippedStyleItem> styleoversubstance$clothing = List.of();

    @Inject(method = "initializeFromPlayer", at = @At("HEAD"), remap = false)
    private void styleoversubstance$captureClothing(ServerPlayer player, CallbackInfo ci) {
        styleoversubstance$clothing = StyleClothingApi.findAll(player, GarmentData::isGarment).stream()
                .map(item -> new EquippedStyleItem(item.stack().copy(), item.slotIdentifier(), item.slotIndex()))
                .toList();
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
        if (styleoversubstance$clothing.isEmpty()) return;

        var registries = ((JackedInPlayerBodyEntity) (Object) this).registryAccess();
        ListTag clothing = new ListTag();
        for (EquippedStyleItem item : styleoversubstance$clothing) {
            CompoundTag entry = new CompoundTag();
            entry.put("stack", item.stack().save(registries));
            entry.putString("slot", item.slotIdentifier());
            entry.putInt("index", item.slotIndex());
            clothing.add(entry);
        }
        tag.put(STYLEOVERSUBSTANCE_CLOTHING, clothing);
    }

    @Unique
    private void styleoversubstance$readClothing(CompoundTag tag) {
        var registries = ((JackedInPlayerBodyEntity) (Object) this).registryAccess();
        List<EquippedStyleItem> clothing = new ArrayList<>();
        for (Tag entryTag : tag.getList(STYLEOVERSUBSTANCE_CLOTHING, Tag.TAG_COMPOUND)) {
            CompoundTag entry = (CompoundTag) entryTag;
            ItemStack stack = ItemStack.parseOptional(registries, entry.getCompound("stack"));
            if (!stack.isEmpty()) {
                clothing.add(new EquippedStyleItem(stack, entry.getString("slot"), entry.getInt("index")));
            }
        }
        styleoversubstance$clothing = List.copyOf(clothing);
    }
}
