package net.midget807.disenchanted.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricAdvancementProvider;
import net.midget807.disenchanted.DisenchantedMain;
import net.midget807.disenchanted.registry.DisenchantedItems;
import net.midget807.disenchanted.util.DisenchantedTags;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.advancements.AdvancementType;
import net.minecraft.advancements.predicates.ItemPredicate;
import net.minecraft.advancements.triggers.ChangeDimensionTrigger;
import net.minecraft.advancements.triggers.InventoryChangeTrigger;
import net.minecraft.client.Minecraft;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;

import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;

public class DisenchantedAdvancementProvider extends FabricAdvancementProvider {

    public DisenchantedAdvancementProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(output, registryLookup);
    }

    @Override
    public void generateAdvancement(HolderLookup.Provider registryLookup, Consumer<AdvancementHolder> output) {
        var items = registryLookup.lookupOrThrow(Registries.ITEM);
        var blocks = registryLookup.lookupOrThrow(Registries.BLOCK);

        generateMythicsAdvancements(items, blocks, output);
        generateProgressionAdvancements(items, blocks, output);

        overrideVanillaStoryAdvancements(registryLookup, output);

    }

    private void generateMythicsAdvancements(HolderLookup.RegistryLookup<Item> items, HolderLookup.RegistryLookup<Block> blocks, Consumer<AdvancementHolder> output) {
        AdvancementHolder root = Advancement.Builder.advancement()
                .rootDisplay(
                        DisenchantedItems.CRYSTALLISED_AFFINITY,
                        Component.translatable("advancements.disenchanted.mythics.root.title"),
                        Component.translatable("advancements.disenchanted.mythics.root.description"),
                        DisenchantedMain.id("gui/advancements/background/mythics"),
                        AdvancementType.TASK,
                        false,
                        false,
                        false
                )
                .addCriterion("has_amethyst", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(items, Items.AMETHYST_SHARD)))
                .save(output, DisenchantedMain.id("mythics/root"));

        AdvancementHolder draconian_edge = Advancement.Builder.advancement()
                .parent(root)
                .display(
                        DisenchantedItems.DRACONIAN_EDGE,
                        Component.translatable("advancements.disenchanted.mythics.draconian_edge.title"),
                        Component.translatable("advancements.disenchanted.mythics.draconian_edge.description"),
                        AdvancementType.CHALLENGE,
                        true,
                        true,
                        false
                )
                .addCriterion("has_draconian_edge", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(items, DisenchantedItems.DRACONIAN_EDGE)))
                .save(output, DisenchantedMain.id("mythics/draconian_edge"));

        AdvancementHolder scylla = Advancement.Builder.advancement()
                .parent(root)
                .display(
                        DisenchantedItems.SCYLLA,
                        Component.translatable("advancements.disenchanted.mythics.scylla.title"),
                        Component.translatable("advancements.disenchanted.mythics.scylla.description"),
                        AdvancementType.CHALLENGE,
                        true,
                        true,
                        false
                )
                .addCriterion("has_scylla", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(items, DisenchantedItems.SCYLLA)))
                .save(output, DisenchantedMain.id("mythics/scylla"));

        AdvancementHolder sky_fracture = Advancement.Builder.advancement()
                .parent(root)
                .display(
                        DisenchantedItems.SKY_FRACTURE,
                        Component.translatable("advancements.disenchanted.mythics.sky_fracture.title"),
                        Component.translatable("advancements.disenchanted.mythics.sky_fracture.description"),
                        AdvancementType.CHALLENGE,
                        true,
                        true,
                        false
                )
                .addCriterion("has_sky_fracture", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(items, DisenchantedItems.SKY_FRACTURE)))
                .save(output, DisenchantedMain.id("mythics/sky_fracture"));
    }

    private void generateProgressionAdvancements(HolderLookup.RegistryLookup<Item> items, HolderLookup.RegistryLookup<Block> blocks, Consumer<AdvancementHolder> output) {
        AdvancementHolder root = Advancement.Builder.advancement()
                .rootDisplay(
                        Items.CRAFTING_TABLE,
                        Component.translatable("advancements.disenchanted.progression.root.title"),
                        Component.translatable("advancements.disenchanted.progression.root.description"),
                        DisenchantedMain.id("gui/advancements/background/progression"),
                        AdvancementType.TASK,
                        false,
                        false,
                        false
                )
                .addCriterion("has_crafting_table", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(items, Items.CRAFTING_TABLE)))
                .save(output, DisenchantedMain.id("progression/root"));

        AdvancementHolder stone_age = Advancement.Builder.advancement()
                .parent(root)
                .display(
                        Items.STONE_PICKAXE,
                        Component.translatable("advancements.disenchanted.progression.stone_age.title"),
                        Component.translatable("advancements.disenchanted.progression.stone_age.description"),
                        AdvancementType.TASK,
                        true,
                        true,
                        false
                )
                .addCriterion("get_stone", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(items, ItemTags.STONE_TOOL_MATERIALS)))
                .save(output, DisenchantedMain.id("progression/stone_age"));

        AdvancementHolder iron_age = Advancement.Builder.advancement()
                .parent(stone_age)
                .display(
                        Items.IRON_INGOT,
                        Component.translatable("advancements.disenchanted.progression.iron_age.title"),
                        Component.translatable("advancements.disenchanted.progression.iron_age.description"),
                        AdvancementType.TASK,
                        true,
                        true,
                        false
                )
                .addCriterion("get_iron", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(items, Items.IRON_INGOT)))
                .save(output, DisenchantedMain.id("progression/iron_age"));

        AdvancementHolder rudimentary_armour = Advancement.Builder.advancement()
                .parent(iron_age)
                .display(
                        Items.CHAINMAIL_CHESTPLATE,
                        Component.translatable("advancements.disenchanted.progression.rudimentary_armour.title"),
                        Component.translatable("advancements.disenchanted.progression.rudimentary_armour.description"),
                        AdvancementType.TASK,
                        true,
                        true,
                        false
                )
                .addCriterion("get_chainmail_armour", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(items, DisenchantedTags.Items.CHAINMAIL_ARMOR)))
                .save(output, DisenchantedMain.id("progression/rudimentary_armour"));

        AdvancementHolder decent_tools = Advancement.Builder.advancement()
                .parent(iron_age)
                .display(
                        Items.IRON_PICKAXE,
                        Component.translatable("advancements.disenchanted.progression.decent_tools.title"),
                        Component.translatable("advancements.disenchanted.progression.decent_tools.description"),
                        AdvancementType.TASK,
                        true,
                        true,
                        false
                )
                .addCriterion("get_iron_tool", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(items, Items.IRON_PICKAXE))) //yes this is meant to be a pickaxe and not any iron tool
                .save(output, DisenchantedMain.id("progression/decent_tools"));

        AdvancementHolder diamonds = Advancement.Builder.advancement()
                .parent(decent_tools)
                .display(
                        Items.DIAMOND,
                        Component.translatable("advancements.disenchanted.progression.diamonds.title"),
                        Component.translatable("advancements.disenchanted.progression.diamonds.description"),
                        AdvancementType.TASK,
                        true,
                        true,
                        false
                )
                .addCriterion("get_diamond", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(items, Items.DIAMOND)))
                .save(output, DisenchantedMain.id("progression/diamonds"));

        AdvancementHolder improved_armour = Advancement.Builder.advancement()
                .parent(diamonds)
                .display(
                        Items.IRON_CHESTPLATE,
                        Component.translatable("advancements.disenchanted.progression.improved_armour.title"),
                        Component.translatable("advancements.disenchanted.progression.improved_armour.description"),
                        AdvancementType.TASK,
                        true,
                        true,
                        false
                )
                .addCriterion("get_iron_armour", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(items, DisenchantedTags.Items.IRON_ARMOR)))
                .save(output, DisenchantedMain.id("progression/improved_armour"));

        AdvancementHolder the_underworld = Advancement.Builder.advancement()
                .parent(decent_tools)
                .display(
                        Items.FLINT_AND_STEEL,
                        Component.translatable("advancements.disenchanted.progression.the_underworld.title"),
                        Component.translatable("advancements.disenchanted.progression.the_underworld.description"),
                        AdvancementType.TASK,
                        true,
                        true,
                        false
                )
                .addCriterion("entered_nether", ChangeDimensionTrigger.TriggerInstance.changedDimensionTo(Level.NETHER))
                .save(output, DisenchantedMain.id("progression/the_underworld"));

        AdvancementHolder hidden_in_the_depths = Advancement.Builder.advancement()
                .parent(the_underworld)
                .display(
                        Items.NETHERITE_SCRAP,
                        Component.translatable("advancements.nether.obtain_ancient_debris.title"),
                        Component.translatable("advancements.nether.obtain_ancient_debris.description"),
                        AdvancementType.TASK,
                        true,
                        true,
                        false
                )
                .addCriterion("obtained_debris",InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(items, Items.ANCIENT_DEBRIS)))
                .save(output, DisenchantedMain.id("progression/hidden_in_the_depths"));

        AdvancementHolder overworld_tablet = Advancement.Builder.advancement()
                .parent(improved_armour)
                .display(
                        DisenchantedItems.OVERWORLD_TABLET,
                        Component.translatable("advancements.disenchanted.progression.overworld_tablet.title"),
                        Component.translatable("advancements.disenchanted.progression.overworld_tablet.description"),
                        AdvancementType.GOAL,
                        true,
                        true,
                        false
                )
                .addCriterion("get_overworld_tablet", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(items, DisenchantedItems.OVERWORLD_TABLET)))
                .save(output, DisenchantedMain.id("progression/overworld_tablet"));

        AdvancementHolder underworld_tablet = Advancement.Builder.advancement()
                .parent(hidden_in_the_depths)
                .display(
                        DisenchantedItems.UNDERWORLD_TABLET,
                        Component.translatable("advancements.disenchanted.progression.underworld_tablet.title"),
                        Component.translatable("advancements.disenchanted.progression.underworld_tablet.description"),
                        AdvancementType.GOAL,
                        true,
                        true,
                        false
                )
                .addCriterion("get_underworld_tablet", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(items, DisenchantedItems.UNDERWORLD_TABLET)))
                .save(output, DisenchantedMain.id("progression/underworld_tablet"));

        AdvancementHolder paladins_armour = Advancement.Builder.advancement()
                .parent(overworld_tablet)
                .display(
                        Items.DIAMOND_CHESTPLATE,
                        Component.translatable("advancements.disenchanted.progression.paladins_armour.title"),
                        Component.translatable("advancements.disenchanted.progression.paladins_armour.description"),
                        AdvancementType.TASK,
                        true,
                        true,
                        false
                )
                .addCriterion("get_diamond_armour", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(items, DisenchantedTags.Items.DIAMOND_ARMOR)))
                .save(output, DisenchantedMain.id("progression/paladins_armour"));

        AdvancementHolder tools_of_the_heavens = Advancement.Builder.advancement()
                .parent(overworld_tablet)
                .display(
                        Items.DIAMOND_PICKAXE,
                        Component.translatable("advancements.disenchanted.progression.tools_of_the_heavens.title"),
                        Component.translatable("advancements.disenchanted.progression.tools_of_the_heavens.description"),
                        AdvancementType.TASK,
                        true,
                        true,
                        false
                )
                .addCriterion("get_diamond_tool", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(items, DisenchantedTags.Items.DIAMOND_TOOLS)))
                .save(output, DisenchantedMain.id("progression/tools_of_the_heavens"));

        AdvancementHolder titans_armour = Advancement.Builder.advancement()
                .parent(underworld_tablet)
                .display(
                        Items.NETHERITE_CHESTPLATE,
                        Component.translatable("advancements.disenchanted.progression.titans_armour.title"),
                        Component.translatable("advancements.disenchanted.progression.titans_armour.description"),
                        AdvancementType.TASK,
                        true,
                        true,
                        false
                )
                .addCriterion("get_netherite_armour", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(items, DisenchantedTags.Items.NETHERITE_ARMOR)))
                .save(output, DisenchantedMain.id("progression/titans_armour"));

        AdvancementHolder tools_of_the_underworld = Advancement.Builder.advancement()
                .parent(underworld_tablet)
                .display(
                        Items.NETHERITE_PICKAXE,
                        Component.translatable("advancements.disenchanted.progression.tools_of_the_underworld.title"),
                        Component.translatable("advancements.disenchanted.progression.tools_of_the_underworld.description"),
                        AdvancementType.TASK,
                        true,
                        true,
                        false
                )
                .addCriterion("get_netherite_tool", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(items, DisenchantedTags.Items.NETHERITE_TOOLS)))
                .save(output, DisenchantedMain.id("progression/tools_of_the_underworld"));


    }


    private void overrideVanillaStoryAdvancements(HolderLookup.Provider registryLookup, Consumer<AdvancementHolder> output) {
        AdvancementHolder root = Advancement.Builder.advancement()
                .rootDisplay(
                        Items.BARRIER,
                        Component.translatable("advancements.nether.all_effects.title"),
                        Component.literal("Oops! you weren't meant to see this :/"),
                        DisenchantedMain.id("gui/advancements/background/error"),
                        AdvancementType.CHALLENGE,
                        false,
                        false,
                        false
                )
                .addCriterion("bullshit", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(registryLookup.lookupOrThrow(Registries.ITEM), DisenchantedTags.Items.EMPTY_TAG)))
                .save(output, Identifier.withDefaultNamespace("story/root"));
        AdvancementHolder mineStone = Advancement.Builder.advancement()
                .parent(root)
                .display(
                        Items.BARRIER,
                        Component.translatable("advancements.nether.all_effects.title"),
                        Component.literal("Oops! you weren't meant to see this :/"),
                        AdvancementType.CHALLENGE,
                        false,
                        false,
                        false
                )
                .addCriterion("bullshit", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(registryLookup.lookupOrThrow(Registries.ITEM), DisenchantedTags.Items.EMPTY_TAG)))
                .save(output, Identifier.withDefaultNamespace("story/mine_stone"));
        AdvancementHolder upgradeTools = Advancement.Builder.advancement()
                .parent(mineStone)
                .display(
                        Items.BARRIER,
                        Component.translatable("advancements.nether.all_effects.title"),
                        Component.literal("Oops! you weren't meant to see this :/"),
                        AdvancementType.CHALLENGE,
                        false,
                        false,
                        false
                )
                .addCriterion("bullshit", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(registryLookup.lookupOrThrow(Registries.ITEM), DisenchantedTags.Items.EMPTY_TAG)))
                .save(output, Identifier.withDefaultNamespace("story/upgrade_tools"));
        AdvancementHolder smeltIron = Advancement.Builder.advancement()
                .parent(upgradeTools)
                .display(
                        Items.BARRIER,
                        Component.translatable("advancements.nether.all_effects.title"),
                        Component.literal("Oops! you weren't meant to see this :/"),
                        AdvancementType.CHALLENGE,
                        false,
                        false,
                        false
                )
                .addCriterion("bullshit", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(registryLookup.lookupOrThrow(Registries.ITEM), DisenchantedTags.Items.EMPTY_TAG)))
                .save(output, Identifier.withDefaultNamespace("story/smelt_iron"));
        AdvancementHolder ironTools = Advancement.Builder.advancement()
                .parent(smeltIron)
                .display(
                        Items.BARRIER,
                        Component.translatable("advancements.nether.all_effects.title"),
                        Component.literal("Oops! you weren't meant to see this :/"),
                        AdvancementType.CHALLENGE,
                        false,
                        false,
                        false
                )
                .addCriterion("bullshit", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(registryLookup.lookupOrThrow(Registries.ITEM), DisenchantedTags.Items.EMPTY_TAG)))
                .save(output, Identifier.withDefaultNamespace("story/iron_tools"));
        AdvancementHolder mineDiamond = Advancement.Builder.advancement()
                .parent(ironTools)
                .display(
                        Items.BARRIER,
                        Component.translatable("advancements.nether.all_effects.title"),
                        Component.literal("Oops! you weren't meant to see this :/"),
                        AdvancementType.CHALLENGE,
                        false,
                        false,
                        false
                )
                .addCriterion("bullshit", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(registryLookup.lookupOrThrow(Registries.ITEM), DisenchantedTags.Items.EMPTY_TAG)))
                .save(output, Identifier.withDefaultNamespace("story/mine_diamond"));
        AdvancementHolder lavaBucket = Advancement.Builder.advancement()
                .parent(smeltIron)
                .display(
                        Items.BARRIER,
                        Component.translatable("advancements.nether.all_effects.title"),
                        Component.literal("Oops! you weren't meant to see this :/"),
                        AdvancementType.CHALLENGE,
                        false,
                        false,
                        false
                )
                .addCriterion("bullshit", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(registryLookup.lookupOrThrow(Registries.ITEM), DisenchantedTags.Items.EMPTY_TAG)))
                .save(output, Identifier.withDefaultNamespace("story/lava_bucket"));
        AdvancementHolder obtainArmor = Advancement.Builder.advancement()
                .parent(smeltIron)
                .display(
                        Items.BARRIER,
                        Component.translatable("advancements.nether.all_effects.title"),
                        Component.literal("Oops! you weren't meant to see this :/"),
                        AdvancementType.CHALLENGE,
                        false,
                        false,
                        false
                )
                .addCriterion("bullshit", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(registryLookup.lookupOrThrow(Registries.ITEM), DisenchantedTags.Items.EMPTY_TAG)))
                .save(output, Identifier.withDefaultNamespace("story/obtain_armor"));
        Advancement.Builder.advancement()
                .parent(mineDiamond)
                .display(
                        Items.BARRIER,
                        Component.translatable("advancements.nether.all_effects.title"),
                        Component.literal("Oops! you weren't meant to see this :/"),
                        AdvancementType.CHALLENGE,
                        false,
                        false,
                        false
                )
                .addCriterion("bullshit", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(registryLookup.lookupOrThrow(Registries.ITEM), DisenchantedTags.Items.EMPTY_TAG)))
                .save(output, Identifier.withDefaultNamespace("story/enchant_item"));
        AdvancementHolder formObsidian = Advancement.Builder.advancement()
                .parent(lavaBucket)
                .display(
                        Items.BARRIER,
                        Component.translatable("advancements.nether.all_effects.title"),
                        Component.literal("Oops! you weren't meant to see this :/"),
                        AdvancementType.CHALLENGE,
                        false,
                        false,
                        false
                )
                .addCriterion("bullshit", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(registryLookup.lookupOrThrow(Registries.ITEM), DisenchantedTags.Items.EMPTY_TAG)))
                .save(output, Identifier.withDefaultNamespace("story/form_obsidian"));
        Advancement.Builder.advancement()
                .parent(obtainArmor)
                .display(
                        Items.BARRIER,
                        Component.translatable("advancements.nether.all_effects.title"),
                        Component.literal("Oops! you weren't meant to see this :/"),
                        AdvancementType.CHALLENGE,
                        false,
                        false,
                        false
                )
                .addCriterion("bullshit", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(registryLookup.lookupOrThrow(Registries.ITEM), DisenchantedTags.Items.EMPTY_TAG)))
                .save(output, Identifier.withDefaultNamespace("story/deflect_arrow"));
        Advancement.Builder.advancement()
                .parent(mineDiamond)
                .display(
                        Items.BARRIER,
                        Component.translatable("advancements.nether.all_effects.title"),
                        Component.literal("Oops! you weren't meant to see this :/"),
                        AdvancementType.CHALLENGE,
                        false,
                        false,
                        false
                )
                .addCriterion("bullshit", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(registryLookup.lookupOrThrow(Registries.ITEM), DisenchantedTags.Items.EMPTY_TAG)))
                .save(output, Identifier.withDefaultNamespace("story/shiny_gear"));
        AdvancementHolder enterTheNether = Advancement.Builder.advancement()
                .parent(formObsidian)
                .display(
                        Items.BARRIER,
                        Component.translatable("advancements.nether.all_effects.title"),
                        Component.literal("Oops! you weren't meant to see this :/"),
                        AdvancementType.CHALLENGE,
                        false,
                        false,
                        false
                )
                .addCriterion("bullshit", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(registryLookup.lookupOrThrow(Registries.ITEM), DisenchantedTags.Items.EMPTY_TAG)))
                .save(output, Identifier.withDefaultNamespace("story/enter_the_nether"));
        Advancement.Builder.advancement()
                .parent(enterTheNether)
                .display(
                        Items.BARRIER,
                        Component.translatable("advancements.nether.all_effects.title"),
                        Component.literal("Oops! you weren't meant to see this :/"),
                        AdvancementType.CHALLENGE,
                        false,
                        false,
                        false
                )
                .addCriterion("bullshit", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(registryLookup.lookupOrThrow(Registries.ITEM), DisenchantedTags.Items.EMPTY_TAG)))
                .save(output, Identifier.withDefaultNamespace("story/cure_zombie_villager"));
        AdvancementHolder followEnderEye = Advancement.Builder.advancement()
                .parent(enterTheNether)
                .display(
                        Items.BARRIER,
                        Component.translatable("advancements.nether.all_effects.title"),
                        Component.literal("Oops! you weren't meant to see this :/"),
                        AdvancementType.CHALLENGE,
                        false,
                        false,
                        false
                )
                .addCriterion("bullshit", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(registryLookup.lookupOrThrow(Registries.ITEM), DisenchantedTags.Items.EMPTY_TAG)))
                .save(output, Identifier.withDefaultNamespace("story/follow_ender_eye"));
        Advancement.Builder.advancement()
                .parent(followEnderEye)
                .display(
                        Items.BARRIER,
                        Component.translatable("advancements.nether.all_effects.title"),
                        Component.literal("Oops! you weren't meant to see this :/"),
                        AdvancementType.CHALLENGE,
                        false,
                        false,
                        false
                )
                .addCriterion("bullshit", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(registryLookup.lookupOrThrow(Registries.ITEM), DisenchantedTags.Items.EMPTY_TAG)))
                .save(output, Identifier.withDefaultNamespace("story/enter_the_end"));

    }
}
