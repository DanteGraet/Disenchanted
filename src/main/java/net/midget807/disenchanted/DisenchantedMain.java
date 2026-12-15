package net.midget807.disenchanted;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.midget807.disenchanted.event.DefaultItemComponentListener;
import net.midget807.disenchanted.event.DisenchantedItemComponentListener;
import net.midget807.disenchanted.event.LootTableListener;
import net.midget807.disenchanted.event.UseBlockListener;
import net.midget807.disenchanted.item.MaceCooldownEvents;
import net.midget807.disenchanted.item.RitualManager;
import net.midget807.disenchanted.registry.DisenchantedDamageTypes;
import net.midget807.disenchanted.registry.DisenchantedDataComponents;
import net.midget807.disenchanted.registry.DisenchantedEntities;
import net.midget807.disenchanted.registry.DisenchantedItemGroups;
import net.midget807.disenchanted.registry.DisenchantedItems;
import net.midget807.disenchanted.registry.DisenchantedMenus;
import net.midget807.disenchanted.registry.DisenchantedParticles;
import net.midget807.disenchanted.registry.DisenchantedRecipes;
import net.midget807.disenchanted.registry.DisenchantedRecipeBookCategories;
import net.midget807.disenchanted.registry.DisenchantedSounds;
import net.midget807.disenchanted.registry.DisenchantedStats;
import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DisenchantedMain implements ModInitializer {
	public static final String MOD_ID = "disenchanted";

	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		// This code runs as soon as Minecraft is in a mod-load-ready state.
		// However, some things (like resources) may still be uninitialized.
		// Proceed with mild caution.

		LOGGER.info("Hello Fabric world!");

		DisenchantedItems.registerModItems();
		DisenchantedItemGroups.registerModItemGroups();
		DisenchantedDataComponents.registerModDataComponents();
		DisenchantedStats.registerModStats();
		DisenchantedMenus.registerModMenus();
		DisenchantedRecipes.registerModRecipes();
		DisenchantedRecipeBookCategories.registerModRecipeCategories();
		DisenchantedEntities.registerModEntities();
		DisenchantedDamageTypes.registerModDamageTypes();
		DisenchantedParticles.registerModParticles();
		DisenchantedSounds.registerModSounds();

		DefaultItemComponentListener.execute();
		DisenchantedItemComponentListener.execute();
		UseBlockListener.execute();
		LootTableListener.execute();

		ServerLifecycleEvents.SERVER_STARTED.register(RitualManager::load);
		ServerTickEvents.END_SERVER_TICK.register(RitualManager::tick);

		MaceCooldownEvents.register();
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
