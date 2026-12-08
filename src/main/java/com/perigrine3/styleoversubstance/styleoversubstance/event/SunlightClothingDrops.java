package com.perigrine3.styleoversubstance.styleoversubstance.event;

import com.perigrine3.styleoversubstance.styleoversubstance.Styleoversubstance;
import com.perigrine3.styleoversubstance.styleoversubstance.api.IStyleClothingItem;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.Mob;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import top.theillusivec4.curios.api.event.CurioDropsEvent;

@EventBusSubscriber(modid = Styleoversubstance.MODID)
public final class SunlightClothingDrops {
    private static final String SUNLIGHT_FIRE = Styleoversubstance.MODID + ":sunlight_fire";

    private SunlightClothingDrops() {}

    public static void markIgnition(Mob mob, int previousFireTicks) {
        if (!mob.level().isClientSide && mob.getRemainingFireTicks() > previousFireTicks) {
            mob.getPersistentData().putBoolean(SUNLIGHT_FIRE, true);
        }
    }

    public static void clearIfFireReplaced(Mob mob, int newFireTicks) {
        if (!mob.level().isClientSide && (newFireTicks <= 0 || newFireTicks > mob.getRemainingFireTicks())) {
            mob.getPersistentData().remove(SUNLIGHT_FIRE);
        }
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void removeSunlightDrops(CurioDropsEvent event) {
        if (event.getEntity() instanceof Mob mob && event.getSource().is(DamageTypes.ON_FIRE)
                && mob.getPersistentData().getBoolean(SUNLIGHT_FIRE)) {
            event.getDrops().removeIf(drop -> drop.getItem().getItem() instanceof IStyleClothingItem);
        }
    }
}
