package com.perigrine3.styleoversubstance.styleoversubstance.gui;

import com.perigrine3.styleoversubstance.styleoversubstance.Styleoversubstance;
import com.perigrine3.styleoversubstance.styleoversubstance.gui.menu.GarmentTableMenu;
import com.perigrine3.styleoversubstance.styleoversubstance.gui.menu.VisorMenu;
import com.perigrine3.styleoversubstance.styleoversubstance.gui.menu.VisorMenu.Layout;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.extensions.IMenuTypeExtension;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModMenuTypes {
    public static final DeferredRegister<MenuType<?>> MENUS = DeferredRegister.create(Registries.MENU, Styleoversubstance.MODID);

    public static final DeferredHolder<MenuType<?>, MenuType<GarmentTableMenu>> GARMENT_TABLE = MENUS.register("garment_table",
            () -> IMenuTypeExtension.create(GarmentTableMenu::new));
    public static final DeferredHolder<MenuType<?>, MenuType<VisorMenu>> VISOR_GLASSES = MENUS.register("visor_glasses",
            () -> IMenuTypeExtension.create((id, inventory, data) -> new VisorMenu(id, inventory, data.readVarInt(), Layout.VISOR_GLASSES)));
    public static final DeferredHolder<MenuType<?>, MenuType<VisorMenu>> MONOVISOR = MENUS.register("monovisor",
            () -> IMenuTypeExtension.create((id, inventory, data) -> new VisorMenu(id, inventory, data.readVarInt(), Layout.MONOVISOR)));
    public static final DeferredHolder<MenuType<?>, MenuType<VisorMenu>> NETRUNNER_HELM = MENUS.register("netrunner_helm",
            () -> IMenuTypeExtension.create((id, inventory, data) -> new VisorMenu(id, inventory, data.readVarInt(), Layout.NETRUNNER_HELM)));

    public static void register(IEventBus eventBus) {
        MENUS.register(eventBus);
    }
}
