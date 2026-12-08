package com.perigrine3.styleoversubstance.styleoversubstance.item.cyberware.skin;

import com.perigrine3.createcybernetics.api.CyberwareSlot;
import com.perigrine3.createcybernetics.api.ICyberwareItem;
import com.perigrine3.createcybernetics.common.capabilities.PlayerCyberwareData;
import com.perigrine3.styleoversubstance.styleoversubstance.item.ModItems;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;

import java.util.List;
import java.util.Set;

public class SkinWatchItem extends Item implements ICyberwareItem {
    private final int humanityCost;

    public SkinWatchItem(Properties props, int humanityCost) {
        super(props);
        this.humanityCost = humanityCost;
    }

    public static boolean hasDisplay(PlayerCyberwareData data) {
        return !getDisplayStack(data).isEmpty();
    }

    public static ItemStack getDisplayStack(PlayerCyberwareData data) {
        if (data == null) return ItemStack.EMPTY;

        var watch = data.getInstalledSpecificItem(ModItems.SKINUPGRADES_SKINWATCH.get(), CyberwareSlot.SKIN);
        if (watch == null) return ItemStack.EMPTY;

        boolean hasCompatibleSkin = data.hasSpecificItem(com.perigrine3.createcybernetics.item.ModItems.BODYPART_SKIN.get(), CyberwareSlot.SKIN)
                || data.hasSpecificItem(com.perigrine3.createcybernetics.item.ModItems.SKINUPGRADES_SYNTHSKIN.get(), CyberwareSlot.SKIN)
                || data.hasSpecificItem(ModItems.SKINUPGRADES_PLASTICCASING.get(), CyberwareSlot.SKIN)
                || data.hasSpecificItem(ModItems.SKINUPGRADES_CHEMSKIN.get(), CyberwareSlot.SKIN);
        return hasCompatibleSkin ? watch.getItem() : ItemStack.EMPTY;
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        if (Screen.hasShiftDown()) {
            tooltip.add(Component.translatable("tooltip.createcybernetics.humanity", humanityCost).withStyle(ChatFormatting.GOLD));
        }
    }

    @Override
    public int getHumanityCost() {
        return humanityCost;
    }

    @Override
    public Set<CyberwareSlot> getSupportedSlots() {
        return Set.of(CyberwareSlot.SKIN);
    }

    @Override
    public boolean replacesOrgan() {
        return false;
    }

    @Override
    public Set<CyberwareSlot> getReplacedOrgans() {
        return Set.of(CyberwareSlot.SKIN);
    }

    @Override
    public Set<Item> requiresCyberware(ItemStack installedStack, CyberwareSlot slot) {
        return Set.of(com.perigrine3.createcybernetics.item.ModItems.BODYPART_SKIN.get(),
                com.perigrine3.createcybernetics.item.ModItems.SKINUPGRADES_SYNTHSKIN.get(),
                ModItems.SKINUPGRADES_PLASTICCASING.get(),
                ModItems.SKINUPGRADES_CHEMSKIN.get());
    }

    @Override
    public void onInstalled(Player player) {
        // grant strength modifier
    }

    @Override
    public void onRemoved(Player player) {
        // remove strength modifier
    }

    @Override
    public void onTick(LivingEntity entity) {

    }
}
