package net.midget807.disenchanted.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.midget807.disenchanted.DisenchantedMain;
import net.midget807.disenchanted.datagen.builder.FletchingCraftingRecipeBuilder;
import net.midget807.disenchanted.registry.DisenchantedBlocks;
import net.midget807.disenchanted.registry.DisenchantedItems;
import net.midget807.disenchanted.util.DisenchantedTags;
import net.minecraft.advancements.Advancement;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.SmithingTransformRecipeBuilder;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.block.Blocks;

import java.util.concurrent.CompletableFuture;

import static net.midget807.disenchanted.DisenchantedMain.*;
import static net.midget807.disenchanted.registry.DisenchantedItems.*;
import static net.minecraft.world.item.Items.*;

public class DisenchantedRecipeProvider extends FabricRecipeProvider {
    public DisenchantedRecipeProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected RecipeProvider createRecipeProvider(HolderLookup.Provider provider, BootstrapContext<Recipe<?>> bootstrapContext, BootstrapContext<Advancement> bootstrapContext1) {
        return new RecipeProvider(bootstrapContext, bootstrapContext1) {
            @Override
            public void buildRecipes() {
                /*
                this.diamondSmithing(Items.IRON_CHESTPLATE, RecipeCategory.COMBAT, Items.DIAMOND_CHESTPLATE);
                this.diamondSmithing(Items.IRON_LEGGINGS, RecipeCategory.COMBAT, Items.DIAMOND_LEGGINGS);
                this.diamondSmithing(Items.IRON_HELMET, RecipeCategory.COMBAT, Items.DIAMOND_HELMET);
                this.diamondSmithing(Items.IRON_BOOTS, RecipeCategory.COMBAT, Items.DIAMOND_BOOTS);
                this.diamondSmithing(Items.IRON_SWORD, RecipeCategory.COMBAT, Items.DIAMOND_SWORD);
                this.diamondSmithing(Items.IRON_SPEAR, RecipeCategory.COMBAT, Items.DIAMOND_SPEAR);
                this.diamondSmithing(Items.IRON_AXE, RecipeCategory.TOOLS, Items.DIAMOND_AXE);
                this.diamondSmithing(Items.IRON_PICKAXE, RecipeCategory.TOOLS, Items.DIAMOND_PICKAXE);
                this.diamondSmithing(Items.IRON_HOE, RecipeCategory.TOOLS, Items.DIAMOND_HOE);
                this.diamondSmithing(Items.IRON_SHOVEL, RecipeCategory.TOOLS, Items.DIAMOND_SHOVEL);
                */

                FletchingCraftingRecipeBuilder.fletching(Ingredient.of(STICK), Ingredient.of(FEATHER), Ingredient.of(FLINT), ARROW, 16)
                        .unlocks("has_stick", this.has(STICK))
                        .unlocks("has_feather", has(FEATHER))
                        .unlocks("has_flint", has(FLINT))
                        .save(this.output, id(getItemName(ARROW) + "_fletching").toString());
                FletchingCraftingRecipeBuilder.fletching(Ingredient.of(ARROW), Ingredient.of(GLOWSTONE_DUST), SPECTRAL_ARROW, 1)
                        .unlocks("has_arrow", this.has(ARROW))
                        .unlocks("has_glowstone_dust", has(GLOWSTONE_DUST))
                        .save(this.output, id(getItemName(SPECTRAL_ARROW) + "_fletching").toString());
                FletchingCraftingRecipeBuilder.fletching(Ingredient.of(ARROW), Ingredient.of(ICE), FROST_ARROW, 1)
                        .unlocks("has_arrow", this.has(ARROW))
                        .unlocks("has_ice", has(ICE))
                        .save(this.output, id(getItemName(FROST_ARROW) + "_fletching").toString());
                FletchingCraftingRecipeBuilder.fletching(Ingredient.of(ARROW), Ingredient.of(FIRE_CHARGE), EXPLOSIVE_ARROW, 1)
                        .unlocks("has_arrow", this.has(ARROW))
                        .unlocks("has_fire_charge", has(FIRE_CHARGE))
                        .save(this.output, id(getItemName(EXPLOSIVE_ARROW) + "_fletching").toString());
                FletchingCraftingRecipeBuilder.fletching(Ingredient.of(ARROW), Ingredient.of(SLIME_BALL), Ingredient.of(SLIME_BALL), RICOCHET_ARROW, 1)
                        .unlocks("has_arrow", this.has(ARROW))
                        .unlocks("has_slime_ball", has(SLIME_BALL))
                        .save(this.output, id(getItemName(RICOCHET_ARROW) + "_fletching").toString());
                FletchingCraftingRecipeBuilder.fletching(Ingredient.of(SPECTRAL_ARROW), Ingredient.of(LAPIS_LAZULI), Ingredient.of(ENDER_PEARL), MAGIC_ARROW, 1)
                        .unlocks("has_spectral_arrow", this.has(SPECTRAL_ARROW))
                        .unlocks("has_lapis_lazuli", has(LAPIS_LAZULI))
                        .unlocks("has_ender_pearl", has(ENDER_PEARL))
                        .save(this.output, id(getItemName(MAGIC_ARROW) + "_fletching").toString());
                FletchingCraftingRecipeBuilder.fletching(Ingredient.of(SPECTRAL_ARROW), Ingredient.of(ECHO_SHARD), ECHO_ARROW, 1)
                        .unlocks("has_spectral_arrow", this.has(SPECTRAL_ARROW))
                        .unlocks("has_echo_shard", has(ECHO_SHARD))
                        .save(this.output, id(getItemName(ECHO_ARROW) + "_fletching").toString());

                this.shapeless(RecipeCategory.MISC, LEATHER, 1).requires(RABBIT_HIDE, 2).unlockedBy("has_rabbit_hide", this.has(RABBIT_HIDE)).save(this.output);
                this.shapeless(RecipeCategory.MISC, RABBIT_HIDE, 2).requires(LEATHER, 1).unlockedBy("has_leather", this.has(LEATHER)).save(this.output);
                this.shapeless(RecipeCategory.MISC, STRING, 4).requires(ItemTags.WOOL).unlockedBy("has_wool", this.has(ItemTags.WOOL)).save(this.output);
                this.shapeless(RecipeCategory.MISC, AMETHYST_SHARD, 4).requires(AMETHYST_BLOCK).unlockedBy("has_amethyst_block", this.has(AMETHYST_BLOCK)).save(this.output);

                this.shaped(RecipeCategory.MISC, HIGH_TENSILE_STRING, 1)
                        .pattern(" CS")
                        .pattern("CWC")
                        .pattern("SC ")
                        .define('S', STRING)
                        .define('C', CHAIN_MAIL)
                        .define('W', ItemTags.WOOL)
                        .unlockedBy("has_wool", this.has(ItemTags.WOOL))
                        .unlockedBy("has_chainmail", this.has(CHAIN_MAIL))
                        .unlockedBy("has_string", this.has(STRING))
                        .save(this.output);
                this.shaped(RecipeCategory.COMBAT, LONGBOW, 1)
                        .pattern(" RL")
                        .pattern("RXH")
                        .pattern("LH ")
                        .define('R', RABBIT_HIDE)
                        .define('X', BOW)
                        .define('L', ItemTags.LOGS)
                        .define('H', HIGH_TENSILE_STRING)
                        .unlockedBy("has_rabbit_hide", this.has(RABBIT_HIDE))
                        .unlockedBy("has_bow", this.has(BOW))
                        .unlockedBy("has_logs", this.has(ItemTags.LOGS))
                        .unlockedBy("has_high_tensile_string", this.has(HIGH_TENSILE_STRING))
                        .save(this.output);
                this.shaped(RecipeCategory.COMBAT, HEAVY_CROSSBOW, 1)
                        .pattern(" IL")
                        .pattern("IH ")
                        .pattern("L X")
                        .define('I', REINFORCED_IRON_PLATING)
                        .define('X', CROSSBOW)
                        .define('H', HIGH_TENSILE_STRING)
                        .define('L', ItemTags.LOGS)
                        .unlockedBy("has_iron_plating", this.has(REINFORCED_IRON_PLATING))
                        .unlockedBy("has_crossbow", this.has(CROSSBOW))
                        .unlockedBy("has_crossbow", this.has(HIGH_TENSILE_STRING))
                        .unlockedBy("has_logs", this.has(ItemTags.LOGS))
                        .save(this.output);

                this.shaped(RecipeCategory.COMBAT, TERMINATOR, 1)
                        .pattern(" RL")
                        .pattern("RXH")
                        .pattern("LH ")
                        .define('R', AMETHYST_SHARD)
                        .define('X', NETHER_STAR)
                        .define('L', OBSIDIAN)
                        .define('H', HIGH_TENSILE_STRING)
                        .unlockedBy("has_rabbit_hide", this.has(RABBIT_HIDE))
                        .unlockedBy("has_bow", this.has(BOW))
                        .unlockedBy("has_logs", this.has(ItemTags.LOGS))
                        .unlockedBy("has_high_tensile_string", this.has(HIGH_TENSILE_STRING))
                        .save(this.output);

                this.shaped(RecipeCategory.MISC, COBWEB, 1)
                        .group("equipment")
                        .pattern("X X")
                        .pattern(" X ")
                        .pattern("X X")
                        .define('X',Ingredient.of(STRING))
                        .unlockedBy("has_string", this.has(STRING))
                        .save(this.output);

                this.shaped(RecipeCategory.MISC, SPONGE, 4)
                        .group("equipment")
                        .pattern("XBX")
                        .pattern("BSB")
                        .pattern("XBX")
                        .define('S',Ingredient.of(SULFUR))
                        .define('B',Ingredient.of(BAMBOO))
                        .define('X',Ingredient.of(STRING))
                        .unlockedBy("has_sulfur", this.has(SULFUR))
                        .save(this.output);
                
                this.shaped(RecipeCategory.MISC, SCULK_CATALYST, 1)
                        .group("equipment")
                        .pattern(" E ")
                        .pattern("EHE")
                        .pattern(" E ")
                        .define('E',Ingredient.of(ECHO_SHARD))
                        .define('H',Ingredient.of(BONE_BLOCK))
                        .unlockedBy("has_bone_block", this.has(BONE_BLOCK))
                        .save(this.output);


                //plating
                this.shaped(RecipeCategory.COMBAT, CUT_LEATHER, 6)
                        .group("equipment")
                        .pattern("LS ")
                        .pattern("SLS")
                        .pattern(" SL")
                        .define('L',Ingredient.of(LEATHER))
                        .define('S',Ingredient.of(STRING))
                        .unlockedBy("has_leather", this.has(LEATHER))
                        .save(this.output);

                this.shaped(RecipeCategory.COMBAT, COPPER_PLATING, 6)
                        .group("equipment")
                        .pattern("CC ")
                        .pattern("CBC")
                        .pattern(" CC")
                        .define('C',Ingredient.of(COPPER_INGOT))
                        .define('B',Ingredient.of(Blocks.COPPER_BLOCK.weathering().unaffected()))
                        .unlockedBy("has_copper", this.has(COPPER_INGOT))
                        .save(this.output);

                this.shaped(RecipeCategory.COMBAT, CHAIN_MAIL, 6)
                        .group("equipment")
                        .pattern("IN ")
                        .pattern("NIN")
                        .pattern(" NI")
                        .define('I',Ingredient.of(IRON_INGOT))
                        .define('N',Ingredient.of(IRON_NUGGET))
                        .unlockedBy("has_iron", this.has(IRON_INGOT))
                        .save(this.output);

                this.shaped(RecipeCategory.COMBAT, REINFORCED_IRON_PLATING, 6)
                        .group("equipment")
                        .pattern("II ")
                        .pattern("IDI")
                        .pattern(" II")
                        .define('I',Ingredient.of(IRON_INGOT))
                        .define('D',Ingredient.of(DIAMOND))
                        .unlockedBy("has_diamond", this.has(DIAMOND))
                        .save(this.output);

                this.shaped(RecipeCategory.COMBAT, GILDED_PLATING, 6)
                        .group("equipment")
                        .pattern("GG ")
                        .pattern("GAG")
                        .pattern(" GG")
                        .define('A',Ingredient.of(AMETHYST_SHARD))
                        .define('G',Ingredient.of(GOLD_INGOT))
                        .unlockedBy("has_iron", this.has(GOLD_INGOT))
                        .save(this.output);

                //armor amour

                this.shaped(RecipeCategory.COMBAT, CHAINMAIL_BOOTS, 1)
                        .group("equipment")
                        .pattern("X X")
                        .pattern("X X")
                        .define('X',Ingredient.of(CHAIN_MAIL))
                        .unlockedBy("has_iron", this.has(IRON_INGOT))
                        .save(this.output);

                this.shaped(RecipeCategory.COMBAT, CHAINMAIL_LEGGINGS, 1)
                        .group("equipment")
                        .pattern("XXX")
                        .pattern("X X")
                        .pattern("X X")
                        .define('X',Ingredient.of(CHAIN_MAIL))
                        .unlockedBy("has_iron", this.has(IRON_INGOT))
                        .save(this.output);

                this.shaped(RecipeCategory.COMBAT, CHAINMAIL_CHESTPLATE, 1)
                        .group("equipment")
                        .pattern("X X")
                        .pattern("XXX")
                        .pattern("XXX")
                        .define('X',Ingredient.of(CHAIN_MAIL))
                        .unlockedBy("has_iron", this.has(IRON_INGOT))
                        .save(this.output);

                this.shaped(RecipeCategory.COMBAT, CHAINMAIL_HELMET, 1)
                        .group("equipment")
                        .pattern("XXX")
                        .pattern("X X")
                        .define('X',Ingredient.of(CHAIN_MAIL))
                        .unlockedBy("has_iron", this.has(IRON_INGOT))
                        .save(this.output);

                //heavy crystal
                this.shaped(RecipeCategory.MISC, HEAVY_CRYSTAL, 1)
                        .group("equipment")
                        .pattern(" D ")
                        .pattern("DAD")
                        .pattern(" D ")
                        .define('D',Ingredient.of(DIAMOND))
                        .define('A',Ingredient.of(AMETHYST_SHARD))
                        .unlockedBy("has_diamond", this.has(DIAMOND))
                        .save(this.output);



                //tablets

                this.shaped(RecipeCategory.MISC, OVERWORLD_TABLET, 1)
                        .group("equipment")
                        .pattern("A  ")
                        .pattern(" X ")
                        .pattern("  B")
                        .define('A',Ingredient.of(HARVEST_TABLET_FRAGMENT))
                        .define('X',Ingredient.of(BLAZE_POWDER))
                        .define('B',Ingredient.of(VAULT_TABLET_FRAGMENT))
                        .unlockedBy("has_fragment", this.has(DisenchantedTags.Items.TABLET_FRAGMENTS))
                        .save(this.output);

                this.shaped(RecipeCategory.MISC, UNDERWORLD_TABLET, 1)
                        .group("equipment")
                        .pattern("A  ")
                        .pattern(" X ")
                        .pattern("  B")
                        .define('A',Ingredient.of(FORTRESS_TABLET_FRAGMENT))
                        .define('X',Ingredient.of(BLAZE_POWDER))
                        .define('B',Ingredient.of(BASTION_TABLET_FRAGMENT))
                        .unlockedBy("has_fragment", this.has(DisenchantedTags.Items.TABLET_FRAGMENTS))
                        .save(this.output);

                /*
                this.shaped(RecipeCategory.MISC, HARVEST_TABLET_FRAGMENT, 1)
                        .group("equipment")
                        .pattern(" X ")
                        .pattern("XTX")
                        .pattern(" X ")
                        .define('X',this.tag(DisenchantedTags.Items.SAPLINGS))
                        .define('T',Ingredient.of(FORTRESS_TABLET_FRAGMENT))
                        .unlockedBy("has_fragment", this.has(DisenchantedTags.Items.TABLET_FRAGMENTS))
                        .save(this.output);

                this.shaped(RecipeCategory.MISC, VAULT_TABLET_FRAGMENT, 1)
                        .group("equipment")
                        .pattern(" X ")
                        .pattern("XTX")
                        .pattern(" X ")
                        .define('X',this.tag(DisenchantedTags.Items.SAPLINGS))
                        .define('T',Ingredient.of(BASTION_TABLET_FRAGMENT))
                        .unlockedBy("has_fragment", this.has(DisenchantedTags.Items.TABLET_FRAGMENTS))
                        .save(this.output);

                this.shaped(RecipeCategory.MISC, FORTRESS_TABLET_FRAGMENT, 1)
                        .group("equipment")
                        .pattern(" X ")
                        .pattern("XTX")
                        .pattern(" X ")
                        .define('X',Ingredient.of(BLAZE_POWDER))
                        .define('T',Ingredient.of(HARVEST_TABLET_FRAGMENT))
                        .unlockedBy("has_fragment", this.has(DisenchantedTags.Items.TABLET_FRAGMENTS))
                        .save(this.output);

                this.shaped(RecipeCategory.MISC, BASTION_TABLET_FRAGMENT, 1)
                        .group("equipment")
                        .pattern(" X ")
                        .pattern("XTX")
                        .pattern(" X ")
                        .define('X',Ingredient.of(BLAZE_POWDER))
                        .define('T',Ingredient.of(VAULT_TABLET_FRAGMENT))
                        .unlockedBy("has_fragment", this.has(DisenchantedTags.Items.TABLET_FRAGMENTS))
                        .save(this.output);
*/

                //mythics
                this.shaped(RecipeCategory.MISC, ABYSSAL_FANG, 1)
                        .group("equipment")
                        .pattern(" NC")
                        .pattern("NHN")
                        .pattern("CN ")
                        .define('H',Ingredient.of(HEART_OF_THE_SEA))
                        .define('N',Ingredient.of(NAUTILUS_SHELL))
                        .define('C',Ingredient.of(AMETHYST_SHARD))
                        .unlockedBy("has_amethyst", this.has(AMETHYST_SHARD))
                        .save(this.output);

                this.shaped(RecipeCategory.MISC, FRACTURED_SHARD, 1)
                        .group("equipment")
                        .pattern(" NC")
                        .pattern("NHN")
                        .pattern("CN ")
                        .define('H',Ingredient.of(NETHER_STAR))
                        .define('N',Ingredient.of(ECHO_SHARD))
                        .define('C',Ingredient.of(AMETHYST_SHARD))
                        .unlockedBy("has_amethyst", this.has(AMETHYST_SHARD))
                        .save(this.output);

                this.shaped(RecipeCategory.MISC, INFERNAL_SHARD, 1)
                        .group("equipment")
                        .pattern(" NC")
                        .pattern("NHN")
                        .pattern("CN ")
                        .define('H',Ingredient.of(WITHER_SKELETON_SKULL))
                        .define('N',Ingredient.of(NETHERITE_SCRAP))
                        .define('C',Ingredient.of(AMETHYST_SHARD))
                        .unlockedBy("has_amethyst", this.has(AMETHYST_SHARD))
                        .save(this.output);

                this.shapeless(RecipeCategory.MISC, PUFFERFISH, 1)
                        .requires(ItemTags.FISHES)
                        .requires(DisenchantedTags.Items.PRICKLY)
                        .unlockedBy("has_fishes", this.has(ItemTags.FISHES))
                        .unlockedBy("has_prickly", this.has(DisenchantedTags.Items.PRICKLY))
                        .save(this.output);
                this.shapeless(RecipeCategory.MISC, PUFFERFISH_BUCKET, 1)
                        .requires(PUFFERFISH)
                        .requires(BUCKET)
                        .unlockedBy("has_pufferfish", this.has(PUFFERFISH))
                        .unlockedBy("has_bucket", this.has(WATER_BUCKET))
                        .save(this.output);


                this.shapeless(RecipeCategory.FOOD, DisenchantedBlocks.GLISTERING_MELON, 1)
                        .requires(Items.GLISTERING_MELON_SLICE, 9)
                        .unlockedBy("has_GLISTERING_MELON_SLICE", this.has(Items.GLISTERING_MELON_SLICE))
                        .save(this.output);


                this.shapeless(RecipeCategory.MISC, COBWEB_CLEANERS, 1)
                        .requires(SHEARS, 1)
                        .requires(LAPIS_LAZULI, 1)
                        .unlockedBy("has_shears", this.has(SHEARS))
                        .save(this.output);
            }

            public void diamondSmithing(final Item base, final RecipeCategory category, final Item result) {
                SmithingTransformRecipeBuilder.smithing(
                                this.tag(DisenchantedTags.Items.DIAMOND_SMITHING_UPGRADE_TEMPLATES), Ingredient.of(base), Ingredient.of(HEAVY_CRYSTAL), category, result
                        )
                        .unlocks("has_heavy_crystal", this.has(HEAVY_CRYSTAL))
                        .save(this.output, getItemName(result) + "_smithing");
            }
        };
    }

    @Override
    public String getName() {
        return "Disenchanted Recipes";
    }
}
