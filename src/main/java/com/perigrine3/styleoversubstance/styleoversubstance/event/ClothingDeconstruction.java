package com.perigrine3.styleoversubstance.styleoversubstance.event;

import com.perigrine3.createcybernetics.recipe.EngineeringDeconstructRecipe;
import com.perigrine3.styleoversubstance.styleoversubstance.Styleoversubstance;
import com.perigrine3.styleoversubstance.styleoversubstance.api.IStyleClothingItem;
import com.perigrine3.styleoversubstance.styleoversubstance.component.ModDataComponents;
import com.perigrine3.styleoversubstance.styleoversubstance.item.ModItems;
import com.perigrine3.styleoversubstance.styleoversubstance.recipe.garment_table.GarmentTableRecipe;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.ShapedRecipe;
import net.minecraft.world.item.crafting.ShapelessRecipe;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.crafting.DataComponentIngredient;
import net.neoforged.neoforge.event.OnDatapackSyncEvent;
import net.neoforged.neoforge.event.server.ServerAboutToStartEvent;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@EventBusSubscriber(modid = Styleoversubstance.MODID)
public final class ClothingDeconstruction {
    @SubscribeEvent
    public static void onStart(ServerAboutToStartEvent event) {
        generate(event.getServer());
    }

    @SubscribeEvent
    public static void onSync(OnDatapackSyncEvent event) {
        // A global sync follows a reload. Individual player joins reuse the server recipes.
        if (event.getPlayer() == null) generate(event.getPlayerList().getServer());
    }

    private record Garment(ResourceLocation id, ItemStack result, List<Ingredient> ingredients) {}

    private static void generate(MinecraftServer server) {
        var manager = server.getRecipeManager();
        var recipes = new ArrayList<>(manager.getRecipes());
        var ids = new HashSet<ResourceLocation>();
        var covered = new ArrayList<Ingredient>();
        var garments = new ArrayList<Garment>();
        for (var holder : recipes) {
            ids.add(holder.id());
            if (holder.value() instanceof EngineeringDeconstructRecipe recipe) {
                covered.addAll(recipe.inputs());
            } else if (holder.value() instanceof GarmentTableRecipe
                    || holder.value() instanceof ShapedRecipe || holder.value() instanceof ShapelessRecipe) {
                var result = holder.value().getResultItem(server.registryAccess());
                if (result.getItem() instanceof IStyleClothingItem) {
                    garments.add(new Garment(holder.id(), result, holder.value().getIngredients()));
                }
            }
        }

        // Prefer more specific custom stacks when multiple designs share an item.
        garments.sort(Comparator.<Garment>comparingInt(g -> g.result().getComponents().size())
                .reversed().thenComparing(Garment::id));
        for (var garment : garments) {
            ItemStack result = garment.result();
            boolean custom = result.is(ModItems.CUSTOM_CLOTHING.get());
            if (custom && !result.has(ModDataComponents.DATAPACK_CLOTHING.get())) continue;
            if (covered.stream().anyMatch(input -> input.test(result))) continue;

            var outputs = salvage(garment);
            if (outputs.isEmpty()) continue;
            var id = ResourceLocation.fromNamespaceAndPath(Styleoversubstance.MODID,
                    "deconstruction/" + garment.id().getNamespace() + "/" + garment.id().getPath());
            if (!ids.add(id)) continue;
            var inputs = new ArrayList<Ingredient>();
            inputs.add(custom ? DataComponentIngredient.of(false, result) : Ingredient.of(result.getItem()));
            if (result.is(ModItems.TIE.get()) && covered.stream().noneMatch(
                    input -> input.test(ModItems.MESSY_TIE.get().getDefaultInstance()))) {
                inputs.add(Ingredient.of(ModItems.MESSY_TIE.get()));
            }
            recipes.add(new RecipeHolder<>(id, new EngineeringDeconstructRecipe(inputs, outputs)));
            covered.addAll(inputs);
        }
        if (recipes.size() != manager.getRecipes().size()) manager.replaceRecipes(recipes);
    }

    private static List<ItemStack> salvage(Garment garment) {
        int batchSize = garment.result().getCount();
        Map<Item, Integer> counts = new LinkedHashMap<>();
        for (Ingredient ingredient : garment.ingredients()) {
            if (ingredient.isEmpty()) continue;
            var choices = ingredient.getItems();
            // The finished garment doesn't record which tag member was used.
            if (choices.length == 1 && !choices[0].is(Items.BARRIER)
                    && !choices[0].hasCraftingRemainingItem()) {
                counts.merge(choices[0].getItem(), 1, Integer::sum);
            } else if (ingredient.test(Items.GLASS_PANE.getDefaultInstance())) {
                counts.merge(Items.GLASS_PANE, 1, Integer::sum);
            }
        }
        // The table rolls 1..count independently for each of its six output slots.
        return counts.entrySet().stream()
                .sorted(Map.Entry.<Item, Integer>comparingByValue().reversed())
                .limit(6)
                .map(entry -> new ItemStack(entry.getKey(), Math.min(entry.getKey().getDefaultInstance().getMaxStackSize(),
                        entry.getValue() / batchSize / 2)))
                .filter(stack -> !stack.isEmpty()).toList();
    }
}
