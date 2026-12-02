package com.perigrine3.styleoversubstance.styleoversubstance.item;

import com.perigrine3.createcybernetics.common.attributes.ModAttributes;
import com.perigrine3.styleoversubstance.styleoversubstance.Styleoversubstance;
import com.perigrine3.styleoversubstance.styleoversubstance.item.clothing.DatapackClothingItem;
import com.perigrine3.styleoversubstance.styleoversubstance.item.clothing.StyleClothingItem;
import com.perigrine3.styleoversubstance.styleoversubstance.item.cyberware.skin.ChemSkinItem;
import com.perigrine3.styleoversubstance.styleoversubstance.item.cyberware.skin.PlasticCasingItem;
import com.perigrine3.styleoversubstance.styleoversubstance.item.cyberware.skin.SkinWatchItem;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.*;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.List;
import java.util.function.Supplier;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Styleoversubstance.MODID);
    public static final DeferredItem<Item> CUSTOM_CLOTHING = ITEMS.register("custom_clothing",
            () -> new DatapackClothingItem(new Item.Properties()));


//BASIC ITEMS & COMPONENTS
    //FABRICS
    public static final DeferredItem<Item> BASIC_FABRIC = ITEMS.register("basic_fabric",
            () -> new Item(new Item.Properties()) {
                @Override
                public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
                    tooltipComponents.add(Component.translatable("tooltip.styleoversubstance.basic_fabric"));
                }});
    public static final DeferredItem<Item> DENIM_FABRIC = ITEMS.register("denim_fabric",
            () -> new Item(new Item.Properties()) {
                @Override
                public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
                    tooltipComponents.add(Component.translatable("tooltip.styleoversubstance.denim_fabric"));
                }});
    public static final DeferredItem<Item> LEATHER_FABRIC = ITEMS.register("leather_fabric",
            () -> new Item(new Item.Properties()) {
                @Override
                public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
                    tooltipComponents.add(Component.translatable("tooltip.styleoversubstance.leather_fabric"));
                }});
    public static final DeferredItem<Item> SYNTHWEAVE_FABRIC = ITEMS.register("synthweave_fabric",
            () -> new Item(new Item.Properties()) {
                @Override
                public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
                    tooltipComponents.add(Component.translatable("tooltip.styleoversubstance.synthweave_fabric"));
                }});
    //CLOTHING MODULES
    public static final DeferredItem<Item> MODULE_LEDS = ITEMS.register("module_leds",
            () -> new Item(new Item.Properties()) {
                @Override
                public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
                        tooltipComponents.add(Component.translatable("tooltip.styleoversubstance.clothing_module"));
                }});
    public static final DeferredItem<Item> MODULE_BATTERY = ITEMS.register("module_battery",
            () -> new Item(new Item.Properties()) {
                @Override
                public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
                    tooltipComponents.add(Component.translatable("tooltip.styleoversubstance.clothing_module"));
                }});
    public static final DeferredItem<Item> MODULE_ARMOREDPLATING = ITEMS.register("module_armoredplating",
            () -> new Item(new Item.Properties()) {
                @Override
                public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
                    tooltipComponents.add(Component.translatable("tooltip.styleoversubstance.clothing_module"));
                }});
    public static final DeferredItem<Item> MODULE_FIREPROOFGEL = ITEMS.register("module_fireproofgel",
            () -> new Item(new Item.Properties()) {
                @Override
                public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
                    tooltipComponents.add(Component.translatable("tooltip.styleoversubstance.clothing_module"));
                }});
    public static final DeferredItem<Item> MODULE_FARADAYTHREADING = ITEMS.register("module_faradaythreading",
            () -> new Item(new Item.Properties()) {
                @Override
                public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
                    tooltipComponents.add(Component.translatable("tooltip.styleoversubstance.clothing_module"));
                }});
    //COMPONENTS



