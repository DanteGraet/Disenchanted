package net.midget807.disenchanted.registry;

import net.midget807.disenchanted.DisenchantedMain;
import net.midget807.disenchanted.component.TripleShotContents;
import net.midget807.disenchanted.datagen.DisenchantedDamageTypeTagProvider;
import net.midget807.disenchanted.item.AbyssopalegicShardItem;
import net.midget807.disenchanted.item.AerialiteShardItem;
import net.midget807.disenchanted.item.CustomSmithingTemplates;
import net.midget807.disenchanted.item.DraconianEdgeItem;
import net.midget807.disenchanted.item.FracturedShardItem;
import net.midget807.disenchanted.item.HeavyCrossbowItem;
import net.midget807.disenchanted.item.InfernalShardItem;
import net.midget807.disenchanted.item.LongbowItem;
import net.midget807.disenchanted.item.ScyllaItem;
import net.midget807.disenchanted.item.SkyFractureItem;
import net.midget807.disenchanted.item.TerminatorItem;
import net.midget807.disenchanted.item.arrow.EchoArrowItem;
import net.midget807.disenchanted.item.arrow.ExplosiveArrowItem;
import net.midget807.disenchanted.item.arrow.FrostArrowItem;
import net.midget807.disenchanted.item.arrow.MagicArrowItem;
import net.midget807.disenchanted.item.arrow.RicochetArrowItem;
import net.midget807.disenchanted.item.arrow.WarpArrowItem;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ShearsItem;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.component.DamageResistant;
import net.minecraft.world.item.component.Tool;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import net.minecraft.world.level.block.Blocks;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

public class DisenchantedItems {
    public static final Map<Identifier, Item> ITEMS = new HashMap<>();

    public static final Item OVERWORLD_TABLET = register("overworld_tablet", CustomSmithingTemplates::createDiamondUpgradeTemple);
    public static final Item UNDERWORLD_TABLET = register("underworld_tablet", CustomSmithingTemplates::createNetheriteUpgradeTemplate);

    public static final Item HARVEST_TABLET_FRAGMENT = register("harvest_tablet_fragment", Item::new);
    public static final Item VAULT_TABLET_FRAGMENT = register("vault_tablet_fragment", Item::new);
    public static final Item FORTRESS_TABLET_FRAGMENT = register("fortress_tablet_fragment", Item::new);
    public static final Item BASTION_TABLET_FRAGMENT = register("bastion_tablet_fragment", Item::new);

    public static final Item HEAVY_CRYSTAL = register("heavy_crystal", Item::new);

    public static final Item CUT_LEATHER = register("cut_leather", Item::new);
    public static final Item COPPER_PLATING = register("copper_plating", Item::new);
    public static final Item GILDED_PLATING = register("gilded_plating", Item::new);
    public static final Item CHAIN_MAIL = register("chain_mail", Item::new);
    public static final Item REINFORCED_IRON_PLATING = register("reinforced_iron_plating", Item::new);

    public static final Item DRACONIAN_EDGE = register("draconian_edge", properties -> new
            DraconianEdgeItem(properties
                    .stacksTo(1)
                    .component(DataComponents.TOOL, new Tool(List.of(
                            Tool.Rule.minesAndDrops(HolderSet.direct(Blocks.COBWEB.builtInRegistryHolder()), 15.0F)
                    ), 1.0F, 2, false))
                    .attributes(DraconianEdgeItem.addAttributes())
                    .delayedComponent(DataComponents.DAMAGE_RESISTANT, context -> new DamageResistant(context.getOrThrow(DisenchantedDamageTypeTagProvider.MYTHICS_IMMUNE_TO)))
            )
    );

