package com.perigrine3.styleoversubstance.styleoversubstance.item;

import com.perigrine3.createcybernetics.common.attributes.ModAttributes;
import com.perigrine3.styleoversubstance.styleoversubstance.Styleoversubstance;
import com.perigrine3.styleoversubstance.styleoversubstance.gui.menu.VisorMenu.Layout;
import com.perigrine3.styleoversubstance.styleoversubstance.item.clothing.DatapackClothingItem;
import com.perigrine3.styleoversubstance.styleoversubstance.item.clothing.StyleClothingItem;
import com.perigrine3.styleoversubstance.styleoversubstance.item.clothing.VisorItem;
import com.perigrine3.styleoversubstance.styleoversubstance.item.cyberware.skin.ChemSkinItem;
import com.perigrine3.styleoversubstance.styleoversubstance.item.cyberware.skin.PlasticCasingItem;
import com.perigrine3.styleoversubstance.styleoversubstance.item.cyberware.skin.SkinWatchItem;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.*;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.time.Month;
import java.time.MonthDay;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Styleoversubstance.MODID);
    private static final Map<ResourceLocation, Predicate<MonthDay>> HOLIDAY_SCHEDULES = new HashMap<>();

    public static final DeferredItem<Item> CUSTOM_CLOTHING = ITEMS.register("custom_clothing",
            () -> new DatapackClothingItem(new Item.Properties()));


//BASIC ITEMS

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
    //OTHER
    public static final DeferredItem<Item> THREAD_SPOOL = ITEMS.register("thread_spool",
            () -> new Item(new Item.Properties()) {
                @Override
                public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
                    tooltipComponents.add(Component.translatable("tooltip.styleoversubstance.thread_spool"));
                }
            });




    //HEAD
    // The number after Item.Properties() sets the garment's mod slot limit (0–4).
    public static final DeferredItem<StyleClothingItem> SANTA_HAT = registerHolidayClothingByMonth(Month.DECEMBER, "santa_hat",
            () -> new StyleClothingItem(new Item.Properties(), 0));
    public static final DeferredItem<Item> CAP = ITEMS.register("cap",
            () -> new StyleClothingItem(new Item.Properties(), 2));
    public static final DeferredItem<Item> GM08 = ITEMS.register("gm08",
            () -> new StyleClothingItem(new Item.Properties(), 2));
    public static final DeferredItem<Item> TB3 = ITEMS.register("tb3",
            () -> new StyleClothingItem(new Item.Properties(), 2));
    public static final DeferredItem<Item> MAXTAC_HELMET = ITEMS.register("maxtac_helmet",
            () -> new StyleClothingItem(new Item.Properties(), 0, "head", new StyleClothingItem.WornModifier(Attributes.ARMOR,
                    new AttributeModifier(ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "maxtac_helmet_armor"), 3.0, AttributeModifier.Operation.ADD_VALUE))));
    public static final DeferredItem<Item> TRAUMA_TEAM_HELMET = ITEMS.register("trauma_team_helmet",
            () -> new StyleClothingItem(new Item.Properties(), 1, "head", new StyleClothingItem.WornModifier(Attributes.ARMOR,
                    new AttributeModifier(ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "trauma_team_helmet_armor"), 2.0, AttributeModifier.Operation.ADD_VALUE))));
    public static final DeferredItem<Item> BIKE_HELMET = ITEMS.register("bike_helmet",
            () -> new StyleClothingItem(new Item.Properties(), 2));
    public static final DeferredItem<Item> NETRUNNER_HELM = ITEMS.register("netrunner_helm",
            () -> new VisorItem(new Item.Properties(), 3, Layout.NETRUNNER_HELM, new StyleClothingItem.WornModifier(ModAttributes.RAM,
                            new AttributeModifier(ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "netrunner_helm_ram"), 2.0, AttributeModifier.Operation.ADD_VALUE)),
                    new StyleClothingItem.WornModifier(ModAttributes.RAM_REGEN,
                            new AttributeModifier(ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "netrunner_helm_ram_regen"), 1.0, AttributeModifier.Operation.ADD_VALUE))));
    public static final DeferredItem<Item> COWBOY_HAT = ITEMS.register("cowboy_hat",
            () -> new StyleClothingItem(new Item.Properties(), 1));
    public static final DeferredItem<Item> GUNSLINGER_HAT = ITEMS.register("gunslinger_hat",
            () -> new StyleClothingItem(new Item.Properties(), 1));
    public static final DeferredItem<Item> USHANKA = ITEMS.register("ushanka",
            () -> new StyleClothingItem(new Item.Properties(), 1));

