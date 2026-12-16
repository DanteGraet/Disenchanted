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

                FletchingCraftingRecipeBuilder.fletching(Ingredient.of(Items.STICK), Ingredient.of(Items.FEATHER), Ingredient.of(Items.FLINT), Items.ARROW, 16)
                        .unlocks("has_stick", this.has(Items.STICK))
                        .unlocks("has_feather", has(Items.FEATHER))
                        .unlocks("has_flint", has(Items.FLINT))
                        .save(this.output, DisenchantedMain.id(getItemName(Items.ARROW) + "_fletching").toString());
                FletchingCraftingRecipeBuilder.fletching(Ingredient.of(Items.ARROW), Ingredient.of(Items.GLOWSTONE_DUST), Items.SPECTRAL_ARROW, 1)
                        .unlocks("has_arrow", this.has(Items.ARROW))
                        .unlocks("has_glowstone_dust", has(Items.GLOWSTONE_DUST))
                        .save(this.output, DisenchantedMain.id(getItemName(Items.SPECTRAL_ARROW) + "_fletching").toString());
                FletchingCraftingRecipeBuilder.fletching(Ingredient.of(Items.ARROW), Ingredient.of(Items.ICE), DisenchantedItems.FROST_ARROW, 1)
                        .unlocks("has_arrow", this.has(Items.ARROW))
                        .unlocks("has_ice", has(Items.ICE))
                        .save(this.output, DisenchantedMain.id(getItemName(DisenchantedItems.FROST_ARROW) + "_fletching").toString());
                FletchingCraftingRecipeBuilder.fletching(Ingredient.of(Items.ARROW), Ingredient.of(Items.FIRE_CHARGE), DisenchantedItems.EXPLOSIVE_ARROW, 1)
                        .unlocks("has_arrow", this.has(Items.ARROW))
                        .unlocks("has_fire_charge", has(Items.FIRE_CHARGE))
                        .save(this.output, DisenchantedMain.id(getItemName(DisenchantedItems.EXPLOSIVE_ARROW) + "_fletching").toString());
                FletchingCraftingRecipeBuilder.fletching(Ingredient.of(Items.ARROW), Ingredient.of(Items.SLIME_BALL), Ingredient.of(Items.SLIME_BALL), DisenchantedItems.RICOCHET_ARROW, 1)
                        .unlocks("has_arrow", this.has(Items.ARROW))
                        .unlocks("has_slime_ball", has(Items.SLIME_BALL))
                        .save(this.output, DisenchantedMain.id(getItemName(DisenchantedItems.RICOCHET_ARROW) + "_fletching").toString());
                FletchingCraftingRecipeBuilder.fletching(Ingredient.of(Items.SPECTRAL_ARROW), Ingredient.of(Items.LAPIS_LAZULI), Ingredient.of(Items.ENDER_PEARL), DisenchantedItems.MAGIC_ARROW, 1)
                        .unlocks("has_spectral_arrow", this.has(Items.SPECTRAL_ARROW))
                        .unlocks("has_lapis_lazuli", has(Items.LAPIS_LAZULI))
                        .unlocks("has_ender_pearl", has(Items.ENDER_PEARL))
                        .save(this.output, DisenchantedMain.id(getItemName(DisenchantedItems.MAGIC_ARROW) + "_fletching").toString());
                FletchingCraftingRecipeBuilder.fletching(Ingredient.of(Items.SPECTRAL_ARROW), Ingredient.of(Items.ECHO_SHARD), DisenchantedItems.ECHO_ARROW, 1)
                        .unlocks("has_spectral_arrow", this.has(Items.SPECTRAL_ARROW))
                        .unlocks("has_echo_shard", has(Items.ECHO_SHARD))
                        .save(this.output, DisenchantedMain.id(getItemName(DisenchantedItems.ECHO_ARROW) + "_fletching").toString());

                this.shapeless(RecipeCategory.MISC, Items.LEATHER, 1).requires(Items.RABBIT_HIDE, 2).unlockedBy("has_rabbit_hide", this.has(Items.RABBIT_HIDE)).save(this.output);
                this.shapeless(RecipeCategory.MISC, Items.STRING, 4).requires(ItemTags.WOOL).unlockedBy("has_wool", this.has(ItemTags.WOOL)).save(this.output);
                this.shapeless(RecipeCategory.MISC, Items.AMETHYST_SHARD, 4).requires(Items.AMETHYST_BLOCK).unlockedBy("has_amethyst_block", this.has(Items.AMETHYST_BLOCK)).save(this.output);

                this.shaped(RecipeCategory.MISC, Items.COBWEB, 1)
                        .group("equipment")
                        .pattern("X X")
                        .pattern(" X ")
                        .pattern("X X")
                        .define('X',Ingredient.of(Items.STRING))
                        .unlockedBy("has_string", this.has(Items.STRING))
                        .save(this.output);

                this.shaped(RecipeCategory.MISC, Items.SPONGE, 4)
                        .group("equipment")
                        .pattern("XBX")
                        .pattern("BSB")
                        .pattern("XBX")
                        .define('S',Ingredient.of(Items.SULFUR))
                        .define('B',Ingredient.of(Items.BAMBOO))
                        .define('X',Ingredient.of(Items.STRING))
                        .unlockedBy("has_sulfur", this.has(Items.SULFUR))
                        .save(this.output);
                
                this.shaped(RecipeCategory.MISC, Items.SCULK_CATALYST, 1)
                        .group("equipment")
                        .pattern(" E ")
                        .pattern("EHE")
                        .pattern(" E ")
                        .define('E',Ingredient.of(Items.ECHO_SHARD))
                        .define('H',Ingredient.of(Items.BONE_BLOCK))
                        .unlockedBy("has_bone_block", this.has(Items.BONE_BLOCK))
                        .save(this.output);


                //plating
                this.shaped(RecipeCategory.MISC, DisenchantedItems.CUT_LEATHER, 6)
                        .group("equipment")
                        .pattern("LS ")
                        .pattern("SLS")
                        .pattern(" SL")
                        .define('L',Ingredient.of(Items.LEATHER))
                        .define('S',Ingredient.of(Items.STRING))
                        .unlockedBy("has_leather", this.has(Items.LEATHER))
                        .save(this.output);

                this.shaped(RecipeCategory.MISC, DisenchantedItems.COPPER_PLATING, 6)
                        .group("equipment")
                        .pattern("CC ")
                        .pattern("CBC")
                        .pattern(" CC")
                        .define('C',Ingredient.of(Items.COPPER_INGOT))
                        .define('B',Ingredient.of(Blocks.COPPER_BLOCK.weathering().unaffected()))
                        .unlockedBy("has_copper", this.has(Items.COPPER_INGOT))
                        .save(this.output);

                this.shaped(RecipeCategory.MISC, DisenchantedItems.CHAIN_MAIL, 6)
                        .group("equipment")
                        .pattern("IN ")
                        .pattern("NIN")
                        .pattern(" NI")
                        .define('I',Ingredient.of(Items.IRON_INGOT))
                        .define('N',Ingredient.of(Items.IRON_NUGGET))
                        .unlockedBy("has_iron", this.has(Items.IRON_INGOT))
                        .save(this.output);

                this.shaped(RecipeCategory.MISC, DisenchantedItems.REINFORCED_IRON_PLATING, 6)
                        .group("equipment")
                        .pattern("II ")
                        .pattern("IDI")
                        .pattern(" II")
                        .define('I',Ingredient.of(Items.IRON_INGOT))
                        .define('D',Ingredient.of(Items.DIAMOND))
                        .unlockedBy("has_diamond", this.has(Items.DIAMOND))
                        .save(this.output);

                this.shaped(RecipeCategory.MISC, DisenchantedItems.GILDED_PLATING, 6)
                        .group("equipment")
                        .pattern("GG ")
                        .pattern("GAG")
                        .pattern(" GG")
                        .define('A',Ingredient.of(Items.AMETHYST_SHARD))
                        .define('G',Ingredient.of(Items.GOLD_INGOT))
                        .unlockedBy("has_iron", this.has(Items.GOLD_INGOT))
                        .save(this.output);

                //armor amour

                this.shaped(RecipeCategory.MISC, Items.CHAINMAIL_BOOTS, 1)
                        .group("equipment")
                        .pattern("X X")
                        .pattern("X X")
                        .define('X',Ingredient.of(DisenchantedItems.CHAIN_MAIL))
                        .unlockedBy("has_iron", this.has(Items.IRON_INGOT))
                        .save(this.output);

                this.shaped(RecipeCategory.MISC, Items.CHAINMAIL_LEGGINGS, 1)
                        .group("equipment")
                        .pattern("XXX")
                        .pattern("X X")
                        .pattern("X X")
                        .define('X',Ingredient.of(DisenchantedItems.CHAIN_MAIL))
                        .unlockedBy("has_iron", this.has(Items.IRON_INGOT))
                        .save(this.output);

                this.shaped(RecipeCategory.MISC, Items.CHAINMAIL_CHESTPLATE, 1)
                        .group("equipment")
                        .pattern("X X")
                        .pattern("XXX")
                        .pattern("XXX")
                        .define('X',Ingredient.of(DisenchantedItems.CHAIN_MAIL))
                        .unlockedBy("has_iron", this.has(Items.IRON_INGOT))
                        .save(this.output);

                this.shaped(RecipeCategory.MISC, Items.CHAINMAIL_HELMET, 1)
                        .group("equipment")
                        .pattern("XXX")
                        .pattern("X X")
                        .define('X',Ingredient.of(DisenchantedItems.CHAIN_MAIL))
                        .unlockedBy("has_iron", this.has(Items.IRON_INGOT))
                        .save(this.output);

                //heavy crystal
                this.shaped(RecipeCategory.MISC, DisenchantedItems.HEAVY_CRYSTAL, 1)
                        .group("equipment")
                        .pattern(" D ")
                        .pattern("DAD")
                        .pattern(" D ")
                        .define('D',Ingredient.of(Items.DIAMOND))
                        .define('A',Ingredient.of(Items.AMETHYST_SHARD))
                        .unlockedBy("has_diamond", this.has(Items.DIAMOND))
                        .save(this.output);



                //tablets
                this.shapeless(RecipeCategory.MISC, DisenchantedItems.OVERWORLD_TABLET, 1).group("equipment").requires(DisenchantedItems.HARVEST_TABLET_FRAGMENT).requires(DisenchantedItems.VAULT_TABLET_FRAGMENT).unlockedBy("has_fragment", this.has(DisenchantedTags.Items.TABLET_FRAGMENTS)).save(this.output);
                this.shapeless(RecipeCategory.MISC, DisenchantedItems.UNDERWORLD_TABLET, 1).group("equipment").requires(DisenchantedItems.FORTRESS_TABLET_FRAGMENT).requires(DisenchantedItems.BASTION_TABLET_FRAGMENT).unlockedBy("has_fragment", this.has(DisenchantedTags.Items.TABLET_FRAGMENTS)).save(this.output);


                this.shaped(RecipeCategory.MISC, DisenchantedItems.HARVEST_TABLET_FRAGMENT, 1)
                        .group("equipment")
                        .pattern(" X ")
                        .pattern("XTX")
                        .pattern(" X ")
                        .define('X',this.tag(DisenchantedTags.Items.SAPLINGS))
                        .define('T',Ingredient.of(DisenchantedItems.FORTRESS_TABLET_FRAGMENT))
                        .unlockedBy("has_fragment", this.has(DisenchantedTags.Items.TABLET_FRAGMENTS))
                        .save(this.output);

                this.shaped(RecipeCategory.MISC, DisenchantedItems.VAULT_TABLET_FRAGMENT, 1)
                        .group("equipment")
                        .pattern(" X ")
                        .pattern("XTX")
                        .pattern(" X ")
                        .define('X',this.tag(DisenchantedTags.Items.SAPLINGS))
                        .define('T',Ingredient.of(DisenchantedItems.BASTION_TABLET_FRAGMENT))
                        .unlockedBy("has_fragment", this.has(DisenchantedTags.Items.TABLET_FRAGMENTS))
                        .save(this.output);

                this.shaped(RecipeCategory.MISC, DisenchantedItems.FORTRESS_TABLET_FRAGMENT, 1)
                        .group("equipment")
                        .pattern(" X ")
                        .pattern("XTX")
                        .pattern(" X ")
                        .define('X',Ingredient.of(Items.BLAZE_POWDER))
                        .define('T',Ingredient.of(DisenchantedItems.HARVEST_TABLET_FRAGMENT))
                        .unlockedBy("has_fragment", this.has(DisenchantedTags.Items.TABLET_FRAGMENTS))
                        .save(this.output);

                this.shaped(RecipeCategory.MISC, DisenchantedItems.BASTION_TABLET_FRAGMENT, 1)
                        .group("equipment")
                        .pattern(" X ")
                        .pattern("XTX")
                        .pattern(" X ")
                        .define('X',Ingredient.of(Items.BLAZE_POWDER))
                        .define('T',Ingredient.of(DisenchantedItems.VAULT_TABLET_FRAGMENT))
                        .unlockedBy("has_fragment", this.has(DisenchantedTags.Items.TABLET_FRAGMENTS))
                        .save(this.output);


                //mythics
                this.shaped(RecipeCategory.MISC, DisenchantedItems.ABYSSAL_FANG, 1)
                        .group("equipment")
                        .pattern(" NC")
                        .pattern("NHN")
                        .pattern("CN ")
                        .define('H',Ingredient.of(Items.HEART_OF_THE_SEA))
                        .define('N',Ingredient.of(Items.NAUTILUS_SHELL))
                        .define('C',Ingredient.of(Items.AMETHYST_SHARD))
                        .unlockedBy("has_amethyst", this.has(Items.AMETHYST_SHARD))
                        .save(this.output);

                this.shaped(RecipeCategory.MISC, DisenchantedItems.FRACTURED_SHARD, 1)
                        .group("equipment")
                        .pattern(" NC")
                        .pattern("NHN")
                        .pattern("CN ")
                        .define('H',Ingredient.of(Items.NETHER_STAR))
                        .define('N',Ingredient.of(Items.ECHO_SHARD))
                        .define('C',Ingredient.of(Items.AMETHYST_SHARD))
                        .unlockedBy("has_amethyst", this.has(Items.AMETHYST_SHARD))
                        .save(this.output);

                this.shaped(RecipeCategory.MISC, DisenchantedItems.INFERNAL_SHARD, 1)
                        .group("equipment")
                        .pattern(" NC")
                        .pattern("NHN")
                        .pattern("CN ")
                        .define('H',Ingredient.of(Items.WITHER_SKELETON_SKULL))
                        .define('N',Ingredient.of(Items.NETHERITE_SCRAP))
                        .define('C',Ingredient.of(Items.AMETHYST_SHARD))
                        .unlockedBy("has_amethyst", this.has(Items.AMETHYST_SHARD))
                        .save(this.output);

                this.shapeless(RecipeCategory.MISC, Items.PUFFERFISH, 1)
                        .requires(ItemTags.FISHES)
                        .requires(DisenchantedTags.Items.PRICKLY)
                        .unlockedBy("has_fishes", this.has(ItemTags.FISHES))
                        .unlockedBy("has_prickly", this.has(DisenchantedTags.Items.PRICKLY))
                        .save(this.output);
                this.shapeless(RecipeCategory.MISC, Items.PUFFERFISH_BUCKET, 1)
                        .requires(Items.PUFFERFISH)
                        .requires(Items.WATER_BUCKET)
                        .unlockedBy("has_pufferfish", this.has(Items.PUFFERFISH))
                        .unlockedBy("has_bucket", this.has(Items.WATER_BUCKET))
                        .save(this.output);


                this.shapeless(RecipeCategory.FOOD, DisenchantedBlocks.GLISTERING_MELON, 1)
                        .requires(Items.GLISTERING_MELON_SLICE, 9)
                        .unlockedBy("has_GLISTERING_MELON_SLICE", this.has(Items.GLISTERING_MELON_SLICE))
                        .save(this.output);
            }

            public void diamondSmithing(final Item base, final RecipeCategory category, final Item result) {
                SmithingTransformRecipeBuilder.smithing(
                                this.tag(DisenchantedTags.Items.DIAMOND_SMITHING_UPGRADE_TEMPLATES), Ingredient.of(base), Ingredient.of(DisenchantedItems.HEAVY_CRYSTAL), category, result
                        )
                        .unlocks("has_heavy_crystal", this.has(DisenchantedItems.HEAVY_CRYSTAL))
                        .save(this.output, getItemName(result) + "_smithing");
            }
        };
    }

    @Override
    public String getName() {
        return "Disenchanted Recipes";
    }
}
