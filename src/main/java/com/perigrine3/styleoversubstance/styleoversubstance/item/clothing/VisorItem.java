package com.perigrine3.styleoversubstance.styleoversubstance.item.clothing;

import com.perigrine3.styleoversubstance.styleoversubstance.api.GarmentData;
import com.perigrine3.styleoversubstance.styleoversubstance.component.ModDataComponents;
import com.perigrine3.styleoversubstance.styleoversubstance.gui.menu.VisorMenu;
import com.perigrine3.styleoversubstance.styleoversubstance.gui.menu.VisorMenu.Layout;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;

import java.util.List;

public final class VisorItem extends StyleClothingItem {
    private final Layout layout;

    public VisorItem(Properties properties, Layout layout, WornModifier... modifiers) {
        this(properties, GarmentData.MODIFIER_SLOT_COUNT, layout, modifiers);
    }

    public VisorItem(Properties properties, int modSlots, Layout layout, WornModifier... modifiers) {
        super(properties, modSlots, layout.equipmentSlot(), modifiers);
        this.layout = layout;
    }

    public Layout layout() {
        return layout;
    }

    public int moduleSlots() {
        return layout.moduleSlots();
    }

    @Override
    public int getMaxStackSize(ItemStack stack) {
        return stack.has(ModDataComponents.VISOR_MODULES.get()) ? 1 : super.getMaxStackSize(stack);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        if (!player.isShiftKeyDown()) return super.use(level, player, hand);

        ItemStack stack = player.getItemInHand(hand);
        if (stack.getCount() != 1) return InteractionResultHolder.fail(stack);
        if (player instanceof ServerPlayer serverPlayer) {
            int slot = hand == InteractionHand.MAIN_HAND ? player.getInventory().selected : Inventory.SLOT_OFFHAND;
            serverPlayer.openMenu(new SimpleMenuProvider(
                    (id, inventory, owner) -> new VisorMenu(id, inventory, slot, layout),
                    stack.getHoverName()), buffer -> buffer.writeVarInt(slot));
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide);
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        super.appendHoverText(stack, context, tooltip, flag);
        tooltip.add(Component.translatable("tooltip.styleoversubstance.visor.open_modules"));
    }
}