//FACE
    public static final DeferredItem<Item> BALACLAVA = ITEMS.register("balaclava",
            () -> new StyleClothingItem(new Item.Properties(), 0));
    public static final DeferredItem<Item> VISOR1 = ITEMS.register("visor1",
            () -> new VisorItem(new Item.Properties(), 1, Layout.VISOR_GLASSES));
    public static final DeferredItem<Item> GLASSES1 = ITEMS.register("glasses1",
            () -> new StyleClothingItem(new Item.Properties(), 0));
    public static final DeferredItem<Item> GLASSES2 = ITEMS.register("glasses2",
            () -> new StyleClothingItem(new Item.Properties(), 0));
    public static final DeferredItem<Item> MONOVISOR = ITEMS.register("monovisor",
            () -> new VisorItem(new Item.Properties(), 2, Layout.MONOVISOR));
    public static final DeferredItem<Item> ONI_MASK = ITEMS.register("oni_mask",
            () -> new StyleClothingItem(new Item.Properties(), 1, "face", new StyleClothingItem.WornModifier(Attributes.ARMOR,
                    new AttributeModifier(ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "oni_mask_armor"), 1.0, AttributeModifier.Operation.ADD_VALUE))));
    public static final DeferredItem<Item> RESPIRATOR = ITEMS.register("respirator",
            () -> new StyleClothingItem(new Item.Properties(), 1));

//NECKLACE
    public static final DeferredItem<Item> MESSY_TIE = ITEMS.register("messy_tie",
            () -> new StyleClothingItem(new Item.Properties(), 0, "necklace", new StyleClothingItem.WornModifier(ModAttributes.HAGGLING,
                    new AttributeModifier(ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "messy_tie_haggling"), -0.2, AttributeModifier.Operation.ADD_VALUE))));
    public static final DeferredItem<Item> TIE = ITEMS.register("tie",
            () -> new StyleClothingItem(new Item.Properties(), 0, "necklace", new StyleClothingItem.WornModifier(Attributes.ARMOR,
                    new AttributeModifier(ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "tie_haggling"), 0.2, AttributeModifier.Operation.ADD_VALUE))));
    public static final DeferredItem<Item> SCARF = ITEMS.register("scarf",
            () -> new StyleClothingItem(new Item.Properties(), 1));
    public static final DeferredItem<Item> GOLD_CHAIN = ITEMS.register("gold_chain",
            () -> new StyleClothingItem(new Item.Properties(), 0));
    public static final DeferredItem<Item> ASCOT = ITEMS.register("ascot",
            () -> new StyleClothingItem(new Item.Properties(), 0));


