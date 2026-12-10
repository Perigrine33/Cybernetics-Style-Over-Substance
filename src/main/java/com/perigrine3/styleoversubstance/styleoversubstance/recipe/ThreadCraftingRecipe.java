package com.perigrine3.styleoversubstance.styleoversubstance.recipe;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.perigrine3.styleoversubstance.styleoversubstance.item.ModItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.CustomRecipe;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.Level;

public final class ThreadCraftingRecipe extends CustomRecipe {
    public static final int GARMENT_STRING_COST = 5;

    private final Ingredient ingredient;
    private final int stringCount;
    private final boolean allowSpool;
    private final ItemStack result;

    private ThreadCraftingRecipe(Ingredient ingredient, int stringCount, boolean allowSpool, ItemStack result) {
        super(CraftingBookCategory.MISC);
        this.ingredient = ingredient;
        this.stringCount = stringCount;
        this.allowSpool = allowSpool;
        this.result = result;
    }

    public static boolean isThread(ItemStack stack) {
        return stack.is(Items.STRING) || stack.is(ModItems.THREAD_SPOOL.get());
    }

    public static int garmentThreadCost(ItemStack stack) {
        return stack.is(ModItems.THREAD_SPOOL.get()) ? 1 : GARMENT_STRING_COST;
    }

    public int ingredientCost(ItemStack stack) {
        return stack.is(Items.STRING) ? stringCount : 1;
    }

    public int stringCount() {
        return stringCount;
    }

    @Override
    public boolean matches(CraftingInput input, Level level) {
        if (input.ingredientCount() != 2) return false;

        boolean foundIngredient = false;
        boolean foundThread = false;
        for (ItemStack stack : input.items()) {
            if (stack.isEmpty()) continue;
            if (!foundThread && ((stack.is(Items.STRING) && stack.getCount() >= stringCount)
                    || (allowSpool && stack.is(ModItems.THREAD_SPOOL.get())))) {
                foundThread = true;
            } else if (!foundIngredient && ingredient.test(stack)) {
                foundIngredient = true;
            } else {
                return false;
            }
        }
        return foundIngredient && foundThread;
    }

    @Override
    public ItemStack assemble(CraftingInput input, HolderLookup.Provider registries) {
        return result.copy();
    }

    @Override
    public ItemStack getResultItem(HolderLookup.Provider registries) {
        return result.copy();
    }

    @Override
    public boolean canCraftInDimensions(int width, int height) {
        return width * height >= 2;
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return ModRecipes.THREAD_CRAFTING_SERIALIZER.get();
    }

    public static final class Serializer implements RecipeSerializer<ThreadCraftingRecipe> {
        private static final MapCodec<ThreadCraftingRecipe> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
                Ingredient.CODEC_NONEMPTY.fieldOf("ingredient").forGetter(recipe -> recipe.ingredient),
                Codec.intRange(1, 64).fieldOf("string_count").forGetter(recipe -> recipe.stringCount),
                Codec.BOOL.optionalFieldOf("allow_spool", false).forGetter(recipe -> recipe.allowSpool),
                ItemStack.STRICT_CODEC.fieldOf("result").forGetter(recipe -> recipe.result)
        ).apply(instance, ThreadCraftingRecipe::new));

        private static final StreamCodec<RegistryFriendlyByteBuf, ThreadCraftingRecipe> STREAM_CODEC = StreamCodec.composite(
                Ingredient.CONTENTS_STREAM_CODEC, recipe -> recipe.ingredient,
                ByteBufCodecs.VAR_INT, recipe -> recipe.stringCount,
                ByteBufCodecs.BOOL, recipe -> recipe.allowSpool,
                ItemStack.STREAM_CODEC, recipe -> recipe.result,
                ThreadCraftingRecipe::new);

        @Override
        public MapCodec<ThreadCraftingRecipe> codec() {
            return CODEC;
        }

        @Override
        public StreamCodec<RegistryFriendlyByteBuf, ThreadCraftingRecipe> streamCodec() {
            return STREAM_CODEC;
        }
    }
}
