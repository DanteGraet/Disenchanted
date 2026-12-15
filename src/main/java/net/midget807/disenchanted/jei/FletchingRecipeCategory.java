package net.midget807.disenchanted.jei;

import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.builder.IRecipeSlotBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.category.AbstractRecipeCategory;
import mezz.jei.api.recipe.category.IRecipeCategory;
import mezz.jei.api.recipe.types.IRecipeType;
import net.midget807.disenchanted.recipe.FletchingRecipe;
import net.midget807.disenchanted.recipe.FletchingRecipeInput;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.level.block.Blocks;
import org.jspecify.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;

import static net.midget807.disenchanted.jei.JeiRecipeTypes.FLETCHING;

public class FletchingRecipeCategory implements IRecipeCategory<RecipeHolder<FletchingRecipe>> {

    //private final IDrawable background;
    private final IDrawable icon;

    public FletchingRecipeCategory(IGuiHelper guiHelper) {
        //this.background = guiHelper.createDrawable();
        this.icon = guiHelper.createDrawableItemLike(Blocks.FLETCHING_TABLE);
    }

    @Override
    public IRecipeType<RecipeHolder<FletchingRecipe>> getRecipeType() {
        return FLETCHING;
    }

    @Override
    public Component getTitle() {
        return Component.translatable("category.disenchanted.fletching");
    }

    @Override
    public int getWidth() {
        return 136;
    }

    @Override
    public int getHeight() {
        return 30;
    }

    @Override
    public @Nullable IDrawable getIcon() {
        return icon;
    }

    @Override
    public void setRecipe(IRecipeLayoutBuilder builder, RecipeHolder<FletchingRecipe> recipeHolder, IFocusGroup focuses) {
        FletchingRecipe recipe = recipeHolder.value();

        builder.addInputSlot(1, 6).add(recipe.baseIngredient());
        builder.addInputSlot(19, 6).add(recipe.addition1Ingredient().orElse(Ingredient.of(Items.AIR)));
        builder.addInputSlot(37, 6).add(recipe.addition1Ingredient().orElse(Ingredient.of(Items.AIR)));

        builder.addOutputSlot(91, 6).add(recipe.assemble(new FletchingRecipeInput(
                new ItemStack(recipe.baseIngredient().getSingleItem().get().value()),
                new ItemStack(recipe.baseIngredient().getSingleItem().orElse(Holder.direct(Items.AIR)).value()),
                new ItemStack(recipe.baseIngredient().getSingleItem().orElse(Holder.direct(Items.AIR)).value())
        )));
    }

    @Override
    public void draw(RecipeHolder<FletchingRecipe> recipe, IRecipeSlotsView recipeSlotsView, GuiGraphicsExtractor guiGraphics, double mouseX, double mouseY) {
        // this.background.draw();
    }
}
