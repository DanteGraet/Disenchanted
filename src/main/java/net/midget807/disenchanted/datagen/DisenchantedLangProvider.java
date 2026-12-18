package net.midget807.disenchanted.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.midget807.disenchanted.registry.DisenchantedSounds;
import net.midget807.disenchanted.util.DisenchantedTextUtil;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.item.Item;

import java.util.concurrent.CompletableFuture;

import static net.midget807.disenchanted.registry.DisenchantedItems.ECHO_ARROW;
import static net.midget807.disenchanted.registry.DisenchantedItems.EXPLOSIVE_ARROW;
import static net.midget807.disenchanted.registry.DisenchantedItems.FROST_ARROW;
import static net.midget807.disenchanted.registry.DisenchantedItems.ITEMS;
import static net.midget807.disenchanted.registry.DisenchantedBlocks.BLOCKS;
import static net.midget807.disenchanted.registry.DisenchantedItems.MAGIC_ARROW;
import static net.midget807.disenchanted.registry.DisenchantedItems.RICOCHET_ARROW;

public class DisenchantedLangProvider extends FabricLanguageProvider {
    public DisenchantedLangProvider(FabricPackOutput packOutput, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(packOutput, "en_us", registryLookup);
    }

    @Override
    public void generateTranslations(HolderLookup.Provider provider, TranslationBuilder translationBuilder) {
        ITEMS.forEach((identifier, item) -> {
            String output = DisenchantedTextUtil.convertPathNameToName(identifier.getPath());
            translationBuilder.add(item, output);
        });

        BLOCKS.forEach((identifier, item) -> {
            String output = DisenchantedTextUtil.convertPathNameToName(identifier.getPath());
            translationBuilder.add(item, output);
        });

        addSmithingTooltips(translationBuilder, "diamond_upgrade.applies_to", "Iron Equipment");
        addSmithingTooltips(translationBuilder, "diamond_upgrade.ingredients", "Heavy Crystal");
        addSmithingTooltips(translationBuilder, "diamond_upgrade.base_slot_description", "Add iron armor, weapon, or tool");
        addSmithingTooltips(translationBuilder, "diamond_upgrade.additional_description", "Add Heavy Crystal");

        addSmithingTooltips(translationBuilder, "netherite_upgrade.applies_to", "Iron Equipment");
        addSmithingTooltips(translationBuilder, "netherite_upgrade.ingredients", "Netherite Ingot");
        addSmithingTooltips(translationBuilder, "netherite_upgrade.base_slot_description", "Add iron armor, weapon, or tool");
        addSmithingTooltips(translationBuilder, "netherite_upgrade.additional_description", "Add Netherite Ingot");


        //addLore(translationBuilder, "overworld_tablet", "Holds the artisanal secret of alloying iron with dense crystal. \\n \\n Upgrades Iron gear to Diamond. \\n \\n");
        //addLore(translationBuilder, "underworld_tablet", "Holds the ancient secret of smithing with the Forbidden Alloy. \\ n\\n Upgrades Iron gear to Netherite. \\n \\n");

        //addLore(translationBuilder, "harvest_tablet_fragment", "A fragment of knowledge which manifests in bountiful harvests. \\n \\n Has a small chance of dropping when harvesting crops or fishing in open waters. \\n \\n One half of an Overworld Tablet. \\n \\n");
        //addLore(translationBuilder, "vault_tablet_fragment", "A fragment of knowledge, long lost deep underground. \\n \\n Found primarily in trial chambers, or elsewhere in underground chests. \\n \\n One half of an Overworld Tablet. \\n \\n");
        //addLore(translationBuilder, "fortress_tablet_fragment", "A fragment of knowledge, stolen and stashed in nether fortresses. \\n \\n Found in fortress chests or dropped by Wither Skeletons. \\n \\n One half of an Underworld Tablet. \\n \\n");
        //addLore(translationBuilder, "bastion_tablet_fragment", "A fragment of knowledge, entrusted upon the Piglins. \\n \\n Barter with Piglins or raid bastion chests to find this fragment. \\n \\n One half of an Underworld Tablet. \\n \\n");

        //addLore(translationBuilder, "villager_invite", "A Villager's request to settle with you. Spawns a Villager. \\n");
        //addLore(translationBuilder, "goat_horn", "Upon blowing the horn, all players in a 5 block radius receive strength 1 for 60 seconds. Has a 5 minute cooldown.\\n");

        addLore(translationBuilder, "abyssopalegic_shard", "Holds the enchanted power of Scylla.");
        addLore(translationBuilder, "infernal_shard", "Holds the enchanted power of the Draconian Edge.");
        addLore(translationBuilder, "fractured_shard", "Holds the enchanted power of the Sky Fracture.");
        addLore(translationBuilder, "aerialite_shard", "Holds the enchanted power of the Aerialite Mace.");
        addLore(translationBuilder, "crystallised_affinity", "Brimming with ancient power of enchantments.");

        addLore(translationBuilder, "scylla", "The Fang of an Ancient Sea Creature. \\n \\n Hadal Blight \\n Applies Poison for 3s. \\n Abyssal Mark \\n On Every 5th Consecutive Hit, Deals Double Damage and Pulls Victim Towards You. \\n Eutrophication \\n Applies Weakness to Entities in Water Within a 5 Block Radius.");
        addLore(translationBuilder, "draconian_edge", "The Eternal Flame. \\n \\n Scorch - Removes 1min of Fire Resistance per hit. \\n Gain Permanent Fire Resistance. \\n \\n Vermilion Veil - When Falling Below 3 Hearts, Gain Resistance 2.");

        translationBuilder.add("container.disenchanted.fletching", "Fletching");
        translationBuilder.add("container.disenchanted.fletching.missing_base_tooltip", "Add A Base");

        addProgressionAdvancement(translationBuilder, "root", "Disenchanted", "And so it begins...");
        addProgressionAdvancement(translationBuilder, "stone_age", "Stone Age", "Mine stone with a wooden pickaxe");
        addProgressionAdvancement(translationBuilder, "iron_age", "Acquire Hardware", "Smelt your first iron ingot");

        addProgressionAdvancement(translationBuilder, "decent_tools", "Decent Tools", "Obtain an iron pickaxe");
        addProgressionAdvancement(translationBuilder, "rudimentary_armour", "Rudimentary Armour", "Craft chainmail armour");

        addProgressionAdvancement(translationBuilder, "diamonds", "Diamonds!", "Acquire diamonds");
        addProgressionAdvancement(translationBuilder, "improved_armour", "Improved Armour", "Craft stronger iron armour from reinforced iron plating");

        addProgressionAdvancement(translationBuilder, "volcanic_glass", "Volcanic Glass", "Obtain obsidian (an iron pickaxe now works too!)");
        addProgressionAdvancement(translationBuilder, "the_underworld", "We Need to Go Deeper", "Build, light, and enter a Nether Portal");

        addProgressionAdvancement(translationBuilder, "overworld_tablet", "Knowledge of the Artisans", "Obtain an Overworld Tablet by combining two tablet fragments");
        addProgressionAdvancement(translationBuilder, "paladins_armour", "Paladin's Armour", "Smith diamond armour using an Overworld Tablet and a Heavy Crystal");
        addProgressionAdvancement(translationBuilder, "tools_of_the_heavens", "Tools of the Heavens", "Smith diamond tools, which have innate silk touch");

        addProgressionAdvancement(translationBuilder, "underworld_tablet", "Knowledge of the Ancients", "Obtain an Underworld Tablet by combining two tablet fragments");
        addProgressionAdvancement(translationBuilder, "titans_armour", "Titan's Armour", "Smith netherite armour using an Underworld Tablet and a Netherite Ingot");
        addProgressionAdvancement(translationBuilder, "tools_of_the_underworld", "Tools of the Underworld", "Smith netherite tools, the best tools of them all");

        addMythicsAdvancement(translationBuilder, "root", "Mythics", "The most powerful weapons await you");
        addMythicsAdvancement(translationBuilder, "sky_fracture", "Spear of the Cosmos", "Wield the Sky Fracture");
        addMythicsAdvancement(translationBuilder, "aerolite_mace", "Mace of the Heavens", "Wield the Aerolite Mace");
        addMythicsAdvancement(translationBuilder, "scylla", "Dagger of the Deep Sea", "Wield Scylla's Blade");
        addMythicsAdvancement(translationBuilder, "draconian_edge", "Sword of the Inferno", "Wield the Draconian Edge");

        translationBuilder.add("item.disenchanted.custom_arrow_loadable", "Cannot be loaded in Crossbow");
        translationBuilder.add("item.disenchanted.heavy_crossbow.empty.description", "Can hold up to 3 stacks of Arrows");
        addCustomArrowDesciption(translationBuilder, FROST_ARROW, "Freezes water and slows enemies temporarily.");
        addCustomArrowDesciption(translationBuilder, EXPLOSIVE_ARROW, "Explodes on impact.");
        addCustomArrowDesciption(translationBuilder, RICOCHET_ARROW, "Bounces off blocks twice before landing.");
        addCustomArrowDesciption(translationBuilder, MAGIC_ARROW, "Flies through blocks for a short period of time. Ignores gravity and pierces mobs.");
        addCustomArrowDesciption(translationBuilder, ECHO_ARROW, "Pulses in a block periodically, revealing nearby entities in a 16 block radius.");

        translationBuilder.add("death.attack.pufferfish", "%s was pricked to death by Pufferfish");

        translationBuilder.add("jei.disenchanted.fletching", "Fletching");

        addSoundEvent(translationBuilder, DisenchantedSounds.SONAR_PULSE, "Sonar pulses");
        addSoundEvent(translationBuilder, DisenchantedSounds.HAHA, "Get fucked buddy");
        addSoundEvent(translationBuilder, DisenchantedSounds.CAT_LAUGH, "Smh my head...");
    }

