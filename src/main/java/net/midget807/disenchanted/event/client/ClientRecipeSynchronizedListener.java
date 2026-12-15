package net.midget807.disenchanted.event.client;

import net.fabricmc.fabric.api.client.recipe.v1.sync.ClientRecipeSynchronizedEvent;
import net.midget807.disenchanted.jei.DisenchantedJeiPlugin;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.RecipeMap;

public class ClientRecipeSynchronizedListener {
    public static void execute() {
        ClientRecipeSynchronizedEvent.EVENT.register((client, recipes) -> {
            var recipeRegistries = new RegistrySetBuilder()
                    .add(
                            Registries.RECIPE,
                            context -> recipes.recipes()
                                    .forEach(recipe -> context.register(recipe.id(), recipe.value()))
                    )
                    .build(client.level.registryAccess());

            DisenchantedJeiPlugin.syncedRecipes = RecipeMap.create(recipeRegistries.lookupOrThrow(Registries.RECIPE));
        });
    }
}