//HEAD
    public static final DeferredItem<Item> BALACLAVA = ITEMS.register("balaclava",
            () -> new StyleClothingItem(new Item.Properties()));
    public static final DeferredItem<Item> CAP = ITEMS.register("cap",
            () -> new StyleClothingItem(new Item.Properties()));
    public static final DeferredItem<Item> VISOR1 = ITEMS.register("visor1",
            () -> new StyleClothingItem(new Item.Properties()));
    public static final DeferredItem<Item> GLASSES1 = ITEMS.register("glasses1",
            () -> new StyleClothingItem(new Item.Properties()));
    public static final DeferredItem<Item> GLASSES2 = ITEMS.register("glasses2",
            () -> new StyleClothingItem(new Item.Properties()));
    public static final DeferredItem<Item> MONOVISOR = ITEMS.register("monovisor",
            () -> new StyleClothingItem(new Item.Properties()));
    public static final DeferredItem<Item> GM08 = ITEMS.register("gm08",
            () -> new StyleClothingItem(new Item.Properties()));
    public static final DeferredItem<Item> TB3 = ITEMS.register("tb3",
            () -> new StyleClothingItem(new Item.Properties()));
    public static final DeferredItem<Item> MAXTAC_HELMET = ITEMS.register("maxtac_helmet",
            () -> new StyleClothingItem(new Item.Properties(), "head", new StyleClothingItem.WornModifier(Attributes.ARMOR,
                    new AttributeModifier(ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "maxtac_helmet_armor"), 3.0, AttributeModifier.Operation.ADD_VALUE))));
    public static final DeferredItem<Item> TRAUMA_TEAM_HELMET = ITEMS.register("trauma_team_helmet",
            () -> new StyleClothingItem(new Item.Properties(), "head", new StyleClothingItem.WornModifier(Attributes.ARMOR,
                    new AttributeModifier(ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "trauma_team_helmet_armor"), 2.0, AttributeModifier.Operation.ADD_VALUE))));
    public static final DeferredItem<Item> ONI_MASK = ITEMS.register("oni_mask",
            () -> new StyleClothingItem(new Item.Properties(), "head", new StyleClothingItem.WornModifier(Attributes.ARMOR,
                    new AttributeModifier(ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "oni_mask_armor"), 1.0, AttributeModifier.Operation.ADD_VALUE))));
    public static final DeferredItem<Item> NETRUNNER_HELM = ITEMS.register("netrunner_helm",
            () -> new StyleClothingItem(new Item.Properties(), "head", new StyleClothingItem.WornModifier(ModAttributes.RAM,
                            new AttributeModifier(ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "netrunner_helm_ram"), 2.0, AttributeModifier.Operation.ADD_VALUE)),
                    new StyleClothingItem.WornModifier(ModAttributes.RAM_REGEN,
                            new AttributeModifier(ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "netrunner_helm_ram_regen"), 1.0, AttributeModifier.Operation.ADD_VALUE))));
    public static final DeferredItem<Item> COWBOY_HAT = ITEMS.register("cowboy_hat",
            () -> new StyleClothingItem(new Item.Properties()));
    public static final DeferredItem<Item> GUNSLINGER_HAT = ITEMS.register("gunslinger_hat",
            () -> new StyleClothingItem(new Item.Properties()));

