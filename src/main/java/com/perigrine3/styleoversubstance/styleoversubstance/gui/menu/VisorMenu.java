package com.perigrine3.styleoversubstance.styleoversubstance.gui.menu;

import com.perigrine3.styleoversubstance.styleoversubstance.compat.cybernetics.VisorHudAccess;
import com.perigrine3.styleoversubstance.styleoversubstance.component.ModDataComponents;
import com.perigrine3.styleoversubstance.styleoversubstance.gui.ModMenuTypes;
import com.perigrine3.styleoversubstance.styleoversubstance.item.clothing.VisorItem;
import net.minecraft.core.NonNullList;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemContainerContents;

public final class VisorMenu extends AbstractContainerMenu {
    public enum Layout {
        VISOR_GLASSES(1, 84, "visor_glasses"),
        MONOVISOR(2, 75, "monovisor"),
        NETRUNNER_HELM(4, 57, "netrunner_helm");

        private final int moduleSlots;
        private final int firstSlotX;
        private final String textureName;

        Layout(int moduleSlots, int firstSlotX, String textureName) {
            this.moduleSlots = moduleSlots;
            this.firstSlotX = firstSlotX;
            this.textureName = textureName;
        }

        public int moduleSlots() {
            return moduleSlots;
        }

        public String equipmentSlot() {
            return this == NETRUNNER_HELM ? "head" : "face";
        }

        private MenuType<VisorMenu> menuType() {
            return switch (this) {
                case VISOR_GLASSES -> ModMenuTypes.VISOR_GLASSES.get();
                case MONOVISOR -> ModMenuTypes.MONOVISOR.get();
                case NETRUNNER_HELM -> ModMenuTypes.NETRUNNER_HELM.get();
            };
        }
    }

    private final Inventory inventory;
    private final int visorSlot;
    private final ItemStack visor;
    private final int moduleSlots;
    private final Layout layout;

    public VisorMenu(int id, Inventory inventory, int visorSlot, Layout layout) {
        super(layout.menuType(), id);
        this.inventory = inventory;
        this.visorSlot = visorSlot;
        this.visor = inventory.getItem(visorSlot);
        this.layout = layout;
        this.moduleSlots = layout.moduleSlots();

        SimpleContainer modules = new SimpleContainer(moduleSlots);
        NonNullList<ItemStack> initial = NonNullList.withSize(moduleSlots, ItemStack.EMPTY);
        visor.getOrDefault(ModDataComponents.VISOR_MODULES.get(), ItemContainerContents.EMPTY).copyInto(initial);
        for (int index = 0; index < moduleSlots; index++) {
            modules.setItem(index, initial.get(index));
            addSlot(new Slot(modules, index, layout.firstSlotX + 18 * index, 6) {
                @Override
                public boolean mayPlace(ItemStack stack) {
                    return VisorHudAccess.isEyeModule(stack);
                }

                @Override
                public int getMaxStackSize() {
                    return 1;
                }
            });
        }
        if (!inventory.player.level().isClientSide) {
            modules.addListener(container -> {
                if (!stillValid(inventory.player)) return;
                NonNullList<ItemStack> contents = NonNullList.withSize(moduleSlots, ItemStack.EMPTY);
                for (int index = 0; index < moduleSlots; index++) contents.set(index, container.getItem(index).copy());
                if (container.isEmpty()) visor.remove(ModDataComponents.VISOR_MODULES.get());
                else visor.set(ModDataComponents.VISOR_MODULES.get(), ItemContainerContents.fromItems(contents));
                inventory.setChanged();
            });
        }

        for (int row = 0; row < 3; row++) {
            for (int column = 0; column < 9; column++) {
                addPlayerSlot(9 + row * 9 + column, 12 + column * 18, 41 + row * 18);
            }
        }
        for (int column = 0; column < 9; column++) addPlayerSlot(column, 12 + column * 18, 99);
    }

    public String texturePath() {
        return "textures/gui/" + layout.textureName + "_gui.png";
    }

    private void addPlayerSlot(int index, int x, int y) {
        addSlot(new Slot(inventory, index, x, y) {
            @Override
            public boolean mayPickup(Player player) {
                return index != visorSlot;
            }

            @Override
            public boolean mayPlace(ItemStack stack) {
                return index != visorSlot;
            }
        });
    }

    @Override
    public void clicked(int slot, int button, ClickType type, Player player) {
        if (type == ClickType.SWAP && button == visorSlot) return;
        super.clicked(slot, button, type, player);
    }

    @Override
    public boolean stillValid(Player player) {
        ItemStack current = inventory.getItem(visorSlot);
        return (player.level().isClientSide || current == visor) && current.getCount() == 1
                && current.getItem() instanceof VisorItem item && item.layout() == layout;
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        Slot slot = slots.get(index);
        if (!slot.hasItem() || !slot.mayPickup(player)) return ItemStack.EMPTY;
        ItemStack stack = slot.getItem();
        ItemStack original = stack.copy();
        boolean moved = index < moduleSlots
                ? moveItemStackTo(stack, moduleSlots, slots.size(), true)
                : moveItemStackTo(stack, 0, moduleSlots, false);
        if (!moved) return ItemStack.EMPTY;
        if (stack.isEmpty()) slot.setByPlayer(ItemStack.EMPTY);
        else slot.setChanged();
        slot.onTake(player, stack);
        return original;
    }
}