    public static final Item SKY_FRACTURE = register("sky_fracture", properties -> new
            SkyFractureItem(properties
                    .stacksTo(1)
                    .spear(ToolMaterial.NETHERITE, 1.15F, 1.2F, 0.4F, 2.5F, 9.0F, 5.5F, 5.1F, 8.75F, 4.6F).attributes(SkyFractureItem.addAttributes())
                    .delayedComponent(DataComponents.DAMAGE_RESISTANT, context -> new DamageResistant(context.getOrThrow(DisenchantedDamageTypeTagProvider.MYTHICS_IMMUNE_TO)))
            )
    );

    public static final Item SCYLLA = register("scylla", properties -> new
                    ScyllaItem(properties
                    .stacksTo(1)
                    .component(DataComponents.TOOL, new Tool(List.of(
                            Tool.Rule.minesAndDrops(HolderSet.direct(Blocks.COBWEB.builtInRegistryHolder()), 15.0F)
                    ), 1.0F, 2, false))
                    .attributes(ScyllaItem.addAttributes())
                    .delayedComponent(DataComponents.DAMAGE_RESISTANT, context -> new DamageResistant(context.getOrThrow(DisenchantedDamageTypeTagProvider.MYTHICS_IMMUNE_TO)))
            )
    );

    public static final Item AEROLITE_MACE = register("aerolite_mace", properties -> new
                    Item(properties
                    .stacksTo(1)
                    .sword(ToolMaterial.NETHERITE, 2.0F, -2F)
                    .delayedComponent(DataComponents.DAMAGE_RESISTANT, context -> new DamageResistant(context.getOrThrow(DisenchantedDamageTypeTagProvider.MYTHICS_IMMUNE_TO)))
            )
    );

    public static final Item ABYSSAL_FANG = register("abyssal_fang", properties -> new AbyssopalegicShardItem(properties));
    public static final Item INFERNAL_SHARD = register("infernal_shard", properties -> new InfernalShardItem(properties));
    public static final Item FRACTURED_SHARD = register("fractured_shard", properties -> new FracturedShardItem(properties));
    public static final Item AERIALITE_SHARD = register("aerialite_shard", properties -> new AerialiteShardItem(properties));
    public static final Item CRYSTALLISED_AFFINITY = register("crystallised_affinity", Item::new);

    public static final Item HIGH_TENSILE_STRING = register("high_tensile_string", Item::new);
    public static final Item LONGBOW = register("longbow", properties -> new LongbowItem(properties.stacksTo(1)));
    public static final Item HEAVY_CROSSBOW = register("heavy_crossbow", properties -> new HeavyCrossbowItem(
            properties
                    .stacksTo(1)
                    .component(DisenchantedDataComponents.TRIPLE_SHOT_CONTENTS, TripleShotContents.EMPTY)
    ));
    public static final Item TERMINATOR = register("terminator", properties -> new TerminatorItem(properties.stacksTo(1)));

    public static final Item FROST_ARROW = register("frost_arrow", FrostArrowItem::new);
    public static final Item EXPLOSIVE_ARROW = register("explosive_arrow", ExplosiveArrowItem::new);
    public static final Item WARP_ARROW = register("warp_arrow", WarpArrowItem::new);
    public static final Item RICOCHET_ARROW = register("ricochet_arrow", RicochetArrowItem::new);
    public static final Item MAGIC_ARROW = register("magic_arrow", MagicArrowItem::new);
    public static final Item ECHO_ARROW = register("echo_arrow", EchoArrowItem::new);

    public static final Item COBWEB_CLEANERS = register("cobweb_cleaners", properties -> new ShearsItem(properties.component(DataComponents.TOOL, ShearsItem.createToolProperties())));

    private static Item register(String name, Function<Item.Properties, Item> function) {
        Identifier id = DisenchantedMain.id(name);
        Item registered = Registry.register(BuiltInRegistries.ITEM, id,
                function.apply(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, id)))
        );
        ITEMS.put(id, registered);
        return registered;
    }

    public static ResourceKey<Item> getResourceKey(Item item) {
        return BuiltInRegistries.ITEM.getResourceKey(item).get();
    }

    public static void registerModItems() {
        DisenchantedMain.LOGGER.info("Registering Disenchanted Items");
    }
}
