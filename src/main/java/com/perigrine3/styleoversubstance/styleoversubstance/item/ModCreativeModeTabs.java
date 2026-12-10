package com.perigrine3.styleoversubstance.styleoversubstance.item;

import com.perigrine3.styleoversubstance.styleoversubstance.Styleoversubstance;
import com.perigrine3.styleoversubstance.styleoversubstance.block.ModBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TAB = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Styleoversubstance.MODID);

    public static final Supplier<CreativeModeTab> STYLE_OVER_SUBSTANCE_ITEMS_TAB = CREATIVE_MODE_TAB.register("style_over_substance_items_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.BASIC_FABRIC.get()))
                    .title(Component.translatable("creativetab.styleoversubstance.style_over_substance_items_tab"))
                    .displayItems((itemDisplayParameters, output) -> {

                        output.accept(ModBlocks.GARMENT_TABLE);

                        output.accept(ModItems.BASIC_FABRIC);
                        output.accept(ModItems.THREAD_SPOOL);
                        output.accept(ModItems.DENIM_FABRIC);
                        output.accept(ModItems.LEATHER_FABRIC);
                        output.accept(ModItems.SYNTHWEAVE_FABRIC);

                        output.accept(ModItems.MODULE_LEDS);
                        output.accept(ModItems.MODULE_BATTERY);
                        output.accept(ModItems.MODULE_ARMOREDPLATING);
                        output.accept(ModItems.MODULE_FIREPROOFGEL);
                        output.accept(ModItems.MODULE_FARADAYTHREADING);
                        output.accept(com.perigrine3.createcybernetics.item.ModItems.BRAINUPGRADES_RAMDECK);

                    }).build());



    public static final Supplier<CreativeModeTab> STYLE_OVER_SUBSTANCE_TAB = CREATIVE_MODE_TAB.register("style_over_substance_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.LEATHER_JACKET1.get()))
                    .title(Component.translatable("creativetab.styleoversubstance.style_over_substance_tab"))
                    .displayItems((itemDisplayParameters, output) -> {
                //HEAD
                        output.accept(ModItems.CAP);
                        output.accept(ModItems.NETRUNNER_HELM);
                        output.accept(ModItems.COWBOY_HAT);
                        output.accept(ModItems.GUNSLINGER_HAT);
                        output.accept(ModItems.USHANKA);
                        output.accept(ModItems.GM08);
                        output.accept(ModItems.TB3);
                        output.accept(ModItems.MAXTAC_HELMET);
                        output.accept(ModItems.TRAUMA_TEAM_HELMET);
                        output.accept(ModItems.BIKE_HELMET);
                //FACE
                        output.accept(ModItems.BALACLAVA);
                        output.accept(ModItems.GLASSES1);
                        output.accept(ModItems.GLASSES2);
                        output.accept(ModItems.VISOR1);
                        output.accept(ModItems.MONOVISOR);
                        output.accept(ModItems.ONI_MASK);
                        output.accept(ModItems.RESPIRATOR);
                //BACK
                        output.accept(ModItems.LEATHER_JACKET1);
                        output.accept(ModItems.EMT_JACKET);
                        output.accept(ModItems.HIGH_CROPPED_LEATHER_JACKET);
                        output.accept(ModItems.LABCOAT1);
                        output.accept(ModItems.LABCOAT2);
                        output.accept(ModItems.BAGGY_SWEATSHIRT);
                        output.accept(ModItems.DENIM_JACKET);
                        output.accept(ModItems.SUIT_JACKET);
                        output.accept(ModItems.BOMBER_JACKET);
                        output.accept(ModItems.TRENCHCOAT);
                        output.accept(ModItems.LEATHER_TRENCHCOAT);
                        output.accept(ModItems.TECHWEAR_JACKET);
                        output.accept(ModItems.PONCHO);
                        output.accept(ModItems.TECHWEAR_PONCHO);
                        output.accept(ModItems.PUNKLIN_JACKET);
                //BODY
                        output.accept(ModItems.NETRUNNING_BODYSUIT);
                        output.accept(ModItems.NETRUNNING_UNITARD);
                        output.accept(ModItems.MAXTAC_BODYSUIT);
                        output.accept(ModItems.TRAUMA_TEAM_PADDED_ARMOR);
                        output.accept(ModItems.DRESS_SHIRT);
                        output.accept(ModItems.JUMPSUIT);
                        output.accept(ModItems.TANK_TOP);
                        output.accept(ModItems.TSHIRT);
                        output.accept(ModItems.FANCY_DRESS);
                        output.accept(ModItems.DRESS_SHIRT_AND_VEST);
                        output.accept(ModItems.ARMORED_VEST);
                //NECKLACE
                        output.accept(ModItems.MESSY_TIE);
                        output.accept(ModItems.TIE);
                        output.accept(ModItems.SCARF);
                        output.accept(ModItems.ASCOT);
                        output.accept(ModItems.GOLD_CHAIN);
                //BRACELET
                        output.accept(ModItems.HOLOWATCH);
                        output.accept(ModItems.CHAIN_BRACELET);
                //HANDS
                        output.accept(ModItems.FINGERLESS_GLOVES);
                        output.accept(ModItems.ARMORED_GAUNTLETS);
                //BELT
                        output.accept(ModItems.RUGGED_METAL_BELT);
                        output.accept(ModItems.THICK_BELT_IRON);
                        output.accept(ModItems.THICK_BELT_GOLD);
                        output.accept(ModItems.BULLSKULL_BELT_IRON);
                        output.accept(ModItems.BULLSKULL_BELT_GOLD);
                        output.accept(ModItems.THIN_BELT_IRON);
                        output.accept(ModItems.THIN_BELT_GOLD);
                        output.accept(ModItems.STRAP_BELT_GOLD);
                        output.accept(ModItems.SUSPENDERS);
                //PANTS
                        output.accept(ModItems.CAMO_PANTS);
                        output.accept(ModItems.SUIT_TROUSERS);
                        output.accept(ModItems.JEANS);
                        output.accept(ModItems.RIPPED_JEANS);
                        output.accept(ModItems.TECHWEAR_PANTS);
                        output.accept(ModItems.LEATHER_PANTS);
                        output.accept(ModItems.KHAKI_PANTS);
                //FEET
                        output.accept(ModItems.SNEAKERS);
                        output.accept(ModItems.HIGH_TOP_SNEAKERS);
                        output.accept(ModItems.COMBAT_BOOTS);
                        output.accept(ModItems.LEATHER_COMBAT_BOOTS);
                        output.accept(ModItems.LEATHER_HEELED_BOOTS);
                        output.accept(ModItems.LOAFERS);

                    }).build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TAB.register(eventBus);
    }
}
