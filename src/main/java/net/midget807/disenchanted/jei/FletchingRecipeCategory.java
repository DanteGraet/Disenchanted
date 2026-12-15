package net.midget807.disenchanted.jei;

import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.builder.IRecipeSlotBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.gui.ingredient.IRecipeSlotDrawable;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.gui.widgets.IRecipeExtrasBuilder;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.category.AbstractRecipeCategory;
import mezz.jei.api.recipe.category.IRecipeCategory;
import mezz.jei.api.recipe.types.IRecipeType;
import net.midget807.disenchanted.recipe.FletchingCraftingRecipe;
import net.midget807.disenchanted.recipe.FletchingRecipe;
import net.midget807.disenchanted.recipe.FletchingRecipeInput;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.util.context.ContextMap;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.SmithingRecipe;
import net.minecraft.world.level.block.Blocks;
import org.jspecify.annotations.Nullable;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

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
        return 108;
    }

    @Override
    public int getHeight() {
        return 28;
    }

    @Override
    public @Nullable IDrawable getIcon() {
        return icon;
    }

    @Override
    public void setRecipe(IRecipeLayoutBuilder builder, RecipeHolder<FletchingRecipe> recipeHolder, IFocusGroup focuses) {
        FletchingRecipe recipe = recipeHolder.value();

        if (recipe instanceof FletchingCraftingRecipe fcr) {
            IRecipeSlotBuilder base = builder.addInputSlot(1, 6)
                    .setStandardSlotBackground();
            base.add(fcr.base);

            IRecipeSlotBuilder add1 = builder.addInputSlot(19, 6)
                    .setStandardSlotBackground();
            fcr.addition1.ifPresent(add1::add);

            IRecipeSlotBuilder add2 = builder.addInputSlot(37, 6)
                    .setStandardSlotBackground();
            fcr.addition2.ifPresent(add2::add);

            IRecipeSlotBuilder output = builder.addOutputSlot(91, 6)
                    .setStandardSlotBackground();

            ContextMap contextMap = output.getContextMap();
            Ingredient baseIngredient = recipe.baseIngredient();
            Optional<Ingredient> add1Ingredient = recipe.addition1Ingredient();
            Optional<Ingredient> add2Ingredient = recipe.addition2Ingredient();

            List<ItemStack> baseStacks = baseIngredient.display().resolveForStacks(contextMap);
            if (baseStacks.isEmpty()) {
                baseStacks = List.of(ItemStack.EMPTY);
            }

            List<ItemStack> add1Stacks = add1Ingredient.map(i -> i.display().resolveForStacks(contextMap)).orElse(List.of(ItemStack.EMPTY));
            if (add1Stacks.isEmpty()) {
                add1Stacks = List.of(ItemStack.EMPTY);
            }

            ItemStack add2Stack = add2Ingredient.map(i -> i.display().resolveForFirstStack(contextMap)).orElse(ItemStack.EMPTY);

            for (ItemStack baseStack : baseStacks) {
                for (ItemStack add1Stack : add1Stacks) {
                    FletchingRecipeInput recipeInput = new FletchingRecipeInput(baseStack, add1Stack, add2Stack);
                    ItemStack outputStack = recipe.assemble(recipeInput);
                    output.add(outputStack);
                }
            }
        }
    }

    @Override
    public void createRecipeExtras(IRecipeExtrasBuilder builder, RecipeHolder<FletchingRecipe> recipe, IFocusGroup focuses) {
        builder.addRecipeArrowWidget().setPosition(61, 6);
    }
}
