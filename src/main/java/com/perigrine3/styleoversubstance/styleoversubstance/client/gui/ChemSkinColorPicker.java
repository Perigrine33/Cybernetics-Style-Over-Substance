package com.perigrine3.styleoversubstance.styleoversubstance.client.gui;

import com.perigrine3.createcybernetics.client.gui.CyberspaceColorConfigScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public interface ChemSkinColorPicker {
    Component TITLE = Component.translatable("gui.styleoversubstance.chemskin.title");

    static Screen create(Screen parent) {
        Screen picker = new CyberspaceColorConfigScreen(parent);
        ((ChemSkinColorPicker) picker).styleoversubstance$useChemSkin();
        return picker;
    }

    void styleoversubstance$useChemSkin();
}
