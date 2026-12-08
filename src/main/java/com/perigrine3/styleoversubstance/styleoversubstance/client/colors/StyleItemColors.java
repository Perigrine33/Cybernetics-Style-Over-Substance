package com.perigrine3.styleoversubstance.styleoversubstance.client.colors;

import com.perigrine3.styleoversubstance.styleoversubstance.api.GarmentData;
import com.perigrine3.styleoversubstance.styleoversubstance.component.ModDataComponents;
import com.perigrine3.styleoversubstance.styleoversubstance.item.ModItems;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.component.DyedItemColor;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;

public final class StyleItemColors {

    private StyleItemColors() {
    }

    public static void registerItemColors(RegisterColorHandlersEvent.Item event) {
        event.register((stack, tintIndex) -> {
            if (tintIndex == 1) {
                DyedItemColor color = stack.get(DataComponents.DYED_COLOR);
                return color != null ? 0xFF000000 | color.rgb() : 0x00FFFFFF;
            }

            if (tintIndex == 2) {
                DyedItemColor color = stack.get(ModDataComponents.SECONDARY_DYE_COLOR.get());
                return color != null ? 0xFF000000 | color.rgb() : 0x00FFFFFF;
            }

            return 0xFFFFFFFF;
        },
                ModItems.BALACLAVA.get(),
                ModItems.CAP.get(),
                ModItems.VISOR1.get(),
                ModItems.GLASSES1.get(),
                ModItems.GLASSES2.get(),
                ModItems.MONOVISOR.get(),
                ModItems.MAXTAC_HELMET.get(),
                ModItems.TRAUMA_TEAM_HELMET.get(),
                ModItems.BIKE_HELMET.get(),
                ModItems.ONI_MASK.get(),
                ModItems.NETRUNNER_HELM.get(),
                ModItems.COWBOY_HAT.get(),
                ModItems.GUNSLINGER_HAT.get(),
                ModItems.USHANKA.get(),
                ModItems.RESPIRATOR.get(),

                ModItems.LEATHER_JACKET1.get(),
                ModItems.EMT_JACKET.get(),
                ModItems.HIGH_CROPPED_LEATHER_JACKET.get(),
                ModItems.LABCOAT1.get(),
                ModItems.LABCOAT2.get(),
                ModItems.BAGGY_SWEATSHIRT.get(),
                ModItems.SUIT_JACKET.get(),
                ModItems.BOMBER_JACKET.get(),
                ModItems.TRENCHCOAT.get(),
                ModItems.LEATHER_TRENCHCOAT.get(),
                ModItems.TECHWEAR_JACKET.get(),
                ModItems.PONCHO.get(),
                ModItems.TECHWEAR_PONCHO.get(),
                ModItems.DENIM_JACKET.get(),

                ModItems.NETRUNNING_BODYSUIT.get(),
                ModItems.NETRUNNING_UNITARD.get(),
                ModItems.MAXTAC_BODYSUIT.get(),
                ModItems.DRESS_SHIRT.get(),
                ModItems.JUMPSUIT.get(),
                ModItems.TANK_TOP.get(),
                ModItems.TSHIRT.get(),
                ModItems.ARMORED_VEST.get(),
                ModItems.DRESS_SHIRT_AND_VEST.get(),
                ModItems.FANCY_DRESS.get(),
                ModItems.HOLOWATCH.get(),
                ModItems.FINGERLESS_GLOVES.get(),
                ModItems.ARMORED_GAUNTLETS.get(),
                ModItems.TRAUMA_TEAM_PADDED_ARMOR.get(),

                ModItems.MESSY_TIE.get(),
                ModItems.TIE.get(),
                ModItems.SCARF.get(),
                ModItems.ASCOT.get(),

                ModItems.SUIT_TROUSERS.get(),
                ModItems.JEANS.get(),
                ModItems.RIPPED_JEANS.get(),
                ModItems.TECHWEAR_PANTS.get(),
                ModItems.LEATHER_PANTS.get(),
                ModItems.THIN_BELT_IRON.get(),
                ModItems.SUSPENDERS.get(),
                ModItems.SNEAKERS.get(),
                ModItems.HIGH_TOP_SNEAKERS.get(),
                ModItems.COMBAT_BOOTS.get(),
                ModItems.LEATHER_COMBAT_BOOTS.get(),
                ModItems.LEATHER_HEELED_BOOTS.get(),
                ModItems.LOAFERS.get(),
                ModItems.CAMO_PANTS.get(),
                ModItems.SKINUPGRADES_SKINWATCH.get()
        );
    }
}
