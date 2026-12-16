package net.midget807.disenchanted.util;

import net.midget807.disenchanted.DisenchantedMain;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public class DisenchantedTags {
    public static class Blocks {
        public static final TagKey<Block> EMPTY_TAG = createTag("advancement_disabler");

        private static TagKey<Block> createTag(String name) {
            return TagKey.create(Registries.BLOCK, DisenchantedMain.id(name));
        }
    }

    public static class Items {
        public static final TagKey<Item> EMPTY_TAG = createTag("advancement_disabler");

        public static final TagKey<Item> ARMOR_PLATING = createTag("armor_plating");
        public static final TagKey<Item> TABLET_FRAGMENTS = createTag("tablet_fragments");
        public static final TagKey<Item> DIAMOND_SMITHING_UPGRADE_TEMPLATES = createTag("diamond_smithing_upgrade_templates");

        public static final TagKey<Item> SAPLINGS = createTag("saplings");
        public static final TagKey<Item> SHELLS = createTag("shells");

        public static final TagKey<Item> POTIONS = createTag("potions");
        public static final TagKey<Item> UNBREAKABLE = createTag("unbreakable");

        public static final TagKey<Item> OBTAINABLE_SPAWN_EGGS = createTag("obtainable_spawn_eggs");

        public static final TagKey<Item> WOODEN_TOOLS = createTag("wooden_tools");
        public static final TagKey<Item> STONE_TOOLS = createTag("stone_tools");
        public static final TagKey<Item> COPPER_TOOLS = createTag("copper_tools");
        public static final TagKey<Item> GOLDEN_TOOLS = createTag("golden_tools");
        public static final TagKey<Item> IRON_TOOLS = createTag("iron_tools");
        public static final TagKey<Item> DIAMOND_TOOLS = createTag("diamond_tools");
        public static final TagKey<Item> NETHERITE_TOOLS = createTag("netherite_tools");

        public static final TagKey<Item> WOODEN_WEAPONS = createTag("wooden_weapons");
        public static final TagKey<Item> STONE_WEAPONS = createTag("stone_weapons");
        public static final TagKey<Item> COPPER_WEAPONS = createTag("copper_weapons");
        public static final TagKey<Item> GOLDEN_WEAPONS = createTag("golden_weapons");
        public static final TagKey<Item> IRON_WEAPONS = createTag("iron_weapons");
        public static final TagKey<Item> DIAMOND_WEAPONS = createTag("diamond_weapons");
        public static final TagKey<Item> NETHERITE_WEAPONS = createTag("netherite_weapons");

        public static final TagKey<Item> LEATHER_ARMOR = createTag("leather_armor");
        public static final TagKey<Item> CHAINMAIL_ARMOR = createTag("chainmail_armor");
        public static final TagKey<Item> COPPER_ARMOR = createTag("copper_armor");
        public static final TagKey<Item> GOLDEN_ARMOR = createTag("golden_armor");
        public static final TagKey<Item> IRON_ARMOR = createTag("iron_armor");
        public static final TagKey<Item> DIAMOND_ARMOR = createTag("diamond_armor");
        public static final TagKey<Item> NETHERITE_ARMOR = createTag("netherite_armor");

        public static final TagKey<Item> OTHER_TOOLS = createTag("other_tools");
        public static final TagKey<Item> MYTHICS = createTag("mythics");

        public static final TagKey<Item> ARROWS = createTag("arrows");
        public static final TagKey<Item> PRICKLY = createTag("prickly");

        public static final TagKey<Item> INNATE_SILK_TOUCH = createTag("innate_silktouch");
        public static final TagKey<Item> INNATE_FORTUNE = createTag("innate_fortune");

        public static final TagKey<Item> INNATE_BLAST_PROTECTION = createTag("innate_blast_protection");
        public static final TagKey<Item> INNATE_PROJECTILE_PROTECTION = createTag("innate_projectile_protection");
        public static final TagKey<Item> INNATE_FIRE_PROTECTION = createTag("innate_fire_protection");

        public static final TagKey<Item> INNATE_BANE_OF_ARTHROPODS = createTag("innate_bane_of_arthropods");
        public static final TagKey<Item> INNATE_KNOCKBACK = createTag("innate_knockback");
        public static final TagKey<Item> INNATE_KNOCKBACK_II = createTag("innate_knockback_ii");
        public static final TagKey<Item> INNATE_SWEEPING_EDGE = createTag("innate_sweeping_edge");
        public static final TagKey<Item> INNATE_SMITE = createTag("innate_smite");
        
        public static final TagKey<Item> INNATE_LOYALTY = createTag("innate_loyalty");

        public static final TagKey<Item> HAS_INNATE_ENCHANTMENTS = createTag("has_innate_enchantments");

        public static final TagKey<Item> ALL_TOOLS_AND_WEAPONS = createTag("all_tools_and_weapons");

        public static final TagKey<Item> GLINTLESS = createTag("glintless");
        public static final TagKey<Item> NO_ENDERCHEST = createTag("no_enderchest");

        private static TagKey<Item> createTag(String name) {
            return TagKey.create(Registries.ITEM, DisenchantedMain.id(name));
        }
    }
}
