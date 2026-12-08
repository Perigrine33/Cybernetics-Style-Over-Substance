package com.perigrine3.styleoversubstance.styleoversubstance.event;

import com.perigrine3.styleoversubstance.styleoversubstance.Styleoversubstance;
import com.perigrine3.styleoversubstance.styleoversubstance.util.ModTags;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.EntityJoinLevelEvent;
import top.theillusivec4.curios.api.CuriosApi;
import top.theillusivec4.curios.api.type.inventory.IDynamicStackHandler;

@EventBusSubscriber(modid = Styleoversubstance.MODID)
public final class FaceClothingMigration {
    private FaceClothingMigration() {}

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void moveFaceClothing(EntityJoinLevelEvent event) {
        if (event.getLevel().isClientSide || !(event.getEntity() instanceof LivingEntity entity)) return;

        CuriosApi.getCuriosInventory(entity).ifPresent(inventory -> {
            var head = inventory.getCurios().get("head");
            var face = inventory.getCurios().get("face");
            if (head == null || face == null) return;

            moveStacks(head.getStacks(), face.getStacks());
            moveStacks(head.getCosmeticStacks(), face.getCosmeticStacks());
        });
    }

    private static void moveStacks(IDynamicStackHandler head, IDynamicStackHandler face) {
        for (int source = 0; source < head.getSlots(); source++) {
            ItemStack stack = head.getStackInSlot(source);
            if (!stack.is(ModTags.Items.FACE) || stack.is(ModTags.Items.HEAD)) continue;

            for (int target = 0; target < face.getSlots(); target++) {
                if (!face.getStackInSlot(target).isEmpty() || !face.isItemValid(target, stack)
                        || stack.getCount() > face.getSlotLimit(target)) continue;

                head.setStackInSlot(source, ItemStack.EMPTY);
                face.setStackInSlot(target, stack);
                break;
            }
        }
    }
}