//NECKLACE
    public static final DeferredItem<Item> MESSY_TIE = ITEMS.register("messy_tie",
            () -> new StyleClothingItem(new Item.Properties(), "head", new StyleClothingItem.WornModifier(ModAttributes.HAGGLING,
                    new AttributeModifier(ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "messy_tie_haggling"), -0.2, AttributeModifier.Operation.ADD_VALUE))));
    public static final DeferredItem<Item> TIE = ITEMS.register("tie",
            () -> new StyleClothingItem(new Item.Properties(), "head", new StyleClothingItem.WornModifier(Attributes.ARMOR,
                    new AttributeModifier(ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "tie_haggling"), 0.2, AttributeModifier.Operation.ADD_VALUE))));
    public static final DeferredItem<Item> SCARF = ITEMS.register("scarf",
            () -> new StyleClothingItem(new Item.Properties()));
    public static final DeferredItem<Item> GOLD_CHAIN = ITEMS.register("gold_chain",
            () -> new StyleClothingItem(new Item.Properties()));


    //BACK
    public static final DeferredItem<Item> LEATHER_JACKET1 = ITEMS.register("leather_jacket1",
            () -> new StyleClothingItem(new Item.Properties()));
    public static final DeferredItem<Item> EMT_JACKET = ITEMS.register("emt_jacket",
            () -> new StyleClothingItem(new Item.Properties()));
    public static final DeferredItem<Item> HIGH_CROPPED_LEATHER_JACKET = ITEMS.register("high_cropped_leather_jacket",
            () -> new StyleClothingItem(new Item.Properties()));
    public static final DeferredItem<Item> LABCOAT1 = ITEMS.register("labcoat1",
            () -> new StyleClothingItem(new Item.Properties()));
    public static final DeferredItem<Item> LABCOAT2 = ITEMS.register("labcoat2",
            () -> new StyleClothingItem(new Item.Properties()));
    public static final DeferredItem<Item> BAGGY_SWEATSHIRT = ITEMS.register("baggy_sweatshirt",
            () -> new StyleClothingItem(new Item.Properties()));
    public static final DeferredItem<Item> DENIM_JACKET = ITEMS.register("denim_jacket",
            () -> new StyleClothingItem(new Item.Properties()));
    public static final DeferredItem<Item> SUIT_JACKET = ITEMS.register("suit_jacket",
            () -> new StyleClothingItem(new Item.Properties()));
    public static final DeferredItem<Item> BOMBER_JACKET = ITEMS.register("bomber_jacket",
            () -> new StyleClothingItem(new Item.Properties()));
    public static final DeferredItem<Item> TECHWEAR_JACKET = ITEMS.register("techwear_jacket",
            () -> new StyleClothingItem(new Item.Properties()));
    public static final DeferredItem<Item> TRENCHCOAT = ITEMS.register("trenchcoat",
            () -> new StyleClothingItem(new Item.Properties()));
    public static final DeferredItem<Item> LEATHER_TRENCHCOAT = ITEMS.register("leather_trenchcoat",
            () -> new StyleClothingItem(new Item.Properties()));

//BRACELET
//BODY
    public static final DeferredItem<Item> NETRUNNING_BODYSUIT = ITEMS.register("netrunning_bodysuit",
            () -> new StyleClothingItem(new Item.Properties(), "head", new StyleClothingItem.WornModifier(ModAttributes.RAM,
                            new AttributeModifier(ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "netrunning_bodysuit_ram"), 4.0, AttributeModifier.Operation.ADD_VALUE)),
                    new StyleClothingItem.WornModifier(ModAttributes.RAM_REGEN,
                            new AttributeModifier(ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "netrunning_bodysuit_ram_regen"), 2.0, AttributeModifier.Operation.ADD_VALUE))));
    public static final DeferredItem<Item> NETRUNNING_UNITARD = ITEMS.register("netrunning_unitard",
            () -> new StyleClothingItem(new Item.Properties(), "head", new StyleClothingItem.WornModifier(ModAttributes.RAM,
                            new AttributeModifier(ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "netrunning_unitard_ram"), 3.0, AttributeModifier.Operation.ADD_VALUE)),
                    new StyleClothingItem.WornModifier(ModAttributes.RAM_REGEN,
                            new AttributeModifier(ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "netrunning_unitard_ram_regen"), 3.0, AttributeModifier.Operation.ADD_VALUE))));
    public static final DeferredItem<Item> MAXTAC_BODYSUIT = ITEMS.register("maxtac_bodysuit",
            () -> new StyleClothingItem(new Item.Properties(), "head", new StyleClothingItem.WornModifier(Attributes.ARMOR,
                            new AttributeModifier(ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "maxtac_bodysuit_armor"), 7.0, AttributeModifier.Operation.ADD_VALUE))));
    public static final DeferredItem<Item> TRAUMA_TEAM_PADDED_ARMOR = ITEMS.register("trauma_team_padded_armor",
            () -> new StyleClothingItem(new Item.Properties(), "head", new StyleClothingItem.WornModifier(Attributes.ARMOR,
                            new AttributeModifier(ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "trauma_team_padded_armor_armor"), 5.0, AttributeModifier.Operation.ADD_VALUE))));
    public static final DeferredItem<Item> JUMPSUIT = ITEMS.register("jumpsuit",
            () -> new StyleClothingItem(new Item.Properties()));

    public static final DeferredItem<Item> DRESS_SHIRT = ITEMS.register("dress_shirt",
            () -> new StyleClothingItem(new Item.Properties()));
    public static final DeferredItem<Item> TANK_TOP = ITEMS.register("tank_top",
            () -> new StyleClothingItem(new Item.Properties()));

