package com.perigrine3.styleoversubstance.styleoversubstance.api;

import com.perigrine3.styleoversubstance.styleoversubstance.compat.cybernetics.BodyClothing;
import com.perigrine3.styleoversubstance.styleoversubstance.compat.cybernetics.ClothingSnapshot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import top.theillusivec4.curios.api.CuriosApi;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public final class VisibleClothing {
    private final List<EquippedStyleItem> items;

    private VisibleClothing(List<EquippedStyleItem> items) {
        this.items = items;
    }

    public static VisibleClothing forEntity(LivingEntity entity) {
        if (entity.level().isClientSide() && entity.hasData(ClothingSnapshot.SNAPSHOT)) {
            return new VisibleClothing(entity.getData(ClothingSnapshot.SNAPSHOT));
        }
        if (entity instanceof BodyClothing body) {
            return new VisibleClothing(body.styleoversubstance$getClothing());
        }

        List<EquippedStyleItem> clothing = new ArrayList<>();
        CuriosApi.getCuriosInventory(StyleClothingApi.resolveVisualEntity(entity)).ifPresent(inventory ->
                inventory.getCurios().forEach((identifier, handler) -> {
                    var equipped = handler.getStacks();
                    var cosmetics = handler.getCosmeticStacks();
                    var renders = handler.getRenders();
                    for (int index = 0; index < equipped.getSlots(); index++) {
                        // Curios uses a cosmetic stack in place of the paired equipment stack.
                        ItemStack stack = cosmetics.getStackInSlot(index);
                        if (stack.isEmpty() && index < renders.size() && renders.get(index)) {
                            stack = equipped.getStackInSlot(index);
                        }
                        if (GarmentData.isGarment(stack)) {
                            clothing.add(new EquippedStyleItem(stack, identifier, index));
                        }
                    }
                }));
        return new VisibleClothing(List.copyOf(clothing));
    }

    public List<EquippedStyleItem> items() {
        return items;
    }

    public List<EquippedStyleItem> findAll(Item item) {
        return items.stream().filter(entry -> entry.stack().is(item)).toList();
    }

    public ItemStack get(Item item, String preferredSlot) {
        return get(stack -> stack.is(item), preferredSlot);
    }

    public ItemStack get(Predicate<ItemStack> predicate, String preferredSlot) {
        ItemStack fallback = ItemStack.EMPTY;
        for (EquippedStyleItem entry : items) {
            if (!predicate.test(entry.stack())) continue;
            if (entry.slotIdentifier().equals(preferredSlot)) return entry.stack();
            if (fallback.isEmpty()) fallback = entry.stack();
        }
        return fallback;
    }

    public boolean has(Item item, String preferredSlot) {
        return !get(item, preferredSlot).isEmpty();
    }
}
