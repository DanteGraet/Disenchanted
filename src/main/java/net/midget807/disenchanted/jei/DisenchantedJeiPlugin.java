package net.midget807.disenchanted.jei;

import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.constants.VanillaTypes;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.registration.IRecipeCatalystRegistration;
import mezz.jei.api.registration.IRecipeCategoryRegistration;
import mezz.jei.api.registration.IRecipeRegistration;
import mezz.jei.api.runtime.IIngredientManager;
import mezz.jei.api.runtime.IJeiRuntime;
import net.fabricmc.fabric.api.client.recipe.v1.sync.ClientRecipeSynchronizedEvent;
import net.fabricmc.fabric.api.recipe.v1.sync.SynchronizedRecipes;
import net.fabricmc.fabric.impl.recipe.sync.SynchronizedRecipesImpl;
import net.midget807.disenchanted.DisenchantedMain;
import net.midget807.disenchanted.registry.DisenchantedRecipes;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeInput;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.block.Blocks;

import java.util.ArrayList;
import java.util.List;

import static net.midget807.disenchanted.jei.JeiRecipeTypes.FLETCHING;

@JeiPlugin
public class DisenchantedJeiPlugin implements IModPlugin {
    public static SynchronizedRecipes syncedRecipes = SynchronizedRecipesImpl.EMPTY;

    public DisenchantedJeiPlugin() {
        ClientRecipeSynchronizedEvent.EVENT.register((client, recipes) -> syncedRecipes = recipes);
    }

    @Override
    public Identifier getPluginUid() {
        return DisenchantedMain.id("jei_plugin");
    }

    @Override
    public void onRuntimeAvailable(IJeiRuntime jeiRuntime) {
        IModPlugin.super.onRuntimeAvailable(jeiRuntime);
        IIngredientManager ingredientManager = jeiRuntime.getIngredientManager();

        List<ItemStack> hiddenStacks = new ArrayList<>();
        JeiLists.getHiddenItems().forEach(item -> hiddenStacks.add(new ItemStack(item)));
        ingredientManager.removeIngredientsAtRuntime(VanillaTypes.ITEM_STACK, hiddenStacks);

        List<ItemStack> shownStacks = new ArrayList<>();
        JeiLists.getShownItems().forEach(item -> shownStacks.add(new ItemStack(item)));
        ingredientManager.addIngredientsAtRuntime(VanillaTypes.ITEM_STACK, shownStacks);
    }

    @Override
    public void registerCategories(IRecipeCategoryRegistration registration) {
        IGuiHelper guiHelper = registration.getJeiHelpers().getGuiHelper();
        registration.addRecipeCategories(new FletchingRecipeCategory(guiHelper));
    }

    @Override
    public void registerRecipes(IRecipeRegistration registration) {
        registration.addRecipes(FLETCHING, this.getRecipes(syncedRecipes, DisenchantedRecipes.FLETCHING_TYPE));
    }

    private <I extends RecipeInput, T extends Recipe<I>> List<RecipeHolder<T>> getRecipes(SynchronizedRecipes syncedRecipes, RecipeType<T> type) {
        return (List) syncedRecipes.getAllOfType(type);
    }

    @Override
    public void registerRecipeCatalysts(IRecipeCatalystRegistration registration) {
        registration.addCraftingStation(FLETCHING, Blocks.FLETCHING_TABLE);
    }
}
