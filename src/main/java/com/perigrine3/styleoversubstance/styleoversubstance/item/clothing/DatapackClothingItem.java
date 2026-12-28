package com.perigrine3.styleoversubstance.styleoversubstance.item.clothing;

import com.perigrine3.styleoversubstance.styleoversubstance.Styleoversubstance;
import com.perigrine3.styleoversubstance.styleoversubstance.component.ModDataComponents;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.util.TriState;
import top.theillusivec4.curios.api.event.CurioCanEquipEvent;

@EventBusSubscriber(modid = Styleoversubstance.MODID)
public final class DatapackClothingItem extends StyleClothingItem {
    public DatapackClothingItem(Properties properties) {
        super(properties);
    }

    @Override
    public int getModSlots(ItemStack stack) {
        var definition = stack.get(ModDataComponents.DATAPACK_CLOTHING.get());
        return definition == null ? super.getModSlots(stack) : definition.modSlots();
    }

    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public static void validateSlot(CurioCanEquipEvent event) {
        if (!(event.getStack().getItem() instanceof DatapackClothingItem)) return;

        var definition = event.getStack().get(ModDataComponents.DATAPACK_CLOTHING.get());
        event.setEquipResult(definition != null && definition.slot().equals(event.getSlotContext().identifier())
                ? TriState.TRUE : TriState.FALSE);
    }
}
