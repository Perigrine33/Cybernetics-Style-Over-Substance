package com.perigrine3.styleoversubstance.styleoversubstance.compat.cybernetics;

import com.perigrine3.createcybernetics.item.ModItems;
import com.perigrine3.createcybernetics.item.cyberware.eyes.CybereyeItem;
import com.perigrine3.createcybernetics.item.cyberware.eyes.MultiopticsItem;
import com.perigrine3.createcybernetics.util.ModTags;
import com.perigrine3.styleoversubstance.styleoversubstance.api.StyleClothingApi;
import com.perigrine3.styleoversubstance.styleoversubstance.component.ModDataComponents;
import com.perigrine3.styleoversubstance.styleoversubstance.item.clothing.VisorItem;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemContainerContents;

public final class VisorHudAccess {
    private VisorHudAccess() {}

    public static boolean isEyeModule(ItemStack stack) {
        return stack.is(ModTags.Items.EYE_UPGRADES) && !stack.is(ModTags.Items.EYE_ITEMS)
                && !(stack.getItem() instanceof CybereyeItem) && !(stack.getItem() instanceof MultiopticsItem)
                && !stack.is(ModItems.EYEUPGRADES_MONOVISION.get())
                && !stack.is(ModItems.EYEUPGRADES_HUDJACK.get());
    }

    public static boolean hasVisor(Player player) {
        return hasVisor(player, null);
    }

    public static boolean hasNightVision(Player player) {
        return StyleClothingApi.hasEquippedInSlot(player, "head", stack ->
                stack.is(com.perigrine3.styleoversubstance.styleoversubstance.item.ModItems.MAXTAC_HELMET.get())
                        || stack.is(com.perigrine3.styleoversubstance.styleoversubstance.item.ModItems.TRAUMA_TEAM_HELMET.get()))
                || VisorModuleToggles.hasActiveModule(player, ModItems.EYEUPGRADES_NIGHTVISION.get());
    }

    public static boolean hasModule(Player player, Item module) {
        return hasVisor(player, module);
    }

    private static boolean hasVisor(Player player, Item module) {
        return StyleClothingApi.findAll(player, stack -> stack.getItem() instanceof VisorItem
                        && (module == null || stack.getOrDefault(ModDataComponents.VISOR_MODULES.get(), ItemContainerContents.EMPTY)
                        .nonEmptyStream().anyMatch(installed -> installed.is(module) && isEyeModule(installed))))
                .stream().anyMatch(equipped -> ((VisorItem) equipped.stack().getItem())
                        .layout().equipmentSlot().equals(equipped.slotIdentifier()));
    }
}
