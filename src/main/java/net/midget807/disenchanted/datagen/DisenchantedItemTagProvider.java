package net.midget807.disenchanted.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.midget807.disenchanted.registry.DisenchantedBlocks;
import net.midget807.disenchanted.registry.DisenchantedItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Items;

import java.util.concurrent.CompletableFuture;

import static net.midget807.disenchanted.registry.DisenchantedItems.*;
import static net.midget807.disenchanted.registry.DisenchantedItems.getResourceKey;
import static net.midget807.disenchanted.util.DisenchantedTags.Items.*;
import static net.midget807.disenchanted.util.DisenchantedTags.Items.GOLDEN_WEAPONS;
import static net.minecraft.references.ItemIds.*;

public class DisenchantedItemTagProvider extends FabricTagsProvider.ItemTagsProvider {

    public DisenchantedItemTagProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
        super(output, registryLookupFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(EMPTY_TAG);

        tag(DIAMOND_SMITHING_UPGRADE_TEMPLATES).add(
                getResourceKey(OVERWORLD_TABLET)
        );

        tag(TABLET_FRAGMENTS).add(
                getResourceKey(HARVEST_TABLET_FRAGMENT),
                getResourceKey(VAULT_TABLET_FRAGMENT),
                getResourceKey(FORTRESS_TABLET_FRAGMENT),
                getResourceKey(BASTION_TABLET_FRAGMENT)
        );

        tag(SAPLINGS).add(
                getResourceKey(Items.OAK_SAPLING),
                getResourceKey(Items.SPRUCE_SAPLING),
                getResourceKey(Items.BIRCH_SAPLING),
                getResourceKey(Items.JUNGLE_SAPLING),
                getResourceKey(Items.ACACIA_SAPLING),
                getResourceKey(Items.DARK_OAK_SAPLING),
                getResourceKey(Items.CHERRY_SAPLING),
                getResourceKey(Items.PALE_OAK_SAPLING),
                getResourceKey(Items.POPLAR_SAPLING),
                getResourceKey(Items.MANGROVE_PROPAGULE)
        );

        tag(SHELLS).add(
                getResourceKey(Items.ARMADILLO_SCUTE),
                getResourceKey(Items.TURTLE_SCUTE),
                getResourceKey(Items.NAUTILUS_SHELL)
        );

        tag(OBTAINABLE_SPAWN_EGGS).add(
                getResourceKey(Items.PIG_SPAWN_EGG),
                getResourceKey(Items.CHICKEN_SPAWN_EGG),
                getResourceKey(Items.COW_SPAWN_EGG),
                getResourceKey(Items.SHEEP_SPAWN_EGG),
                getResourceKey(Items.HORSE_SPAWN_EGG),
                getResourceKey(Items.VILLAGER_SPAWN_EGG)

        );

        tag(ARMOR_PLATING).add(
                getResourceKey(CUT_LEATHER),
                getResourceKey(CHAIN_MAIL),
                getResourceKey(COPPER_PLATING),
                getResourceKey(GILDED_PLATING),
                getResourceKey(REINFORCED_IRON_PLATING)
        );

        tag(UNBREAKABLE)
                .addTag(WOODEN_TOOLS)
                .addTag(STONE_TOOLS)
                .addTag(COPPER_TOOLS)
                .addTag(GOLDEN_TOOLS)
                .addTag(DIAMOND_TOOLS)
                .addTag(NETHERITE_TOOLS)

                .addTag(WOODEN_WEAPONS)
                .addTag(STONE_WEAPONS)
                .addTag(COPPER_WEAPONS)
                .addTag(GOLDEN_WEAPONS)
                .addTag(DIAMOND_WEAPONS)
                .addTag(NETHERITE_WEAPONS)

                .addTag(LEATHER_ARMOR)
                .addTag(CHAINMAIL_ARMOR)
                .addTag(IRON_ARMOR)
                .addTag(COPPER_ARMOR)
                .addTag(GOLDEN_ARMOR)
                .addTag(DIAMOND_ARMOR)
                .addTag(NETHERITE_ARMOR)
                .addTag(OTHER_TOOLS);

        tag(WOODEN_TOOLS).add(
                getResourceKey(Items.WOODEN_AXE),
                getResourceKey(Items.WOODEN_HOE),
                getResourceKey(Items.WOODEN_PICKAXE),
                getResourceKey(Items.WOODEN_SHOVEL)
        );
        tag(STONE_TOOLS).add(
                getResourceKey(Items.STONE_AXE),
                getResourceKey(Items.STONE_HOE),
                getResourceKey(Items.STONE_PICKAXE),
                getResourceKey(Items.STONE_SHOVEL)
        );
        tag(COPPER_TOOLS).add(
                getResourceKey(Items.COPPER_AXE),
                getResourceKey(Items.COPPER_HOE),
                getResourceKey(Items.COPPER_PICKAXE),
                getResourceKey(Items.COPPER_SHOVEL)
        );
        tag(GOLDEN_TOOLS).add(
                getResourceKey(Items.GOLDEN_AXE),
                getResourceKey(Items.GOLDEN_HOE),
                getResourceKey(Items.GOLDEN_PICKAXE),
                getResourceKey(Items.GOLDEN_SHOVEL)
        );
        tag(IRON_TOOLS).add(
                getResourceKey(Items.IRON_AXE),
                getResourceKey(Items.IRON_HOE),
                getResourceKey(Items.IRON_PICKAXE),
                getResourceKey(Items.IRON_SHOVEL)
        );
        tag(DIAMOND_TOOLS).add(
                getResourceKey(Items.DIAMOND_AXE),
                getResourceKey(Items.DIAMOND_HOE),
                getResourceKey(Items.DIAMOND_PICKAXE),
                getResourceKey(Items.DIAMOND_SHOVEL)
        );
        tag(NETHERITE_TOOLS).add(
                getResourceKey(Items.NETHERITE_AXE),
                getResourceKey(Items.NETHERITE_HOE),
                getResourceKey(Items.NETHERITE_PICKAXE),
                getResourceKey(Items.NETHERITE_SHOVEL)
        );

        tag(WOODEN_WEAPONS).add(
                getResourceKey(Items.WOODEN_SWORD),
                getResourceKey(Items.WOODEN_SPEAR)
        );
        tag(STONE_WEAPONS).add(
                getResourceKey(Items.STONE_SWORD),
                getResourceKey(Items.STONE_SPEAR)
        );
        tag(COPPER_WEAPONS).add(
                getResourceKey(Items.COPPER_SWORD),
                getResourceKey(Items.COPPER_SPEAR)
        );
        tag(GOLDEN_WEAPONS).add(
                getResourceKey(Items.GOLDEN_SWORD),
                getResourceKey(Items.GOLDEN_SPEAR)
        );
        tag(IRON_WEAPONS).add(
                getResourceKey(Items.IRON_SWORD),
                getResourceKey(Items.IRON_SPEAR)
        );
        tag(DIAMOND_WEAPONS).add(
                getResourceKey(Items.DIAMOND_SWORD),
                getResourceKey(Items.DIAMOND_SPEAR)
        );
        tag(NETHERITE_WEAPONS).add(
                getResourceKey(Items.NETHERITE_SWORD),
                getResourceKey(Items.NETHERITE_SPEAR)
        );

        tag(LEATHER_ARMOR).add(
                getResourceKey(Items.LEATHER_BOOTS),
                getResourceKey(Items.LEATHER_LEGGINGS),
                getResourceKey(Items.LEATHER_CHESTPLATE),
                getResourceKey(Items.LEATHER_HELMET)
        );
        tag(CHAINMAIL_ARMOR).add(
                getResourceKey(Items.CHAINMAIL_BOOTS),
                getResourceKey(Items.CHAINMAIL_LEGGINGS),
                getResourceKey(Items.CHAINMAIL_CHESTPLATE),
                getResourceKey(Items.CHAINMAIL_HELMET)
        );
        tag(COPPER_ARMOR).add(
                getResourceKey(Items.COPPER_BOOTS),
                getResourceKey(Items.COPPER_LEGGINGS),
                getResourceKey(Items.COPPER_CHESTPLATE),
                getResourceKey(Items.COPPER_HELMET)
        );
        tag(GOLDEN_ARMOR).add(
                getResourceKey(Items.GOLDEN_BOOTS),
                getResourceKey(Items.GOLDEN_LEGGINGS),
                getResourceKey(Items.GOLDEN_CHESTPLATE),
                getResourceKey(Items.GOLDEN_HELMET)
        );
        tag(IRON_ARMOR).add(
                getResourceKey(Items.IRON_BOOTS),
                getResourceKey(Items.IRON_LEGGINGS),
                getResourceKey(Items.IRON_CHESTPLATE),
                getResourceKey(Items.IRON_HELMET)
        );
        tag(DIAMOND_ARMOR).add(
                getResourceKey(Items.DIAMOND_BOOTS),
                getResourceKey(Items.DIAMOND_LEGGINGS),
                getResourceKey(Items.DIAMOND_CHESTPLATE),
                getResourceKey(Items.DIAMOND_HELMET)
        );
        tag(NETHERITE_ARMOR).add(
                getResourceKey(Items.NETHERITE_BOOTS),
                getResourceKey(Items.NETHERITE_LEGGINGS),
                getResourceKey(Items.NETHERITE_CHESTPLATE),
                getResourceKey(Items.NETHERITE_HELMET)
        );
        tag(OTHER_TOOLS).add(
                getResourceKey(Items.BOW),
                getResourceKey(Items.BRUSH),
                getResourceKey(Items.CARROT_ON_A_STICK),
                getResourceKey(Items.CROSSBOW),
                getResourceKey(Items.FISHING_ROD),
                getResourceKey(Items.FLINT_AND_STEEL),
                getResourceKey(Items.MACE),
                getResourceKey(Items.SHEARS),
                getResourceKey(Items.SHIELD),
                getResourceKey(Items.TRIDENT),
                getResourceKey(Items.WARPED_FUNGUS_ON_A_STICK),
                getResourceKey(LONGBOW),
                getResourceKey(HEAVY_CROSSBOW),
                getResourceKey(TERMINATOR),
                getResourceKey(COBWEB_CLEANERS)
        );

        tag(MYTHICS).add(
                getResourceKey(SCYLLA),
                getResourceKey(DRACONIAN_EDGE),
                getResourceKey(SKY_FRACTURE)
        );

        tag(ALL_TOOLS_AND_WEAPONS)
                .addTag(WOODEN_TOOLS)
                .addTag(WOODEN_WEAPONS)
                .addTag(STONE_TOOLS)
                .addTag(STONE_WEAPONS)
                .addTag(COPPER_TOOLS)
                .addTag(COPPER_WEAPONS)
                .addTag(IRON_TOOLS)
                .addTag(IRON_WEAPONS)
                .addTag(GOLDEN_TOOLS)
                .addTag(GOLDEN_WEAPONS)
                .addTag(DIAMOND_TOOLS)
                .addTag(DIAMOND_WEAPONS)
                .addTag(NETHERITE_TOOLS)
                .addTag(NETHERITE_WEAPONS)
                .addTag(OTHER_TOOLS)
                .addTag(MYTHICS)
        ;

        tag(ARROWS)
                .add(
                        getResourceKey(FROST_ARROW),
                        getResourceKey(EXPLOSIVE_ARROW),
                        getResourceKey(WARP_ARROW),
                        getResourceKey(RICOCHET_ARROW),
                        getResourceKey(MAGIC_ARROW),
                        getResourceKey(ECHO_ARROW)
                );
        tag(ItemTags.ARROWS)
                .addTag(ARROWS);

        tag(PRICKLY)
                .add(
                        getResourceKey(Items.CACTUS),
                        getResourceKey(Items.SWEET_BERRIES),
                        getResourceKey(Items.POINTED_DRIPSTONE)
                )
                .forceAddTag(ItemTags.SWORDS)
                .forceAddTag(ItemTags.SPEARS);

        tag(INNATE_SILK_TOUCH)
                .addTag(COPPER_TOOLS)
                .addTag(DIAMOND_TOOLS)
        ;

        tag(INNATE_FORTUNE)
                .addTag(GOLDEN_TOOLS)
                .addTag(NETHERITE_TOOLS)
        ;

        //tag(INNATE_BLAST_PROTECTION)
                //.addTag(IRON_ARMOR)
        //;

        tag(INNATE_PROJECTILE_PROTECTION)
                .addTag(CHAINMAIL_ARMOR)
                .addTag(DIAMOND_ARMOR)
        ;

        tag(INNATE_FIRE_PROTECTION)
                .addTag(NETHERITE_ARMOR)
        ;


        tag(INNATE_BANE_OF_ARTHROPODS)
                .addTag(WOODEN_WEAPONS)
                .add(getResourceKey(Items.WOODEN_AXE))
        ;

        tag(INNATE_KNOCKBACK)
                .addTag(STONE_WEAPONS)
                .add(getResourceKey(Items.STONE_AXE))
        ;

        tag(INNATE_KNOCKBACK_II)
                .add(getResourceKey(Items.STONE_SHOVEL))
                .add(getResourceKey(Items.STONE_HOE))
        ;

        tag(INNATE_SWEEPING_EDGE)
                .add(getResourceKey(Items.COPPER_SWORD))
        ;

        tag(INNATE_SMITE)
                .addTag(DIAMOND_WEAPONS)
                .add(getResourceKey(Items.DIAMOND_AXE))
        ;

        tag(INNATE_LOYALTY)
                .add(getResourceKey(Items.TRIDENT))
        ;

        tag(HAS_INNATE_ENCHANTMENTS)
                .addTag(INNATE_SILK_TOUCH)
                .addTag(INNATE_FORTUNE)
                //.addTag(INNATE_BLAST_PROTECTION)
                .addTag(INNATE_PROJECTILE_PROTECTION)
                .addTag(INNATE_FIRE_PROTECTION)
                .addTag(INNATE_BANE_OF_ARTHROPODS)
                .addTag(INNATE_KNOCKBACK)
                .addTag(INNATE_KNOCKBACK_II)
                .addTag(INNATE_SWEEPING_EDGE)
                .addTag(INNATE_SMITE)
                .addTag(INNATE_LOYALTY)

        ;


        tag(ItemTags.PIGLIN_LOVED).add(
                DisenchantedBlocks.getResourceKey(DisenchantedBlocks.GLISTERING_MELON.asItem())
        );

        tag(GLINTLESS)
                .addTag(WOODEN_TOOLS)
                .addTag(STONE_TOOLS)
                .addTag(IRON_TOOLS)
                .addTag(GOLDEN_TOOLS)
                .addTag(WOODEN_WEAPONS)
                .addTag(STONE_WEAPONS)
                .addTag(IRON_WEAPONS)
                .addTag(GOLDEN_WEAPONS)
                .addTag(LEATHER_ARMOR)
                .addTag(CHAINMAIL_ARMOR)
                .addTag(IRON_ARMOR)
                .addTag(GOLDEN_ARMOR)
                .add(
                        SHEARS,
                        FLINT_AND_STEEL,
                        SHIELD,
                        FISHING_ROD,
                        ELYTRA,
                        CARROT_ON_A_STICK,
                        WARPED_FUNGUS_ON_A_STICK,
                        BOW,
                        getResourceKey(LONGBOW),
                        CROSSBOW,
                        getResourceKey(HEAVY_CROSSBOW)
                );

        tag(NO_ENDERCHEST).addTag(MYTHICS);
    }
}
