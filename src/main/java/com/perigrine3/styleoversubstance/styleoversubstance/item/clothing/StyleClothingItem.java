package com.perigrine3.styleoversubstance.styleoversubstance.item.clothing;

import com.perigrine3.styleoversubstance.styleoversubstance.api.GarmentData;
import com.perigrine3.styleoversubstance.styleoversubstance.api.IStyleClothingItem;
import com.perigrine3.styleoversubstance.styleoversubstance.api.StyleClothingColorHelper;
import net.minecraft.core.Holder;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import top.theillusivec4.curios.api.CuriosApi;
import top.theillusivec4.curios.api.event.CurioAttributeModifierEvent;
import top.theillusivec4.curios.api.type.inventory.IDynamicStackHandler;

import java.util.List;

public class StyleClothingItem extends Item implements IStyleClothingItem {
    private final String attributeSlot;
    private final int modSlots;
    private final List<WornModifier> wornModifiers;

    public StyleClothingItem(Properties properties) {
        this(properties, "");
    }

    public StyleClothingItem(Properties properties, String curiosSlot, WornModifier... wornModifiers) {
        this(properties, GarmentData.MODIFIER_SLOT_COUNT, curiosSlot, wornModifiers);
    }

    public StyleClothingItem(Properties properties, int modSlots) {
        this(properties, modSlots, "");
    }

    public StyleClothingItem(Properties properties, int modSlots, String curiosSlot, WornModifier... wornModifiers) {
        super(properties);
        if (modSlots < 0 || modSlots > GarmentData.MODIFIER_SLOT_COUNT) {
            throw new IllegalArgumentException("Clothing mod slots must be between 0 and 4");
        }
        this.modSlots = modSlots;
        this.attributeSlot = curiosSlot;
        this.wornModifiers = List.of(wornModifiers);
    }

    @Override
    public int getModSlots(ItemStack stack) {
        return modSlots;
    }

    public static void addWornModifiers(CurioAttributeModifierEvent event) {
        if (event.getItemStack().getItem() instanceof StyleClothingItem clothing
                && !event.getSlotContext().cosmetic()
                && clothing.attributeSlot.equals(event.getSlotContext().identifier())) {
            for (WornModifier modifier : clothing.wornModifiers) {
                event.addModifier(modifier.attribute(), modifier.modifier());
            }
        }
    }

    public record WornModifier(Holder<Attribute> attribute, AttributeModifier modifier) {}

    @Override
    public int getMaxStackSize(ItemStack stack) {
        if (GarmentData.hasPrimaryColor(stack) || GarmentData.hasSecondaryColor(stack)
                || StyleClothingColorHelper.hasAnyColor(stack)) {
            return 1;
        }
        return super.getMaxStackSize(stack);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack held = player.getItemInHand(hand);
        var inventory = CuriosApi.getCuriosInventory(player).orElse(null);
        if (inventory == null) return InteractionResultHolder.pass(held);

        EquipSlot swapSlot = null;
        for (var slots : inventory.getCurios().values()) {
            var stacks = slots.getStacks();
            var active = slots.getActiveStates();
            for (int index = 0; index < stacks.getSlots(); index++) {
                if (index >= active.size() || !active.get(index)
                        || !stacks.isItemValid(index, held)) continue;

                ItemStack equipped = stacks.getStackInSlot(index);
                if (equipped.isEmpty()) {
                    return equip(level, player, held, new EquipSlot(stacks, index));
                }
                if (held.getCount() == 1 && swapSlot == null
                        && stacks.extractItem(index, equipped.getCount(), true).getCount() == equipped.getCount()) {
                    swapSlot = new EquipSlot(stacks, index);
                }
            }
        }

        return swapSlot == null ? InteractionResultHolder.pass(held) : equip(level, player, held, swapSlot);
    }

    private static InteractionResultHolder<ItemStack> equip(Level level, Player player, ItemStack held, EquipSlot slot) {
        if (level.isClientSide()) return InteractionResultHolder.success(held);

        ItemStack displaced = slot.stacks().getStackInSlot(slot.index());
        slot.stacks().setStackInSlot(slot.index(), held.copyWithCount(1));
        level.playSound(null, player.blockPosition(), SoundEvents.ARMOR_EQUIP_GENERIC.value(),
                player.getSoundSource(), 1.0F, 1.0F);
        if (!displaced.isEmpty()) return InteractionResultHolder.consume(displaced);
        if (!player.isCreative()) held.shrink(1);
        return InteractionResultHolder.consume(held);
    }

    private record EquipSlot(IDynamicStackHandler stacks, int index) {}
}
