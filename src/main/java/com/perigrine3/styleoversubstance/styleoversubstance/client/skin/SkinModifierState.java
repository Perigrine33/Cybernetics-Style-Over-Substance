package com.perigrine3.styleoversubstance.styleoversubstance.client.skin;

import net.minecraft.world.entity.HumanoidArm;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;

public class SkinModifierState {
    private final List<SkinModifier> modifiers = new ArrayList<>();
    private final List<SkinHighlight> highlights = new ArrayList<>();

    private final List<SkinModifier> pantsModifiers = new ArrayList<>();
    private final List<SkinModifier> pantsCoveringModifiers = new ArrayList<>();
    private final List<SkinHighlight> jacketHighlights = new ArrayList<>();

    private final List<SkinModifier> jacketModifiers = new ArrayList<>();
    private final List<SkinModifier> necklaceModifiers = new ArrayList<>();
    private final List<SkinModifier> tieModifiers = new ArrayList<>();
    private SkinModifier vestTieMask;

    void addJacketModifier(SkinModifier modifier) {
        addPantsCoveringModifier(modifier);
        jacketModifiers.add(modifier);
    }

    void addNecklaceModifier(SkinModifier modifier) {
        addModifier(modifier);
        necklaceModifiers.add(modifier);
    }

    List<SkinModifier> getJacketModifiers() {
        return jacketModifiers;
    }

    boolean isNecklaceModifier(SkinModifier modifier) {
        return necklaceModifiers.contains(modifier);
    }

    void addTieModifier(SkinModifier modifier) {
        addNecklaceModifier(modifier);
        tieModifiers.add(modifier);
    }

    List<SkinModifier> getTieModifiers() {
        return tieModifiers;
    }

    void setVestTieMask(SkinModifier mask) {
        vestTieMask = mask;
    }

    SkinModifier getVestTieMask() {
        return vestTieMask;
    }

    void addPantsModifier(SkinModifier modifier) {
        addModifier(modifier);
        pantsModifiers.add(modifier);
    }

    void addPantsCoveringModifier(SkinModifier modifier) {
        addModifier(modifier);
        pantsCoveringModifiers.add(modifier);
    }

    void addJacketHighlight(SkinHighlight highlight) {
        addHighlight(highlight);
        jacketHighlights.add(highlight);
    }

    boolean isPantsModifier(SkinModifier modifier) {
        return pantsModifiers.contains(modifier);
    }

    List<SkinModifier> getPantsCoveringModifiers() {
        return pantsCoveringModifiers;
    }

    List<SkinHighlight> getJacketHighlights() {
        return jacketHighlights;
    }

    public void addModifier(SkinModifier modifier) {
        if (modifier != null) {
            modifiers.add(modifier);
        }
    }

    public boolean removeModifier(SkinModifier modifier) {
        if (modifier == null) return false;
        pantsModifiers.remove(modifier);
        jacketModifiers.remove(modifier);
        necklaceModifiers.remove(modifier);
        tieModifiers.remove(modifier);
        pantsCoveringModifiers.remove(modifier);
        return modifiers.remove(modifier);
    }

    public void clearModifiers() {
        modifiers.clear();
        pantsModifiers.clear();
        jacketModifiers.clear();
        necklaceModifiers.clear();
        tieModifiers.clear();
        vestTieMask = null;
        pantsCoveringModifiers.clear();
        clearHighlights();
    }

    public boolean hasModifiers() {
        return !modifiers.isEmpty();
    }

    public List<SkinModifier> getModifiers() {
        return modifiers;
    }

    public boolean shouldHideVanillaLayers() {
        return !getHideMask().isEmpty();
    }

    public boolean hidesVanillaSleeve(HumanoidArm arm) {
        return getHideMask().contains(arm == HumanoidArm.RIGHT
                ? SkinModifier.HideVanilla.RIGHT_SLEEVE : SkinModifier.HideVanilla.LEFT_SLEEVE);
    }

    public EnumSet<SkinModifier.HideVanilla> getHideMask() {
        EnumSet<SkinModifier.HideVanilla> mask = EnumSet.noneOf(SkinModifier.HideVanilla.class);

        for (SkinModifier modifier : modifiers) {
            if (modifier == null) continue;
            mask.addAll(modifier.getHideMask());
        }

        return mask;
    }

    public void addHighlight(SkinHighlight highlight) {
        if (highlight != null) {
            highlights.add(highlight);
        }
    }

    public void clearHighlights() {
        highlights.clear();
        jacketHighlights.clear();
    }

    public boolean hasHighlights() {
        return !highlights.isEmpty();
    }

    public List<SkinHighlight> getHighlights() {
        return highlights;
    }
}
