package net.midget807.disenchanted.jei;

import mezz.jei.api.recipe.types.IRecipeHolderType;
import mezz.jei.api.recipe.types.IRecipeType;
import net.midget807.disenchanted.DisenchantedMain;
import net.midget807.disenchanted.recipe.FletchingCraftingRecipe;
import net.midget807.disenchanted.recipe.FletchingRecipe;
import net.midget807.disenchanted.registry.DisenchantedRecipes;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeHolder;

public class JeiRecipeTypes {
    public static final IRecipeType<RecipeHolder<FletchingRecipe>> FLETCHING = create("fletching", FletchingRecipe.class);

    private static <R extends Recipe<?>> IRecipeType<RecipeHolder<R>> create(String name, Class<? extends R> recipeClass) {
        Identifier id = DisenchantedMain.id(name);
        @SuppressWarnings({"unchecked", "RedundantCast"})
        Class<? extends RecipeHolder<R>> holderClass = (Class<? extends RecipeHolder<R>>) (Object) RecipeHolder.class;
        return IRecipeType.create(id, holderClass);
    }
}
