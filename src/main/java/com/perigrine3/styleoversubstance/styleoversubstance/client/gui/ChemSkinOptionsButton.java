package com.perigrine3.styleoversubstance.styleoversubstance.client.gui;

import com.perigrine3.createcybernetics.client.gui.CCIconButton;
import com.perigrine3.styleoversubstance.styleoversubstance.Styleoversubstance;
import com.perigrine3.styleoversubstance.styleoversubstance.item.ModItems;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractButton;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.narration.NarratedElementType;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.options.OptionsScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ScreenEvent;

import java.util.Comparator;

@EventBusSubscriber(modid = Styleoversubstance.MODID, value = Dist.CLIENT)
public final class ChemSkinOptionsButton extends AbstractButton {
    private static final Component LABEL = ChemSkinColorPicker.TITLE;
    private final Screen parent;
    private final ItemStack icon = new ItemStack(ModItems.SKINUPGRADES_CHEMSKIN.get());

    private ChemSkinOptionsButton(Screen parent, int x, int y) {
        super(x, y, 20, 20, Component.empty());
        this.parent = parent;
        setTooltip(Tooltip.create(LABEL));
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void addToOptions(ScreenEvent.Init.Post event) {
        if (!(event.getScreen() instanceof OptionsScreen options) || Minecraft.getInstance().player == null) return;
        var listeners = event.getListenersList();
        if (listeners.stream().anyMatch(ChemSkinOptionsButton.class::isInstance)) return;
        var anchor = listeners.stream().filter(CCIconButton.class::isInstance).map(CCIconButton.class::cast)
                .filter(button -> "createcybernetics_pause_buttons".equals(button.cc$getMarkerId()))
                .min(Comparator.comparingInt(CCIconButton::getX)).orElse(null);
        if (anchor == null) return;

        int x = anchor.getX() - 24;
        int y = anchor.getY();
        if (x < 4) {
            x = Math.max(4, anchor.getX());
            y -= 24;
        }
        event.addListener(new ChemSkinOptionsButton(options, x, y));
    }

    @Override
    public void onPress() {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.player != null) minecraft.setScreen(ChemSkinColorPicker.create(parent));
    }

    @Override
    protected void renderWidget(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        super.renderWidget(graphics, mouseX, mouseY, partialTick);
        graphics.renderItem(icon, getX() + 2, getY() + 2);
    }

    @Override
    protected void updateWidgetNarration(NarrationElementOutput narration) {
        narration.add(NarratedElementType.TITLE, LABEL);
    }
}
