package com.perigrine3.styleoversubstance.styleoversubstance.event;

import com.perigrine3.styleoversubstance.styleoversubstance.Styleoversubstance;
import com.perigrine3.styleoversubstance.styleoversubstance.api.IStyleClothingItem;
import com.perigrine3.styleoversubstance.styleoversubstance.item.ModItems;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingDropsEvent;
import net.neoforged.neoforge.event.entity.player.ItemEntityPickupEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent.ItemCraftedEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import top.theillusivec4.curios.api.CuriosApi;
import top.theillusivec4.curios.api.event.CurioChangeEvent;

@EventBusSubscriber(modid = Styleoversubstance.MODID)
public final class ClothingAdvancements {
    private static final String MOB_CLOTHING_DROP = Styleoversubstance.MODID + ":mob_clothing_drop";
    private static final String CRITERION = "earned";
    private static final int SIGHT_RANGE = 24;
    private static final double SIGHT_CONE = Math.cos(Math.toRadians(45));
    private static final ResourceLocation THRIFTING = id("thrifting_is_fun");
    private static final ResourceLocation CYBER_DRIP = id("cyber_drip");
    private static final ResourceLocation STYLISH = id("stylish");
    private static final ResourceLocation RULE_OF_COOL = id("the_rule_of_cool");

    private ClothingAdvancements() {}

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void markMobClothingDrops(LivingDropsEvent event) {
        if (!(event.getEntity() instanceof Mob)) return;

        for (ItemEntity drop : event.getDrops()) {
            if (drop.getItem().getItem() instanceof IStyleClothingItem) {
                drop.getPersistentData().putBoolean(MOB_CLOTHING_DROP, true);
            }
        }
    }

    public static boolean isMobClothingDrop(ItemEntity item) {
        return item.getPersistentData().getBoolean(MOB_CLOTHING_DROP);
    }

    @SubscribeEvent
    public static void onPickup(ItemEntityPickupEvent.Post event) {
        if (event.getPlayer() instanceof ServerPlayer player
                && isMobClothingDrop(event.getItemEntity())
                && event.getOriginalStack().getItem() instanceof IStyleClothingItem
                && event.getOriginalStack().getCount() > event.getCurrentStack().getCount()) {
            award(player, THRIFTING);
        }
    }

    @SubscribeEvent
    public static void onCraft(ItemCraftedEvent event) {
        if (event.getEntity() instanceof ServerPlayer player
                && event.getCrafting().getItem() instanceof IStyleClothingItem) {
            craftedGarment(player);
        }
    }

    public static void craftedGarment(ServerPlayer player) {
        award(player, STYLISH);
    }

    @SubscribeEvent
    public static void onEquipGlasses(CurioChangeEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer player) || !event.getIdentifier().equals("face")) return;

        var stack = event.getTo();
        if (stack.is(ModItems.VISOR1.get()) || stack.is(ModItems.GLASSES1.get())
                || stack.is(ModItems.GLASSES2.get()) || stack.is(ModItems.MONOVISOR.get())) {
            award(player, RULE_OF_COOL);
        }
    }

    @SubscribeEvent
    public static void onLookAtMob(PlayerTickEvent.Post event) {
        if (!(event.getEntity() instanceof ServerPlayer player)
                || player.isSpectator() || player.tickCount % 5 != 0) return;

        AdvancementHolder advancement = player.server.getAdvancements().get(CYBER_DRIP);
        if (advancement == null || player.getAdvancements().getOrStartProgress(advancement).isDone()) return;

        Vec3 eyes = player.getEyePosition();
        Vec3 view = player.getLookAngle();
        for (Mob mob : player.serverLevel().getEntitiesOfClass(Mob.class, player.getBoundingBox().inflate(SIGHT_RANGE))) {
            if (!mob.isAlive() || mob.isInvisibleTo(player)) continue;

            Vec3 direction = mob.getBoundingBox().getCenter().subtract(eyes);
            if (direction.lengthSqr() > SIGHT_RANGE * SIGHT_RANGE || direction.normalize().dot(view) < SIGHT_CONE) continue;
            boolean clothed = CuriosApi.getCuriosInventory(mob)
                    .flatMap(inventory -> inventory.findFirstCurio(stack -> stack.getItem() instanceof IStyleClothingItem))
                    .isPresent();
            if (clothed && player.hasLineOfSight(mob)) {
                player.getAdvancements().award(advancement, CRITERION);
                return;
            }
        }
    }

    private static void award(ServerPlayer player, ResourceLocation id) {
        AdvancementHolder advancement = player.server.getAdvancements().get(id);
        if (advancement != null) player.getAdvancements().award(advancement, CRITERION);
    }

    private static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID, path);
    }
}