//BUNDLE
//QUIVER
//HANDS
//RING
//BELT
//CHARM
//PANTS
    public static final DeferredItem<Item> CAMO_PANTS = ITEMS.register("camo_pants",
            () -> new StyleClothingItem(new Item.Properties()));
    public static final DeferredItem<Item> JEANS = ITEMS.register("jeans",
            () -> new StyleClothingItem(new Item.Properties()));
    public static final DeferredItem<Item> RIPPED_JEANS = ITEMS.register("ripped_jeans",
            () -> new StyleClothingItem(new Item.Properties()));
    public static final DeferredItem<Item> SUIT_TROUSERS = ITEMS.register("suit_trousers",
            () -> new StyleClothingItem(new Item.Properties()));
    public static final DeferredItem<Item> TECHWEAR_PANTS = ITEMS.register("techwear_pants",
            () -> new StyleClothingItem(new Item.Properties()));

//FEET
    public static final DeferredItem<Item> SNEAKERS = ITEMS.register("sneakers",
            () -> new StyleClothingItem(new Item.Properties()));
    public static final DeferredItem<Item> HIGH_TOP_SNEAKERS = ITEMS.register("high_top_sneakers",
            () -> new StyleClothingItem(new Item.Properties()));
    public static final DeferredItem<Item> COMBAT_BOOTS = ITEMS.register("combat_boots",
            () -> new StyleClothingItem(new Item.Properties()));
    public static final DeferredItem<Item> LEATHER_COMBAT_BOOTS = ITEMS.register("leather_combat_boots",
            () -> new StyleClothingItem(new Item.Properties()));
    public static final DeferredItem<Item> LEATHER_HEELED_BOOTS = ITEMS.register("leather_heeled_boots",
            () -> new StyleClothingItem(new Item.Properties()));






