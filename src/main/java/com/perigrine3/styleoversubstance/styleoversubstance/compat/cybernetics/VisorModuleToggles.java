package com.perigrine3.styleoversubstance.styleoversubstance.compat.cybernetics;

import com.perigrine3.createcybernetics.api.CyberwareSlot;
import com.perigrine3.createcybernetics.item.ModItems;
import com.perigrine3.createcybernetics.util.ModTags;
import com.perigrine3.styleoversubstance.styleoversubstance.component.ModDataComponents;
import com.perigrine3.styleoversubstance.styleoversubstance.gui.menu.VisorMenu.Layout;
import com.perigrine3.styleoversubstance.styleoversubstance.item.clothing.VisorItem;
import net.minecraft.core.NonNullList;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemContainerContents;
import top.theillusivec4.curios.api.CuriosApi;
import top.theillusivec4.curios.api.type.inventory.ICurioStacksHandler;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public final class VisorModuleToggles {
    private static final int MODULE_SLOTS_PER_VISOR = Layout.NETRUNNER_HELM.moduleSlots();
    private static final List<String> EQUIPMENT_SLOTS = List.of("head", "face");

    private VisorModuleToggles() {}

    public record Module(int wheelIndex, ItemStack stack) {}

    public static boolean isVisorIndex(CyberwareSlot slot, int index) {
        return slot == CyberwareSlot.EYES && index >= CyberwareSlot.EYES.size;
    }

    private static ICurioStacksHandler visorSlots(Player player, String slot) {
        if (player == null) return null;
        return CuriosApi.getCuriosInventory(player).map(inventory -> inventory.getCurios().get(slot)).orElse(null);
    }

    public static List<Module> mountedModules(Player player) {
        List<Module> modules = new ArrayList<>();
        for (int group = 0; group < EQUIPMENT_SLOTS.size(); group++) {
            String slot = EQUIPMENT_SLOTS.get(group);
            var handler = visorSlots(player, slot);
            if (handler != null) addMountedModules(modules, handler, slot, group);
        }
        modules.sort(Comparator.comparingInt(Module::wheelIndex));
        return modules;
    }

    private static void addMountedModules(List<Module> modules, ICurioStacksHandler handler, String slot, int group) {
        var stacks = handler.getStacks();
        var active = handler.getActiveStates();
        for (int visorSlot = 0; visorSlot < stacks.getSlots(); visorSlot++) {
            if (visorSlot >= active.size() || !active.get(visorSlot)) continue;
            ItemStack visor = stacks.getStackInSlot(visorSlot);
            if (!(visor.getItem() instanceof VisorItem item) || !item.layout().equipmentSlot().equals(slot)) continue;
            var contents = contents(visor, item);
            for (int index = 0; index < contents.size(); index++) {
                ItemStack module = contents.get(index);
                if (supportsToggle(module)) {
                    int visorIndex = visorSlot * EQUIPMENT_SLOTS.size() + group;
                    modules.add(new Module(CyberwareSlot.EYES.size + visorIndex * MODULE_SLOTS_PER_VISOR + index, module));
                }
            }
        }
    }

    public static boolean isEnabled(Player player, int wheelIndex) {
        return mountedModules(player).stream()
                .anyMatch(module -> module.wheelIndex() == wheelIndex && isEnabled(module.stack()));
    }

    public static boolean hasActiveModule(Player player, Item moduleItem) {
        return mountedModules(player).stream()
                .anyMatch(module -> module.stack().is(moduleItem) && isEnabled(module.stack()));
    }

    public static void setEnabled(Player player, int wheelIndex, boolean enabled) {
        if (!isVisorIndex(CyberwareSlot.EYES, wheelIndex)) return;
        int offset = wheelIndex - CyberwareSlot.EYES.size;
        int visorIndex = offset / MODULE_SLOTS_PER_VISOR;
        String slot = EQUIPMENT_SLOTS.get(visorIndex % EQUIPMENT_SLOTS.size());
        var handler = visorSlots(player, slot);
        if (handler == null) return;

        int visorSlot = visorIndex / EQUIPMENT_SLOTS.size();
        int moduleSlot = offset % MODULE_SLOTS_PER_VISOR;
        var stacks = handler.getStacks();
        var active = handler.getActiveStates();
        if (visorSlot >= stacks.getSlots() || visorSlot >= active.size() || !active.get(visorSlot)) return;
        ItemStack visor = stacks.getStackInSlot(visorSlot);
        if (!(visor.getItem() instanceof VisorItem item) || !item.layout().equipmentSlot().equals(slot)
                || moduleSlot >= item.moduleSlots()) return;

        var contents = contents(visor, item);
        ItemStack module = contents.get(moduleSlot);
        if (!supportsToggle(module) || isEnabled(module) == enabled) return;

        if (enabled) module.set(ModDataComponents.VISOR_MODULE_ENABLED.get(), true);
        else module.remove(ModDataComponents.VISOR_MODULE_ENABLED.get());
        ItemStack updatedVisor = visor.copy();
        updatedVisor.set(ModDataComponents.VISOR_MODULES.get(), ItemContainerContents.fromItems(contents));
        stacks.setStackInSlot(visorSlot, updatedVisor);
    }

    private static NonNullList<ItemStack> contents(ItemStack visor, VisorItem item) {
        NonNullList<ItemStack> contents = NonNullList.withSize(item.moduleSlots(), ItemStack.EMPTY);
        visor.getOrDefault(ModDataComponents.VISOR_MODULES.get(), ItemContainerContents.EMPTY).copyInto(contents);
        return contents;
    }

    private static boolean supportsToggle(ItemStack stack) {
        return VisorHudAccess.isEyeModule(stack) && stack.is(ModTags.Items.TOGGLEABLE_CYBERWARE)
                && (stack.is(ModItems.EYEUPGRADES_ZOOM.get()) || stack.is(ModItems.EYEUPGRADES_NIGHTVISION.get()));
    }

    private static boolean isEnabled(ItemStack stack) {
        return stack.getOrDefault(ModDataComponents.VISOR_MODULE_ENABLED.get(), false);
    }
}