    /** Adds translation for Smithing Template tooltips. Uses the prepended string of <blockquote><pre>"item.disenchanted.smithing_template."</pre></blockquote>. <br>
     * Example:
     * <blockquote><pre>
     *     "item.disenchanted.smithing_template.diamond_upgrade.applies_to"
     * </pre></blockquote>
     * @param append The details of the translation key following aforementioned prepended string. Note: do not add the "." at the start of this argument.
     * @param translation The output translation.
     * */
    public static void addSmithingTooltips(TranslationBuilder translationBuilder, String append, String translation) {
        translationBuilder.add("item.disenchanted.smithing_template.".concat(append), translation);
    }

    /** Adds translation for Disenchanted's custom lore.
     *
     * @param translationBuilder translationBuilder
     * @param append The id of the lore translation
     * @param translation Content of the translation.
     */
    public static void addLore(TranslationBuilder translationBuilder, String append, String translation) {
        translationBuilder.add("item.disenchanted.lore.".concat(append), translation);
    }

    /** Adds translation for Disenchanted's custom progression advancements. Defines both a title and description for a given advancement under the following translation key: <blockquote><pre>advancements.progression.[append]</pre></blockquote>
     * @param translationBuilder translationBuilder
     * @param append The id of the advancement, eg "decent_tools"
     * @param title The title of the Advancement, eg "Decent Tools"
     * @param description The description of the Advancement, eg "Obtain an Iron Pickaxe"
     */
    public static void addProgressionAdvancement(TranslationBuilder translationBuilder, String append, String title, String description) {
        translationBuilder.add("advancements.disenchanted.progression.".concat(append).concat(".title"), title);
        translationBuilder.add("advancements.disenchanted.progression.".concat(append).concat(".description"), description);
    }

