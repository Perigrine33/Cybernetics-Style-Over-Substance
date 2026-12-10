package com.perigrine3.styleoversubstance.styleoversubstance.event;

import com.perigrine3.createcybernetics.entity.ModEntities;
import com.perigrine3.styleoversubstance.styleoversubstance.Styleoversubstance;
import com.perigrine3.styleoversubstance.styleoversubstance.api.GarmentData;
import com.perigrine3.styleoversubstance.styleoversubstance.api.IStyleClothingItem;
import com.perigrine3.styleoversubstance.styleoversubstance.item.ModItems;
import com.perigrine3.styleoversubstance.styleoversubstance.util.ModTags;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.DyeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.FinalizeSpawnEvent;
import top.theillusivec4.curios.api.CuriosApi;
import top.theillusivec4.curios.api.event.CurioDropsEvent;

import java.time.MonthDay;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.List;

@EventBusSubscriber(modid = Styleoversubstance.MODID)
public final class ZombieClothingEvents {
    private static final List<TagKey<Item>> CLOTHING_SLOTS = List.of(
            ModTags.Items.HEAD, ModTags.Items.FACE, ModTags.Items.NECKLACE, ModTags.Items.BACK,
            ModTags.Items.BODY, ModTags.Items.PANTS, ModTags.Items.FEET);

    private static final DyeColor[] DYES = DyeColor.values();

    private ZombieClothingEvents() {}

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void dressMob(FinalizeSpawnEvent event) {
        var mob = event.getEntity();
        var type = mob.getType();
        if (event.isSpawnCancelled() || (type != EntityType.ZOMBIE && type != EntityType.SKELETON
                && type != ModEntities.CYBERZOMBIE.get() && type != ModEntities.CYBERSKELETON.get())) return;

        var random = mob.getRandom();
        if (random.nextFloat() < 0.65F) return;

        MonthDay today = MonthDay.now(ZoneOffset.UTC);
        CuriosApi.getCuriosInventory(mob).ifPresent(inventory -> {
            List<ClothingSlot> available = new ArrayList<>();
            for (TagKey<Item> tag : CLOTHING_SLOTS) {
                String identifier = tag.location().getPath();
                var slot = inventory.getStacksHandler(identifier).orElse(null);
                if (slot == null || slot.getSlots() == 0 || !slot.getStacks().getStackInSlot(0).isEmpty()) continue;

                List<Item> items = BuiltInRegistries.ITEM.getTag(tag).stream().flatMap(holders -> holders.stream())
                        .map(Holder::value)
                        .filter(item -> item instanceof IStyleClothingItem && item != ModItems.PUNKLIN_JACKET.get())
                        .filter(item -> ModItems.isClothingInSeason(item, today))
                        .toList();
                if (!items.isEmpty()) available.add(new ClothingSlot(identifier, items));
            }

            int count = Math.min(1 + random.nextInt(3), available.size());
            for (int i = 0; i < count; i++) {
                ClothingSlot slot = available.remove(random.nextInt(available.size()));
                Item item = slot.items().get(random.nextInt(slot.items().size()));
                ItemStack garment = new ItemStack(item);
                dyeGarment(garment, random);
                inventory.setEquippedCurio(slot.identifier(), 0, garment);
            }
        });
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void filterHolidayDrops(CurioDropsEvent event) {
        if (!(event.getEntity() instanceof Mob)) return;

        MonthDay today = MonthDay.now(ZoneOffset.UTC);
        event.getDrops().removeIf(drop -> {
            Item item = drop.getItem().getItem();
            return !ModItems.isClothingInSeason(item, today)
                    || !event.isRecentlyHit() && ModItems.isHolidayClothing(item);
        });
    }

    private static void dyeGarment(ItemStack garment, RandomSource random) {
        if (!garment.is(ModTags.Items.PRIMARY_DYE_CLOTHING) || random.nextFloat() >= 0.70F) return;

        int primary = random.nextInt(DYES.length);
        GarmentData.applyPrimaryDye(garment, new ItemStack(DyeItem.byColor(DYES[primary])));

        if (garment.is(ModTags.Items.SECONDARY_DYE_CLOTHING) && random.nextBoolean()) {
            int secondary = random.nextInt(DYES.length - 1);
            if (secondary >= primary) secondary++;
            GarmentData.applySecondaryDye(garment, new ItemStack(DyeItem.byColor(DYES[secondary])));
        }
    }

    private record ClothingSlot(String identifier, List<Item> items) {}
}
