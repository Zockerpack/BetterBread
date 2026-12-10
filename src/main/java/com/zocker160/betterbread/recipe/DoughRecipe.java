package com.zocker160.betterbread.recipe;

import com.zocker160.betterbread.init.ModItems;
import net.minecraft.init.Items;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.item.crafting.ShapelessRecipes;
import net.minecraft.util.NonNullList;
import net.minecraft.util.ResourceLocation;

/**
 * Shapeless recipe: flour + water bucket + bowl -&gt; dough.
 *
 * The water bucket and the bowl are returned to the crafting grid intact
 * after crafting (the water acts as a catalyst and is not consumed), just
 * like the CraftTweaker script the original mod relied on.
 */
public class DoughRecipe extends ShapelessRecipes {

    public DoughRecipe() {
        super("betterbread:dough", new ItemStack(ModItems.DOUGH), createIngredients());
        setRegistryName(new ResourceLocation("betterbread", "dough"));
    }

    private static NonNullList<Ingredient> createIngredients() {
        // NonNullList.from() must not be used here: it treats its first argument as a
        // default element and only backs the list with the remaining arguments.
        NonNullList<Ingredient> ingredients = NonNullList.create();
        ingredients.add(Ingredient.fromStacks(new ItemStack(ModItems.FLOUR)));
        ingredients.add(Ingredient.fromStacks(new ItemStack(Items.WATER_BUCKET)));
        ingredients.add(Ingredient.fromStacks(new ItemStack(Items.BOWL)));
        return ingredients;
    }

    @Override
    public NonNullList<ItemStack> getRemainingItems(InventoryCrafting inventory) {
        NonNullList<ItemStack> remainingItems = super.getRemainingItems(inventory);
        for (int i = 0; i < remainingItems.size(); ++i) {
            ItemStack ingredient = inventory.getStackInSlot(i);
            // Note: vanilla/Forge sets a container item on water buckets (empty bucket),
            // so super.getRemainingItems() would already return an empty bucket here.
            // We override that unconditionally to hand the full bucket back.
            if (ingredient.getItem() == Items.WATER_BUCKET) {
                remainingItems.set(i, new ItemStack(Items.WATER_BUCKET));
            } else if (ingredient.getItem() == Items.BOWL) {
                remainingItems.set(i, new ItemStack(Items.BOWL));
            }
        }
        return remainingItems;
    }
}