//BACK
    public static final DeferredItem<StyleClothingItem> PUMPKIN_SWEATSHIRT = registerHolidayClothingByMonth(Month.OCTOBER, "pumpkin_sweatshirt",
            () -> new StyleClothingItem(new Item.Properties(), 0));
    public static final DeferredItem<Item> LEATHER_JACKET1 = ITEMS.register("leather_jacket1",
            () -> new StyleClothingItem(new Item.Properties(), 4));
    public static final DeferredItem<Item> EMT_JACKET = ITEMS.register("emt_jacket",
            () -> new StyleClothingItem(new Item.Properties(), 2));
    public static final DeferredItem<Item> HIGH_CROPPED_LEATHER_JACKET = ITEMS.register("high_cropped_leather_jacket",
            () -> new StyleClothingItem(new Item.Properties(), 2));
    public static final DeferredItem<Item> LABCOAT1 = ITEMS.register("labcoat1",
            () -> new StyleClothingItem(new Item.Properties(), 3));
    public static final DeferredItem<Item> LABCOAT2 = ITEMS.register("labcoat2",
            () -> new StyleClothingItem(new Item.Properties(), 1));
    public static final DeferredItem<Item> BAGGY_SWEATSHIRT = ITEMS.register("baggy_sweatshirt",
            () -> new StyleClothingItem(new Item.Properties(), 3));
    public static final DeferredItem<Item> DENIM_JACKET = ITEMS.register("denim_jacket",
            () -> new StyleClothingItem(new Item.Properties(), 1));
    public static final DeferredItem<Item> SUIT_JACKET = ITEMS.register("suit_jacket",
            () -> new StyleClothingItem(new Item.Properties(), 1));
    public static final DeferredItem<Item> BOMBER_JACKET = ITEMS.register("bomber_jacket",
            () -> new StyleClothingItem(new Item.Properties(), 1));
    public static final DeferredItem<Item> TECHWEAR_JACKET = ITEMS.register("techwear_jacket",
            () -> new StyleClothingItem(new Item.Properties(), 3));
    public static final DeferredItem<Item> TRENCHCOAT = ITEMS.register("trenchcoat",
            () -> new StyleClothingItem(new Item.Properties(), 4));
    public static final DeferredItem<Item> LEATHER_TRENCHCOAT = ITEMS.register("leather_trenchcoat",
            () -> new StyleClothingItem(new Item.Properties(), 2));
    public static final DeferredItem<Item> PONCHO = ITEMS.register("poncho",
            () -> new StyleClothingItem(new Item.Properties(), 1));
    public static final DeferredItem<Item> TECHWEAR_PONCHO = ITEMS.register("techwear_poncho",
            () -> new StyleClothingItem(new Item.Properties(), 2));
    public static final DeferredItem<Item> PUNKLIN_JACKET = ITEMS.register("punklin_jacket",
            () -> new StyleClothingItem(new Item.Properties(), 0));

//BRACELET
    public static final DeferredItem<Item> HOLOWATCH = ITEMS.register("holowatch",
            () -> new StyleClothingItem(new Item.Properties(), 0));
    public static final DeferredItem<Item> CHAIN_BRACELET = ITEMS.register("chain_bracelet",
            () -> new StyleClothingItem(new Item.Properties(), 0));