//FASHIONWARE
    public static final DeferredItem<Item> SKINUPGRADES_PLASTICCASING = ITEMS.register("skinupgrades_plasticcasing",
            () -> new PlasticCasingItem(new Item.Properties().stacksTo(16), 3) {
            @Override
            public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
                if (Screen.hasShiftDown()) {
                    tooltipComponents.add(Component.translatable("tooltip.createcybernetics.skinupgrades_tooltip"));
                    tooltipComponents.add(Component.translatable("tooltip.styleoversubstance.skinupgrades_plasticcasing.tooltip1"));
                } else {
                    tooltipComponents.add(Component.translatable("tooltip.createcybernetics.skinupgrades_tooltip"));
                    tooltipComponents.add(Component.translatable("tooltip.createcybernetics.hold_shift_down"));
                }
                super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
            }
        });
    public static final DeferredItem<Item> SKINUPGRADES_TECHHAIR = ITEMS.register("skinupgrades_techhair",
            () -> new PlasticCasingItem(new Item.Properties().stacksTo(16), 3) {
            @Override
            public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
                if (Screen.hasShiftDown()) {
                    tooltipComponents.add(Component.translatable("tooltip.createcybernetics.skinupgrades_tooltip"));
                    tooltipComponents.add(Component.translatable("tooltip.styleoversubstance.skinupgrades_techhair.tooltip1"));
                } else {
                    tooltipComponents.add(Component.translatable("tooltip.createcybernetics.skinupgrades_tooltip"));
                    tooltipComponents.add(Component.translatable("tooltip.createcybernetics.hold_shift_down"));
                }
                super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
            }
        });
    public static final DeferredItem<Item> SKINUPGRADES_SKINWATCH = ITEMS.register("skinupgrades_skinwatch",
            () -> new SkinWatchItem(new Item.Properties().stacksTo(16), 3) {
            @Override
            public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
                if (Screen.hasShiftDown()) {
                    tooltipComponents.add(Component.translatable("tooltip.createcybernetics.skinupgrades_tooltip"));
                    tooltipComponents.add(Component.translatable("tooltip.styleoversubstance.skinupgrades_skinwatch.tooltip1"));
                    tooltipComponents.add(Component.translatable("tooltip.styleoversubstance.skinupgrades_skinwatch.tooltip2"));
                } else {
                    tooltipComponents.add(Component.translatable("tooltip.createcybernetics.skinupgrades_tooltip"));
                    tooltipComponents.add(Component.translatable("tooltip.createcybernetics.hold_shift_down"));
                }
                super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
            }
        });
    public static final DeferredItem<Item> SKINUPGRADES_CHEMSKIN = ITEMS.register("skinupgrades_chemskin",
            () -> new ChemSkinItem(new Item.Properties().stacksTo(16), 3) {
            @Override
            public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
                if (Screen.hasShiftDown()) {
                    tooltipComponents.add(Component.translatable("tooltip.createcybernetics.skinupgrades_tooltip"));
                    tooltipComponents.add(Component.translatable("tooltip.styleoversubstance.skinupgrades_chemskin.tooltip1"));
                    tooltipComponents.add(Component.translatable("tooltip.styleoversubstance.skinupgrades_chemskin.tooltip2"));
                } else {
                    tooltipComponents.add(Component.translatable("tooltip.createcybernetics.skinupgrades_tooltip"));
                    tooltipComponents.add(Component.translatable("tooltip.createcybernetics.hold_shift_down"));
                }
                super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
            }
        });

//SCAVENGED FASHIONWARE
    public static final DeferredItem<Item> SCAVENGED_PLASTICCASING = ITEMS.register("scavenged_plasticcasing",
            () -> new Item(new Item.Properties().stacksTo(64)) {
            @Override
            public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
                tooltipComponents.add(Component.translatable("tooltip.createcybernetics.scavenged_tooltip"));
                super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
            }
        });
    public static final DeferredItem<Item> SCAVENGED_TECHHAIR = ITEMS.register("scavenged_techhair",
            () -> new Item(new Item.Properties().stacksTo(64)) {
            @Override
            public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
                tooltipComponents.add(Component.translatable("tooltip.createcybernetics.scavenged_tooltip"));
                super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
            }
        });
    public static final DeferredItem<Item> SCAVENGED_SKINWATCH = ITEMS.register("scavenged_skinwatch",
            () -> new Item(new Item.Properties().stacksTo(64)) {
            @Override
            public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
                tooltipComponents.add(Component.translatable("tooltip.createcybernetics.scavenged_tooltip"));
                super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
            }
        });
    public static final DeferredItem<Item> SCAVENGED_CHEMSKIN = ITEMS.register("scavenged_chemskin",
            () -> new Item(new Item.Properties().stacksTo(64)) {
            @Override
            public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
                tooltipComponents.add(Component.translatable("tooltip.createcybernetics.scavenged_tooltip"));
                super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
            }
        });







    public static <T extends Item> DeferredItem<T> registerIfLoaded(String modid, String name, Supplier<T> supplier) {
        if (ModList.get().isLoaded(modid)) {
            return ModItems.ITEMS.register(name, supplier);
        }
        return null;
    }
    public static <T extends Item> DeferredItem<T> registerIfNotLoaded(String modid, String name, Supplier<T> supplier) {
        if (!ModList.get().isLoaded(modid)) {
            return ModItems.ITEMS.register(name, supplier);
        }
        return null;
    }
    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }

}
