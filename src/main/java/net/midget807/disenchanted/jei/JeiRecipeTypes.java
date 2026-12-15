package net.midget807.disenchanted.jei;

import mezz.jei.api.recipe.types.IRecipeHolderType;
import mezz.jei.api.recipe.types.IRecipeType;
import net.midget807.disenchanted.DisenchantedMain;
import net.midget807.disenchanted.recipe.FletchingRecipe;
import net.midget807.disenchanted.registry.DisenchantedRecipes;
import net.minecraft.world.item.crafting.RecipeHolder;

public class JeiRecipeTypes {
    public static final IRecipeType<RecipeHolder<FletchingRecipe>> FLETCHING = IRecipeHolderType.create(DisenchantedRecipes.FLETCHING_TYPE);
}