//BODY
    public static final DeferredItem<StyleClothingItem> TURKEY_ONESIE = registerHolidayClothingByMonth(Month.NOVEMBER, "turkey_onesie",
            () -> new StyleClothingItem(new Item.Properties(), 0));
    public static final DeferredItem<Item> NETRUNNING_BODYSUIT = ITEMS.register("netrunning_bodysuit",
            () -> new StyleClothingItem(new Item.Properties(), 3, "body", new StyleClothingItem.WornModifier(ModAttributes.RAM,
                            new AttributeModifier(ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "netrunning_bodysuit_ram"), 4.0, AttributeModifier.Operation.ADD_VALUE)),
                    new StyleClothingItem.WornModifier(ModAttributes.RAM_REGEN,
                            new AttributeModifier(ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "netrunning_bodysuit_ram_regen"), 2.0, AttributeModifier.Operation.ADD_VALUE))));
    public static final DeferredItem<Item> NETRUNNING_UNITARD = ITEMS.register("netrunning_unitard",
            () -> new StyleClothingItem(new Item.Properties(), 3, "body", new StyleClothingItem.WornModifier(ModAttributes.RAM,
                            new AttributeModifier(ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "netrunning_unitard_ram"), 3.0, AttributeModifier.Operation.ADD_VALUE)),
                    new StyleClothingItem.WornModifier(ModAttributes.RAM_REGEN,
                            new AttributeModifier(ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "netrunning_unitard_ram_regen"), 3.0, AttributeModifier.Operation.ADD_VALUE))));
    public static final DeferredItem<Item> MAXTAC_BODYSUIT = ITEMS.register("maxtac_bodysuit",
            () -> new StyleClothingItem(new Item.Properties(), 0, "body", new StyleClothingItem.WornModifier(Attributes.ARMOR,
                            new AttributeModifier(ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "maxtac_bodysuit_armor"), 7.0, AttributeModifier.Operation.ADD_VALUE))));
    public static final DeferredItem<Item> TRAUMA_TEAM_PADDED_ARMOR = ITEMS.register("trauma_team_padded_armor",
            () -> new StyleClothingItem(new Item.Properties(), 0, "body", new StyleClothingItem.WornModifier(Attributes.ARMOR,
                            new AttributeModifier(ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "trauma_team_padded_armor_armor"), 5.0, AttributeModifier.Operation.ADD_VALUE))));
    public static final DeferredItem<Item> JUMPSUIT = ITEMS.register("jumpsuit",
            () -> new StyleClothingItem(new Item.Properties(), 1));
    public static final DeferredItem<Item> FANCY_DRESS = ITEMS.register("fancy_dress",
            () -> new StyleClothingItem(new Item.Properties(), 1));

    public static final DeferredItem<Item> DRESS_SHIRT = ITEMS.register("dress_shirt",
            () -> new StyleClothingItem(new Item.Properties(), 0));
    public static final DeferredItem<Item> DRESS_SHIRT_AND_VEST = ITEMS.register("dress_shirt_and_vest",
            () -> new StyleClothingItem(new Item.Properties(), 1));
    public static final DeferredItem<Item> TANK_TOP = registerDecalShirt("tank_top", 0);
    public static final DeferredItem<Item> TSHIRT = registerDecalShirt("tshirt", 0);

    public static final DeferredItem<Item> ARMORED_VEST = ITEMS.register("armored_vest",
            () -> new StyleClothingItem(new Item.Properties(), 2, "body", new StyleClothingItem.WornModifier(Attributes.ARMOR,
                    new AttributeModifier(ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "armored_vest_armor"), 4.0, AttributeModifier.Operation.ADD_VALUE))));

//BUNDLE

//QUIVER

//HANDS
    public static final DeferredItem<Item> FINGERLESS_GLOVES = ITEMS.register("fingerless_gloves",
            () -> new StyleClothingItem(new Item.Properties(), 0));
    public static final DeferredItem<Item> ARMORED_GAUNTLETS = ITEMS.register("armored_gauntlets",
            () -> new StyleClothingItem(new Item.Properties(), 2, "hands", new StyleClothingItem.WornModifier(Attributes.ARMOR,
                    new AttributeModifier(ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, "armored_gauntlets_armor"), 1.0, AttributeModifier.Operation.ADD_VALUE))));
//RING

//BELT
    public static final DeferredItem<Item> RUGGED_METAL_BELT = ITEMS.register("rugged_metal_belt",
            () -> new StyleClothingItem(new Item.Properties(), 2));
    public static final DeferredItem<Item> THICK_BELT_IRON = ITEMS.register("thick_belt_iron",
            () -> new StyleClothingItem(new Item.Properties(), 1));
    public static final DeferredItem<Item> THICK_BELT_GOLD = ITEMS.register("thick_belt_gold",
            () -> new StyleClothingItem(new Item.Properties(), 1));
    public static final DeferredItem<Item> BULLSKULL_BELT_IRON = ITEMS.register("bullskull_belt_iron",
            () -> new StyleClothingItem(new Item.Properties(), 1));
    public static final DeferredItem<Item> BULLSKULL_BELT_GOLD = ITEMS.register("bullskull_belt_gold",
            () -> new StyleClothingItem(new Item.Properties(), 1));
    public static final DeferredItem<Item> THIN_BELT_IRON = ITEMS.register("thin_belt_iron",
            () -> new StyleClothingItem(new Item.Properties(), 1));
    public static final DeferredItem<Item> THIN_BELT_GOLD = ITEMS.register("thin_belt_gold",
            () -> new StyleClothingItem(new Item.Properties(), 1));
    public static final DeferredItem<Item> STRAP_BELT_GOLD = ITEMS.register("strap_belt_gold",
            () -> new StyleClothingItem(new Item.Properties(), 1));
    public static final DeferredItem<Item> SUSPENDERS = ITEMS.register("suspenders",
            () -> new StyleClothingItem(new Item.Properties(), 3));