    /** Adds translation for Disenchanted's custom mythics advancements.
     * Defines both a title and description for a given advancement under the following translation key:
     * <blockquote><pre>
     *     advancements.disenchanted.progression.[append]
     * </pre></blockquote>
     * @param translationBuilder translationBuilder
     * @param append The id of the advancement, eg "decent_tools"
     * @param title The title of the Advancement, eg "Decent Tools"
     * @param description The description of the Advancement, eg "Obtain an Iron Pickaxe"
     */
    public static void addMythicsAdvancement(TranslationBuilder translationBuilder, String append, String title, String description) {
        translationBuilder.add("advancements.disenchanted.mythics.".concat(append).concat(".title"), title);
        translationBuilder.add("advancements.disenchanted.mythics.".concat(append).concat(".description"), description);
    }

    /** Adds translation for Disenchanted's custom arrows' description. Defines it under the following translation key:
     * <blockquote><pre>
     *     item.disenchanted.[item].desc
     * </pre></blockquote>
     * @param translationBuilder translationBuilder
     * @param item The custom arrow item
     * @param description The custom arrow's description
     */
    public static void addCustomArrowDesciption(TranslationBuilder translationBuilder, Item item, String description) {
        ITEMS.forEach((identifier, item1) -> {
            if (item1.equals(item)) {
                translationBuilder.add("item.disenchanted." + identifier.getPath() + ".desc", description);
            }
        });
    }

    public static void addSoundEvent(TranslationBuilder translationBuilder, SoundEvent soundEvent, String translation) {
        Identifier identifier = BuiltInRegistries.SOUND_EVENT.getKey(soundEvent);
        translationBuilder.add("sound.disenchanted." + identifier.getPath(), translation);
    }
}
