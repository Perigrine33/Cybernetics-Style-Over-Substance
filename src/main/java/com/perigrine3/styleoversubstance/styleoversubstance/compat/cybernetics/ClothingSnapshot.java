package com.perigrine3.styleoversubstance.styleoversubstance.compat.cybernetics;

import com.perigrine3.styleoversubstance.styleoversubstance.Styleoversubstance;
import com.perigrine3.styleoversubstance.styleoversubstance.api.EquippedStyleItem;
import com.perigrine3.styleoversubstance.styleoversubstance.api.VisibleClothing;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

public final class ClothingSnapshot {
    private static final String KEY = Styleoversubstance.MODID + ":clothing";

    public static final DeferredRegister<AttachmentType<?>> ATTACHMENTS =
            DeferredRegister.create(NeoForgeRegistries.Keys.ATTACHMENT_TYPES, Styleoversubstance.MODID);
    public static final Supplier<AttachmentType<List<EquippedStyleItem>>> SNAPSHOT =
            ATTACHMENTS.register("clothing_snapshot",
                    () -> AttachmentType.builder(() -> List.<EquippedStyleItem>of()).build());

    private ClothingSnapshot() {}

    public static List<EquippedStyleItem> capture(LivingEntity entity) {
        return VisibleClothing.forEntity(entity).items().stream()
                .map(item -> new EquippedStyleItem(item.stack().copy(), item.slotIdentifier(), item.slotIndex()))
                .toList();
    }

    public static void write(CompoundTag tag, List<EquippedStyleItem> items, HolderLookup.Provider registries) {
        if (items.isEmpty()) {
            tag.remove(KEY);
            return;
        }

        ListTag clothing = new ListTag();
        for (EquippedStyleItem item : items) {
            CompoundTag entry = new CompoundTag();
            entry.put("stack", item.stack().save(registries));
            entry.putString("slot", item.slotIdentifier());
            entry.putInt("index", item.slotIndex());
            clothing.add(entry);
        }
        tag.put(KEY, clothing);
    }

    public static List<EquippedStyleItem> read(CompoundTag tag, HolderLookup.Provider registries) {
        List<EquippedStyleItem> clothing = new ArrayList<>();
        for (Tag value : tag.getList(KEY, Tag.TAG_COMPOUND)) {
            CompoundTag entry = (CompoundTag) value;
            ItemStack stack = ItemStack.parseOptional(registries, entry.getCompound("stack"));
            if (!stack.isEmpty()) {
                clothing.add(new EquippedStyleItem(stack, entry.getString("slot"), entry.getInt("index")));
            }
        }
        return List.copyOf(clothing);
    }
}