//CHARM

//PANTS
    public static final DeferredItem<Item> CAMO_PANTS = ITEMS.register("camo_pants",
            () -> new StyleClothingItem(new Item.Properties(), 2));
    public static final DeferredItem<Item> JEANS = ITEMS.register("jeans",
            () -> new StyleClothingItem(new Item.Properties(), 0));
    public static final DeferredItem<Item> RIPPED_JEANS = ITEMS.register("ripped_jeans",
            () -> new StyleClothingItem(new Item.Properties(), 0));
    public static final DeferredItem<Item> SUIT_TROUSERS = ITEMS.register("suit_trousers",
            () -> new StyleClothingItem(new Item.Properties(), 1));
    public static final DeferredItem<Item> TECHWEAR_PANTS = ITEMS.register("techwear_pants",
            () -> new StyleClothingItem(new Item.Properties(), 2));
    public static final DeferredItem<Item> LEATHER_PANTS = ITEMS.register("leather_pants",
            () -> new StyleClothingItem(new Item.Properties(), 0));
    public static final DeferredItem<Item> KHAKI_PANTS = ITEMS.register("khaki_pants",
            () -> new StyleClothingItem(new Item.Properties(), 1));

//FEET
    public static final DeferredItem<Item> SNEAKERS = ITEMS.register("sneakers",
            () -> new StyleClothingItem(new Item.Properties(), 1));
    public static final DeferredItem<Item> HIGH_TOP_SNEAKERS = ITEMS.register("high_top_sneakers",
            () -> new StyleClothingItem(new Item.Properties(), 2));
    public static final DeferredItem<Item> COMBAT_BOOTS = ITEMS.register("combat_boots",
            () -> new StyleClothingItem(new Item.Properties(), 4));
    public static final DeferredItem<Item> LEATHER_COMBAT_BOOTS = ITEMS.register("leather_combat_boots",
            () -> new StyleClothingItem(new Item.Properties(), 3));
    public static final DeferredItem<Item> LEATHER_HEELED_BOOTS = ITEMS.register("leather_heeled_boots",
            () -> new StyleClothingItem(new Item.Properties(), 1));
    public static final DeferredItem<Item> LOAFERS = ITEMS.register("loafers",
            () -> new StyleClothingItem(new Item.Properties(), 1));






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







    private static <T extends StyleClothingItem> DeferredItem<T> registerHolidayClothingByMonth(
            Month month, String name, Supplier<T> supplier) {
        return registerHolidayClothingWithSchedule(name, supplier, date -> date.getMonth() == month);
    }

    private static <T extends StyleClothingItem> DeferredItem<T> registerHolidayClothingByDay(
            Month month, int day, String name, Supplier<T> supplier) {
        MonthDay holiday = MonthDay.of(month, day);
        return registerHolidayClothingWithSchedule(name, supplier, holiday::equals);
    }

    private static <T extends StyleClothingItem> DeferredItem<T> registerHolidayClothingWithSchedule(
            String name, Supplier<T> supplier, Predicate<MonthDay> schedule) {
        DeferredItem<T> item = ITEMS.register(name, supplier);
        HOLIDAY_SCHEDULES.put(item.getId(), schedule);
        return item;
    }

    public static boolean isHolidayClothing(Item item) {
        return HOLIDAY_SCHEDULES.containsKey(BuiltInRegistries.ITEM.getKey(item));
    }

    public static boolean isClothingInSeason(Item item, MonthDay date) {
        var schedule = HOLIDAY_SCHEDULES.get(BuiltInRegistries.ITEM.getKey(item));
        return schedule == null || schedule.test(date);
    }

    private static DeferredItem<Item> registerDecalShirt(String name, int modSlots) {
        return ITEMS.register(name, () -> new StyleClothingItem(new Item.Properties(), modSlots) {
            @Override
            public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
                super.appendHoverText(stack, context, tooltip, flag);
                tooltip.add(Component.translatable("tooltip.styleoversubstance.tshirt.decal"));
            }
        });
    }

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
