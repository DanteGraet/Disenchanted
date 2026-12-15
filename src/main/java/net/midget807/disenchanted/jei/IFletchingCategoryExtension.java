package net.midget807.disenchanted.jei;

import mezz.jei.api.gui.builder.IIngredientAcceptor;
import mezz.jei.api.gui.ingredient.IRecipeSlotDrawable;
import mezz.jei.api.recipe.IFocusGroup;
import net.midget807.disenchanted.recipe.FletchingRecipe;
import net.minecraft.resources.Identifier;
import org.jspecify.annotations.Nullable;

import java.util.List;

public interface IFletchingCategoryExtension<R extends FletchingRecipe> {

    <T extends IIngredientAcceptor<T>> void setBaseIngredient(R recipe, T ingredientAcceptor);

    <T extends IIngredientAcceptor<T>> void setAddition1Ingredient(R recipe, T ingredientAcceptor);

    <T extends IIngredientAcceptor<T>> void setAddition2Ingredient(R recipe, T ingredientAcceptor);

    default <T extends IIngredientAcceptor<T>> void setOutput(R recipe, T ingredientAcceptor) {

    }

    default @Nullable List<Identifier> getSourceRecipeIds(R recipe) {
        return null;
    }

    default void onDisplayedIngredientUpdate(R recipe, IRecipeSlotDrawable baseSlot, IRecipeSlotDrawable addition1Slot, IRecipeSlotDrawable addition2Slot, IRecipeSlotDrawable outputSlot, IFocusGroup focuses) {

    }
}
