package net.midget807.disenchanted.event;

import net.fabricmc.fabric.api.item.v1.DefaultItemComponentEvents;
import net.midget807.disenchanted.DisenchantedMain;
import net.midget807.disenchanted.component.BypassedAttributeTooltip;
import net.midget807.disenchanted.component.ExpandableTooltip;
import net.midget807.disenchanted.registry.DisenchantedDataComponents;
import net.midget807.disenchanted.util.DisenchantedTags;
import net.minecraft.ChatFormatting;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.HolderOwner;
import net.minecraft.core.MappedRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.TextColor;
import net.minecraft.util.Unit;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.component.ItemLore;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.item.component.UseCooldown;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.item.enchantment.ItemEnchantments;

import java.util.List;
import java.util.Objects;

import static net.minecraft.core.component.DataComponents.*;

@SuppressWarnings("Convert2MethodRef")
public class DefaultItemComponentListener {
    public static void execute() {
        DefaultItemComponentEvents.MODIFY.register(context -> {

            context.modify(Items.ENCHANTING_TABLE, builder -> modifyEnchantingTable(builder));
            context.modify(Items.GRINDSTONE, builder -> modifyGrindstone(builder));
            
            context.modify(Items.VILLAGER_SPAWN_EGG, builder -> modifyVillagerSpawnEgg(builder));
            context.modify(Items.GOAT_HORN, builder -> modifyGoatHorn(builder));
            context.modify(Items.NETHERITE_HORSE_ARMOR, builder -> modifyNetheriteHorseArmor(builder));

            context.modify(Items.WIND_CHARGE, builder -> modifyWindCharge(builder));
            context.modify(Items.ENDER_PEARL, builder -> modifyEnderPearl(builder));

            //to compensate for enchantment glint no longer affecting rarity (see ItemStackMixin) i've manually re-epic'ed these items
            context.modify(Items.ENCHANTED_GOLDEN_APPLE, builder -> makeEpic(builder));
            context.modify(Items.NETHER_STAR, builder -> makeEpic(builder));
            context.modify(Items.END_CRYSTAL, builder -> makeEpic(builder));

            context.modify(Items.LEATHER_BOOTS, builder -> modifyLeatherBoots(builder));
            context.modify(Items.LEATHER_LEGGINGS, builder -> modifyLeatherLeggings(builder));
            context.modify(Items.LEATHER_CHESTPLATE, builder -> modifyLeatherChestplate(builder));
            context.modify(Items.LEATHER_HELMET, builder -> modifyLeatherHelmet(builder));

            context.modify(Items.COPPER_BOOTS, builder -> modifyCopperBoots(builder));
            context.modify(Items.COPPER_LEGGINGS, builder -> modifyCopperLeggings(builder));
            context.modify(Items.COPPER_CHESTPLATE, builder -> modifyCopperChestplate(builder));
            context.modify(Items.COPPER_HELMET, builder -> modifyCopperHelmet(builder));

            context.modify(Items.GOLDEN_BOOTS, builder -> modifyGoldenBoots(builder));
            context.modify(Items.GOLDEN_LEGGINGS, builder -> modifyGoldenLeggings(builder));
            context.modify(Items.GOLDEN_CHESTPLATE, builder -> modifyGoldenChestplate(builder));
            context.modify(Items.GOLDEN_HELMET, builder -> modifyGoldenHelmet(builder));

            context.modify(Items.CHAINMAIL_BOOTS, builder -> modifyChainmailBoots(builder));
            context.modify(Items.CHAINMAIL_LEGGINGS, builder -> modifyChainmailLeggings(builder));
            context.modify(Items.CHAINMAIL_CHESTPLATE, builder -> modifyChainmailChestplate(builder));
            context.modify(Items.CHAINMAIL_HELMET, builder -> modifyChainmailHelmet(builder));

            context.modify(Items.IRON_BOOTS, builder -> modifyIronBoots(builder));
            context.modify(Items.IRON_LEGGINGS, builder -> modifyIronLeggings(builder));
            context.modify(Items.IRON_CHESTPLATE, builder -> modifyIronChestplate(builder));
            context.modify(Items.IRON_HELMET, builder -> modifyIronHelmet(builder));

            context.modify(Items.DIAMOND_BOOTS, builder -> modifyDiamondBoots(builder));
            context.modify(Items.DIAMOND_LEGGINGS, builder -> modifyDiamondLeggings(builder));
            context.modify(Items.DIAMOND_CHESTPLATE, builder -> modifyDiamondChestplate(builder));
            context.modify(Items.DIAMOND_HELMET, builder -> modifyDiamondHelmet(builder));

            context.modify(Items.NETHERITE_BOOTS, builder -> modifyNetheriteBoots(builder));
            context.modify(Items.NETHERITE_LEGGINGS, builder -> modifyNetheriteLeggings(builder));
            context.modify(Items.NETHERITE_CHESTPLATE, builder -> modifyNetheriteChestplate(builder));
            context.modify(Items.NETHERITE_HELMET, builder -> modifyNetheriteHelmet(builder));

            BuiltInRegistries.ITEM.forEach(item -> {
                ItemStack stack = new ItemStack(item);

                if (stack.get(TOOL) != null || stack.get(WEAPON) != null || stack.is(DisenchantedTags.Items.UNBREAKABLE)) {

                    // Makes all tools and weapons, and items in the Unbreakable tag unbreakable and hide the tooltip
                    context.modify(item, builder -> builder.set(UNBREAKABLE, Unit.INSTANCE));
                    context.modify(item, builder -> builder.set(TOOLTIP_DISPLAY,
                            builder.getOrDefault(TOOLTIP_DISPLAY, TooltipDisplay.DEFAULT)
                            .withHidden(UNBREAKABLE, true)));

                    // Tool material base modifiers
                    if (stack.is(DisenchantedTags.Items.COPPER_TOOLS) && stack.get(ATTRIBUTE_MODIFIERS) != null) {

                        ItemAttributeModifiers itemAttributeModifiers = stack.get(ATTRIBUTE_MODIFIERS)
                                .withModifierAdded(
                                        Attributes.MINING_EFFICIENCY,
                                        new AttributeModifier(DisenchantedMain.id("tool_efficiency"), 5.0, AttributeModifier.Operation.ADD_VALUE),
                                        EquipmentSlotGroup.MAINHAND
                                );

                        context.modify(item, builder -> builder.set(ATTRIBUTE_MODIFIERS, itemAttributeModifiers));
                    }

                    if (stack.is(DisenchantedTags.Items.IRON_TOOLS) && stack.get(ATTRIBUTE_MODIFIERS) != null) {

                        ItemAttributeModifiers itemAttributeModifiers = stack.get(ATTRIBUTE_MODIFIERS)
                                .withModifierAdded(
                                        Attributes.MINING_EFFICIENCY,
                                        new AttributeModifier(DisenchantedMain.id("tool_efficiency"), 5.0, AttributeModifier.Operation.ADD_VALUE),
                                        EquipmentSlotGroup.MAINHAND
                                );

                        context.modify(item, builder -> builder.set(ATTRIBUTE_MODIFIERS, itemAttributeModifiers));
                    }

                    if (stack.is(DisenchantedTags.Items.GOLDEN_TOOLS) && stack.get(ATTRIBUTE_MODIFIERS) != null) {

                        ItemAttributeModifiers itemAttributeModifiers = stack.get(ATTRIBUTE_MODIFIERS)
                                .withModifierAdded(
                                        Attributes.MINING_EFFICIENCY,
                                        new AttributeModifier(DisenchantedMain.id("tool_efficiency"), 5.0, AttributeModifier.Operation.ADD_VALUE),
                                        EquipmentSlotGroup.MAINHAND
                                );

                        context.modify(item, builder -> builder.set(ATTRIBUTE_MODIFIERS, itemAttributeModifiers));
                    }

                    if (stack.is(DisenchantedTags.Items.DIAMOND_TOOLS) && stack.get(ATTRIBUTE_MODIFIERS) != null) {

                        context.modify(item, builder -> builder.set(ENCHANTMENT_GLINT_OVERRIDE,true));
                        context.modify(item, builder -> builder.set(RARITY, Rarity.RARE));

                        ItemAttributeModifiers itemAttributeModifiers = stack.get(ATTRIBUTE_MODIFIERS)
                                .withModifierAdded(
                                        Attributes.MINING_EFFICIENCY,
                                        new AttributeModifier(DisenchantedMain.id("tool_efficiency"), 25.0, AttributeModifier.Operation.ADD_VALUE),
                                        EquipmentSlotGroup.MAINHAND
                                );

                        context.modify(item, builder -> builder.set(ATTRIBUTE_MODIFIERS, itemAttributeModifiers));
                    }

                    if (stack.is(DisenchantedTags.Items.NETHERITE_TOOLS) && stack.get(ATTRIBUTE_MODIFIERS) != null) {

                        context.modify(item, builder -> builder.set(ENCHANTMENT_GLINT_OVERRIDE,true));
                        context.modify(item, builder -> builder.set(RARITY, Rarity.RARE));

                        ItemAttributeModifiers itemAttributeModifiers = stack.get(ATTRIBUTE_MODIFIERS)
                                .withModifierAdded(
                                        Attributes.MINING_EFFICIENCY,
                                        new AttributeModifier(DisenchantedMain.id("tool_efficiency"), 25.0, AttributeModifier.Operation.ADD_VALUE),
                                        EquipmentSlotGroup.MAINHAND
                                );

                        context.modify(item, builder -> builder.set(ATTRIBUTE_MODIFIERS, itemAttributeModifiers));
                    }

                    if (stack.is(DisenchantedTags.Items.DIAMOND_WEAPONS)) {

                        context.modify(item, builder -> builder.set(ENCHANTMENT_GLINT_OVERRIDE,true));
                        context.modify(item, builder -> builder.set(RARITY, Rarity.RARE));

                    }

                    if (stack.is(DisenchantedTags.Items.NETHERITE_WEAPONS)) {

                        context.modify(item, builder -> builder.set(ENCHANTMENT_GLINT_OVERRIDE,true));
                        context.modify(item, builder -> builder.set(RARITY, Rarity.RARE));

                    }

                    if (stack.is(DisenchantedTags.Items.HAS_INNATE_ENCHANTMENTS)) {

                        //context.modify(item, builder -> builder.set(DataComponents.ENCHANTMENT_GLINT_OVERRIDE,false));
                        context.modify(item, builder -> builder.set(TOOLTIP_DISPLAY,
                                builder.getOrDefault(TOOLTIP_DISPLAY, TooltipDisplay.DEFAULT)
                                .withHidden(ENCHANTMENTS, false)));

                        if (stack.is(DisenchantedTags.Items.INNATE_SILK_TOUCH)) {

                            context.modify(item, (builder, lookupProvider, item1) -> {
                                ItemEnchantments itemEnchantments = builder.getOrDefault(ENCHANTMENTS, ItemEnchantments.EMPTY);
                                ItemEnchantments.Mutable mutable = new ItemEnchantments.Mutable(itemEnchantments);
                                Holder<Enchantment> holder = lookupProvider.lookupOrThrow(Registries.ENCHANTMENT)
                                        .getOrThrow(Enchantments.SILK_TOUCH);
                                mutable.set(holder, 1);
                                builder.set(ENCHANTMENTS, mutable.toImmutable());
                            });

                        }

                        if (stack.is(DisenchantedTags.Items.INNATE_FORTUNE)) {

                            context.modify(item, (builder, lookupProvider, item1) -> {
                                ItemEnchantments itemEnchantments = builder.getOrDefault(ENCHANTMENTS, ItemEnchantments.EMPTY);
                                ItemEnchantments.Mutable mutable = new ItemEnchantments.Mutable(itemEnchantments);
                                Holder<Enchantment> holder = lookupProvider.lookupOrThrow(Registries.ENCHANTMENT)
                                        .getOrThrow(Enchantments.FORTUNE);
                                mutable.set(holder, 2);
                                builder.set(ENCHANTMENTS, mutable.toImmutable());
                            });

                        }

                        if (stack.is(DisenchantedTags.Items.INNATE_BLAST_PROTECTION)) {

                            context.modify(item, (builder, lookupProvider, item1) -> {
                                ItemEnchantments itemEnchantments = builder.getOrDefault(ENCHANTMENTS, ItemEnchantments.EMPTY);
                                ItemEnchantments.Mutable mutable = new ItemEnchantments.Mutable(itemEnchantments);
                                Holder<Enchantment> holder = lookupProvider.lookupOrThrow(Registries.ENCHANTMENT)
                                        .getOrThrow(Enchantments.BLAST_PROTECTION);
                                mutable.set(holder, 2);
                                builder.set(ENCHANTMENTS, mutable.toImmutable());
                            });

                        }

                        if (stack.is(DisenchantedTags.Items.INNATE_PROJECTILE_PROTECTION)) {

                            context.modify(item, (builder, lookupProvider, item1) -> {
                                ItemEnchantments itemEnchantments = builder.getOrDefault(ENCHANTMENTS, ItemEnchantments.EMPTY);
                                ItemEnchantments.Mutable mutable = new ItemEnchantments.Mutable(itemEnchantments);
                                Holder<Enchantment> holder = lookupProvider.lookupOrThrow(Registries.ENCHANTMENT)
                                        .getOrThrow(Enchantments.PROJECTILE_PROTECTION);
                                mutable.set(holder, 2);
                                builder.set(ENCHANTMENTS, mutable.toImmutable());
                            });

                        }

                        if (stack.is(DisenchantedTags.Items.INNATE_FIRE_PROTECTION)) {

                            context.modify(item, (builder, lookupProvider, item1) -> {
                                ItemEnchantments itemEnchantments = builder.getOrDefault(ENCHANTMENTS, ItemEnchantments.EMPTY);
                                ItemEnchantments.Mutable mutable = new ItemEnchantments.Mutable(itemEnchantments);
                                Holder<Enchantment> holder = lookupProvider.lookupOrThrow(Registries.ENCHANTMENT)
                                        .getOrThrow(Enchantments.FIRE_PROTECTION);
                                mutable.set(holder, 2);
                                builder.set(ENCHANTMENTS, mutable.toImmutable());
                            });

                        }

                        if (stack.is(DisenchantedTags.Items.INNATE_BANE_OF_ARTHROPODS)) {

                            context.modify(item, (builder, lookupProvider, item1) -> {
                                ItemEnchantments itemEnchantments = builder.getOrDefault(ENCHANTMENTS, ItemEnchantments.EMPTY);
                                ItemEnchantments.Mutable mutable = new ItemEnchantments.Mutable(itemEnchantments);
                                Holder<Enchantment> holder = lookupProvider.lookupOrThrow(Registries.ENCHANTMENT)
                                        .getOrThrow(Enchantments.BANE_OF_ARTHROPODS);
                                mutable.set(holder, 3);
                                builder.set(ENCHANTMENTS, mutable.toImmutable());
                            });

                        }

                        if (stack.is(DisenchantedTags.Items.INNATE_KNOCKBACK)) {

                            context.modify(item, (builder, lookupProvider, item1) -> {
                                ItemEnchantments itemEnchantments = builder.getOrDefault(ENCHANTMENTS, ItemEnchantments.EMPTY);
                                ItemEnchantments.Mutable mutable = new ItemEnchantments.Mutable(itemEnchantments);
                                Holder<Enchantment> holder = lookupProvider.lookupOrThrow(Registries.ENCHANTMENT)
                                        .getOrThrow(Enchantments.KNOCKBACK);
                                mutable.set(holder, 1);
                                builder.set(ENCHANTMENTS, mutable.toImmutable());
                            });

                        }

                        if (stack.is(DisenchantedTags.Items.INNATE_KNOCKBACK_II)) {

                            context.modify(item, (builder, lookupProvider, item1) -> {
                                ItemEnchantments itemEnchantments = builder.getOrDefault(ENCHANTMENTS, ItemEnchantments.EMPTY);
                                ItemEnchantments.Mutable mutable = new ItemEnchantments.Mutable(itemEnchantments);
                                Holder<Enchantment> holder = lookupProvider.lookupOrThrow(Registries.ENCHANTMENT)
                                        .getOrThrow(Enchantments.KNOCKBACK);
                                mutable.set(holder, 2); //YOUR'E OUTVOTED ON THIS ONE YIBIN!!!!!!
                                builder.set(ENCHANTMENTS, mutable.toImmutable());
                            });

                        }

                        if (stack.is(DisenchantedTags.Items.INNATE_SWEEPING_EDGE)) {

                            context.modify(item, (builder, lookupProvider, item1) -> {
                                ItemEnchantments itemEnchantments = builder.getOrDefault(ENCHANTMENTS, ItemEnchantments.EMPTY);
                                ItemEnchantments.Mutable mutable = new ItemEnchantments.Mutable(itemEnchantments);
                                Holder<Enchantment> holder = lookupProvider.lookupOrThrow(Registries.ENCHANTMENT)
                                        .getOrThrow(Enchantments.SWEEPING_EDGE);
                                mutable.set(holder, 3);
                                builder.set(ENCHANTMENTS, mutable.toImmutable());
                            });

                        }

                        if (stack.is(DisenchantedTags.Items.INNATE_SMITE)) {

                            context.modify(item, (builder, lookupProvider, item1) -> {
                                ItemEnchantments itemEnchantments = builder.getOrDefault(ENCHANTMENTS, ItemEnchantments.EMPTY);
                                ItemEnchantments.Mutable mutable = new ItemEnchantments.Mutable(itemEnchantments);
                                Holder<Enchantment> holder = lookupProvider.lookupOrThrow(Registries.ENCHANTMENT)
                                        .getOrThrow(Enchantments.SMITE);
                                mutable.set(holder, 3);
                                builder.set(ENCHANTMENTS, mutable.toImmutable());
                            });

                        }

                        if (stack.is(DisenchantedTags.Items.INNATE_LOYALTY)) {

                            context.modify(item, (builder, lookupProvider, item1) -> {
                                ItemEnchantments itemEnchantments = builder.getOrDefault(ENCHANTMENTS, ItemEnchantments.EMPTY);
                                ItemEnchantments.Mutable mutable = new ItemEnchantments.Mutable(itemEnchantments);
                                Holder<Enchantment> holder = lookupProvider.lookupOrThrow(Registries.ENCHANTMENT)
                                        .getOrThrow(Enchantments.LOYALTY);
                                mutable.set(holder, 3);
                                builder.set(ENCHANTMENTS, mutable.toImmutable());
                            });

                        }



                    }


                }

                if (stack.is(DisenchantedTags.Items.OBTAINABLE_SPAWN_EGGS)) {

                    //makes (survival-obtainable) spawn eggs stack to one
                    context.modify(item, builder -> builder.set(MAX_STACK_SIZE, 1));

                }


            });
        });
    }

    //Misc
    private static void modifyEnchantingTable(DataComponentMap.Builder builder) {
        builder.set(ITEM_NAME, Component.literal("Table of Inspiration"));
        builder.set(LORE, new ItemLore(List.of(
                Component.translatable("block.minecraft.enchanting_table").withStyle(Style.EMPTY.withColor(ChatFormatting.DARK_GRAY).withItalic(false))
        )));

        builder.set(DisenchantedDataComponents.EXPANDABLE_TOOLTIP, ExpandableTooltip.create(List.of(
                Component.literal("Allows you to manifest your ").withStyle(Style.EMPTY.withColor(ChatFormatting.GRAY)),
                Component.literal("experience levels ").withStyle(Style.EMPTY.withColor(ChatFormatting.WHITE)),
                Component.literal("in physical form. \\n \\n Right-click the table to convert experience levels into a ").withStyle(Style.EMPTY.withColor(ChatFormatting.GRAY)),
                Component.literal("random armour trim").withStyle(Style.EMPTY.withColor(ChatFormatting.WHITE)),
                Component.literal(". \\n \\n Using the table with ").withStyle(Style.EMPTY.withColor(ChatFormatting.GRAY)),
                Component.literal("40 levels ").withStyle(Style.EMPTY.withColor(ChatFormatting.GREEN)),
                Component.literal("or more consumes ").withStyle(Style.EMPTY.withColor(ChatFormatting.GRAY)),
                Component.literal("extra experience").withStyle(Style.EMPTY.withColor(ChatFormatting.WHITE)),
                Component.literal(", but guarantees a ").withStyle(Style.EMPTY.withColor(ChatFormatting.GRAY)),
                Component.literal("rare ").withStyle(Style.EMPTY.withColor(ChatFormatting.WHITE)),
                Component.literal("armour trim. \\n \\n Using an ").withStyle(Style.EMPTY.withColor(ChatFormatting.GRAY)),
                Component.literal("amethyst shard ").withStyle(Style.EMPTY.withColor(ChatFormatting.LIGHT_PURPLE)),
                Component.literal("at the table may yield interesting results...").withStyle(Style.EMPTY.withColor(ChatFormatting.GRAY))
        )));

        builder.set(RARITY, Rarity.RARE);

    }

    private static void modifyGrindstone(DataComponentMap.Builder builder) {

        builder.set(DisenchantedDataComponents.EXPANDABLE_TOOLTIP, ExpandableTooltip.create(List.of(
                Component.literal("Ready your tools! \\n \\n Right-click the grindstone with any tool to receive ").withStyle(Style.EMPTY.withColor(ChatFormatting.GRAY)),
                Component.literal("Haste I ").withStyle(Style.EMPTY.withColor(ChatFormatting.GOLD)),
                Component.literal("for 20 minutes.").withStyle(Style.EMPTY.withColor(ChatFormatting.GRAY))
        )));

    }

    private static void modifyVillagerSpawnEgg(DataComponentMap.Builder builder) {
        builder.set(ITEM_NAME, Component.literal("Villager's Request"));
        builder.set(DisenchantedDataComponents.EXPANDABLE_TOOLTIP, ExpandableTooltip.create(List.of(
                Component.literal("A Villager's request to settle with you.").withStyle(Style.EMPTY.withColor(ChatFormatting.GRAY)),
                Component.literal("Spawns a Villager ").withStyle(Style.EMPTY.withColor(ChatFormatting.WHITE)),
                Component.literal("on use.").withStyle(Style.EMPTY.withColor(ChatFormatting.GRAY))
        )));

        builder.set(RARITY, Rarity.UNCOMMON);

    }

    private static void modifyGoatHorn(DataComponentMap.Builder builder) {
        builder.set(ITEM_NAME, Component.literal("Battle Horn"));
        builder.set(DisenchantedDataComponents.EXPANDABLE_TOOLTIP, ExpandableTooltip.create(List.of(
                Component.literal("Upon blowing the horn, all players in a ").withStyle(Style.EMPTY.withColor(ChatFormatting.GRAY)),
                Component.literal("5-block radius ").withStyle(Style.EMPTY.withColor(ChatFormatting.WHITE)),
                Component.literal("receive ").withStyle(Style.EMPTY.withColor(ChatFormatting.GRAY)),
                Component.literal("Strength I ").withStyle(Style.EMPTY.withColor(ChatFormatting.GOLD)),
                Component.literal("for ").withStyle(Style.EMPTY.withColor(ChatFormatting.GRAY)),
                Component.literal("60 seconds").withStyle(Style.EMPTY.withColor(ChatFormatting.WHITE)),
                Component.literal(". \\n \\n Has a ").withStyle(Style.EMPTY.withColor(ChatFormatting.GRAY)),
                Component.literal("5 minute ").withStyle(Style.EMPTY.withColor(ChatFormatting.WHITE)),
                Component.literal("cooldown.").withStyle(Style.EMPTY.withColor(ChatFormatting.GRAY))
        )));
    }

    private static void modifyWindCharge(DataComponentMap.Builder builder) {
        builder.set(USE_COOLDOWN, new UseCooldown(1.5F));
    }

    private static void makeEpic(DataComponentMap.Builder builder) {
        builder.set(RARITY, Rarity.EPIC);
    }

    private static void modifyEnderPearl(DataComponentMap.Builder builder) {
        builder.set(USE_COOLDOWN, new UseCooldown(60.0F));
    }

    private static void modifyNetheriteHorseArmor(DataComponentMap.Builder builder) {

        builder.set(ATTRIBUTE_MODIFIERS, ItemAttributeModifiers.builder()
                .add(
                        Attributes.ARMOR,
                        new AttributeModifier(
                                DisenchantedMain.id("armor"),
                                19,
                                AttributeModifier.Operation.ADD_VALUE
                        ),
                        EquipmentSlotGroup.ARMOR
                ).add(
                        Attributes.ARMOR_TOUGHNESS,
                        new AttributeModifier(
                                DisenchantedMain.id("toughness"),
                                3,
                                AttributeModifier.Operation.ADD_VALUE
                        ),
                        EquipmentSlotGroup.ARMOR
                ).add(
                        Attributes.KNOCKBACK_RESISTANCE,
                        new AttributeModifier(
                                DisenchantedMain.id("kbres"),
                                0.1,
                                AttributeModifier.Operation.ADD_VALUE
                        ),
                        EquipmentSlotGroup.ARMOR
                ).add(
                        Attributes.MOVEMENT_SPEED,
                        new AttributeModifier(
                                DisenchantedMain.id("speed"),
                                -0.25,
                                AttributeModifier.Operation.ADD_MULTIPLIED_BASE
                        ),
                        EquipmentSlotGroup.ARMOR
                ).build()
        );

    }

    //Leather Armour
    private static void modifyLeatherBoots(DataComponentMap.Builder builder) {
        builder.set(ITEM_NAME, Component.literal("Wanderer's Boots"));
        builder.set(LORE, new ItemLore(List.of(
                Component.literal("Leather Armour").withStyle(Style.EMPTY.withColor(ChatFormatting.DARK_GRAY).withItalic(false))
        )));

        builder.set(ATTRIBUTE_MODIFIERS, ItemAttributeModifiers.builder()
                .add(
                        Attributes.ARMOR,
                        new AttributeModifier(
                                DisenchantedMain.id("armour_boots"),
                                1,
                                AttributeModifier.Operation.ADD_VALUE
                        ),
                        EquipmentSlotGroup.FEET
                ).add(

                        Attributes.FALL_DAMAGE_MULTIPLIER,
                        new AttributeModifier(
                                DisenchantedMain.id("feather_falling"),
                                -0.5,
                                AttributeModifier.Operation.ADD_VALUE
                        ),
                        EquipmentSlotGroup.FEET
                )
                .build()
        );

        builder.set(UNBREAKABLE, Unit.INSTANCE);

        builder.set(
                TOOLTIP_DISPLAY,
                builder.getOrDefault(TOOLTIP_DISPLAY, TooltipDisplay.DEFAULT)
                        .withHidden(UNBREAKABLE, true)
        );
    }

    private static void modifyLeatherLeggings(DataComponentMap.Builder builder) {
        builder.set(ITEM_NAME, Component.literal("Wanderer's Pants"));
        builder.set(LORE, new ItemLore(List.of(
                Component.literal("Leather Armour").withStyle(Style.EMPTY.withColor(ChatFormatting.DARK_GRAY).withItalic(false))
        )));

        builder.set(ATTRIBUTE_MODIFIERS, ItemAttributeModifiers.builder()
                .add(
                        Attributes.ARMOR,
                        new AttributeModifier(
                                DisenchantedMain.id("armour_leggings"),
                                2,
                                AttributeModifier.Operation.ADD_VALUE
                        ),
                        EquipmentSlotGroup.LEGS
                ).add(
                        Attributes.SNEAKING_SPEED,
                        new AttributeModifier(
                                DisenchantedMain.id("swift_sneak"),
                                0.45,
                                AttributeModifier.Operation.ADD_VALUE
                        ),
                        EquipmentSlotGroup.LEGS
                )
                .build()
        );

        builder.set(UNBREAKABLE, Unit.INSTANCE);

        builder.set(
                TOOLTIP_DISPLAY,
                builder.getOrDefault(TOOLTIP_DISPLAY, TooltipDisplay.DEFAULT)
                        .withHidden(UNBREAKABLE, true)
        );
    }


    private static void modifyLeatherChestplate(DataComponentMap.Builder builder) {
        builder.set(ITEM_NAME, Component.literal("Wanderer's Tunic"));
        builder.set(LORE, new ItemLore(List.of(
                Component.literal("Leather Armour").withStyle(Style.EMPTY.withColor(ChatFormatting.DARK_GRAY).withItalic(false))
        )));

        builder.set(ATTRIBUTE_MODIFIERS, ItemAttributeModifiers.builder()
                .add(
                        Attributes.ARMOR,
                        new AttributeModifier(
                                DisenchantedMain.id("armour_chestplate"),
                                3,
                                AttributeModifier.Operation.ADD_VALUE
                        ),
                        EquipmentSlotGroup.CHEST
                ).add(

                        Attributes.BLOCK_INTERACTION_RANGE,
                        new AttributeModifier(
                                DisenchantedMain.id("reach"),
                                1,
                                AttributeModifier.Operation.ADD_VALUE
                        ),
                        EquipmentSlotGroup.CHEST
                )
                .build()
        );

        builder.set(UNBREAKABLE, Unit.INSTANCE);

        builder.set(
                TOOLTIP_DISPLAY,
                builder.getOrDefault(TOOLTIP_DISPLAY, TooltipDisplay.DEFAULT)
                        .withHidden(UNBREAKABLE, true)
        );
    }

    private static void modifyLeatherHelmet(DataComponentMap.Builder builder) {
        builder.set(ITEM_NAME, Component.literal("Wanderer's Cap"));
        builder.set(LORE, new ItemLore(List.of(
                Component.literal("Leather Armour").withStyle(Style.EMPTY.withColor(ChatFormatting.DARK_GRAY).withItalic(false))
        )));

        builder.set(ATTRIBUTE_MODIFIERS, ItemAttributeModifiers.builder()
                .add(
                        Attributes.ARMOR,
                        new AttributeModifier(
                                DisenchantedMain.id("armour_helmet"),
                                1,
                                AttributeModifier.Operation.ADD_VALUE
                        ),
                        EquipmentSlotGroup.HEAD
                ).add(
                        Attributes.SAFE_FALL_DISTANCE,
                        new AttributeModifier(
                                DisenchantedMain.id("safe_fall"),
                                3,
                                AttributeModifier.Operation.ADD_VALUE
                        ),
                        EquipmentSlotGroup.HEAD
                )
                .build()
        );

        builder.set(UNBREAKABLE, Unit.INSTANCE);

        builder.set(
                TOOLTIP_DISPLAY,
                builder.getOrDefault(TOOLTIP_DISPLAY, TooltipDisplay.DEFAULT)
                        .withHidden(UNBREAKABLE, true)
        );
    }

    //Copper Armour
    private static void modifyCopperBoots(DataComponentMap.Builder builder) {
        builder.set(ITEM_NAME, Component.literal("Diver's Boots"));
        builder.set(LORE, new ItemLore(List.of(
                Component.literal("Copper Armour").withStyle(Style.EMPTY.withColor(ChatFormatting.DARK_GRAY).withItalic(false))
        )));

        builder.set(ATTRIBUTE_MODIFIERS, ItemAttributeModifiers.builder()
                .add(
                        Attributes.ARMOR,
                        new AttributeModifier(
                                DisenchantedMain.id("armour_boots"),
                                1,
                                AttributeModifier.Operation.ADD_VALUE
                        ),
                        EquipmentSlotGroup.FEET
                ).add(

                        Attributes.WATER_MOVEMENT_EFFICIENCY,
                        new AttributeModifier(
                                DisenchantedMain.id("depth_strider_boots"),
                                0.5,
                                AttributeModifier.Operation.ADD_VALUE
                        ),
                        EquipmentSlotGroup.FEET
                )
                .build()
        );

        builder.set(UNBREAKABLE, Unit.INSTANCE);

        builder.set(
                TOOLTIP_DISPLAY,
                builder.getOrDefault(TOOLTIP_DISPLAY, TooltipDisplay.DEFAULT)
                        .withHidden(UNBREAKABLE, true)
        );
    }

    private static void modifyCopperLeggings(DataComponentMap.Builder builder) {
        builder.set(ITEM_NAME, Component.literal("Diver's Leggings"));
        builder.set(LORE, new ItemLore(List.of(
                Component.literal("Copper Armour").withStyle(Style.EMPTY.withColor(ChatFormatting.DARK_GRAY).withItalic(false))
        )));

        builder.set(ATTRIBUTE_MODIFIERS, ItemAttributeModifiers.builder()
                .add(
                        Attributes.ARMOR,
                        new AttributeModifier(
                                DisenchantedMain.id("armour_leggings"),
                                3,
                                AttributeModifier.Operation.ADD_VALUE
                        ),
                        EquipmentSlotGroup.LEGS
                ).add(
                        Attributes.WATER_MOVEMENT_EFFICIENCY,
                        new AttributeModifier(
                                DisenchantedMain.id("depth_strider_leggings"),
                                0.5,
                                AttributeModifier.Operation.ADD_VALUE
                        ),
                        EquipmentSlotGroup.LEGS
                )
                .build()
        );

        builder.set(UNBREAKABLE, Unit.INSTANCE);

        builder.set(
                TOOLTIP_DISPLAY,
                builder.getOrDefault(TOOLTIP_DISPLAY, TooltipDisplay.DEFAULT)
                        .withHidden(UNBREAKABLE, true)
        );
    }


    private static void modifyCopperChestplate(DataComponentMap.Builder builder) {
        builder.set(ITEM_NAME, Component.literal("Diver's Chestplate"));
        builder.set(LORE, new ItemLore(List.of(
                Component.literal("Copper Armour").withStyle(Style.EMPTY.withColor(ChatFormatting.DARK_GRAY).withItalic(false))
        )));

        builder.set(ATTRIBUTE_MODIFIERS, ItemAttributeModifiers.builder()
                .add(
                        Attributes.ARMOR,
                        new AttributeModifier(
                                DisenchantedMain.id("armour_chestplate"),
                                4,
                                AttributeModifier.Operation.ADD_VALUE
                        ),
                        EquipmentSlotGroup.CHEST
                ).add(
                        Attributes.SUBMERGED_MINING_SPEED,
                        new AttributeModifier(
                                DisenchantedMain.id("aqua_affinity"),
                                0.8,
                                AttributeModifier.Operation.ADD_VALUE
                        ),
                        EquipmentSlotGroup.CHEST
                )
                .build()
        );

        builder.set(UNBREAKABLE, Unit.INSTANCE);

        builder.set(
                TOOLTIP_DISPLAY,
                builder.getOrDefault(TOOLTIP_DISPLAY, TooltipDisplay.DEFAULT)
                        .withHidden(UNBREAKABLE, true)
        );
    }

    private static void modifyCopperHelmet(DataComponentMap.Builder builder) {
        builder.set(ITEM_NAME, Component.literal("Diver's Helmet"));
        builder.set(LORE, new ItemLore(List.of(
                Component.literal("Copper Armour").withStyle(Style.EMPTY.withColor(ChatFormatting.DARK_GRAY).withItalic(false))
        )));

        builder.set(ATTRIBUTE_MODIFIERS, ItemAttributeModifiers.builder()
                .add(
                        Attributes.ARMOR,
                        new AttributeModifier(
                                DisenchantedMain.id("armour_helmet"),
                                2,
                                AttributeModifier.Operation.ADD_VALUE
                        ),
                        EquipmentSlotGroup.HEAD
                ).add(
                        Attributes.OXYGEN_BONUS,
                        new AttributeModifier(
                                DisenchantedMain.id("respiration"),
                                3,
                                AttributeModifier.Operation.ADD_VALUE
                        ),
                        EquipmentSlotGroup.HEAD
                )
                .build()
        );

        builder.set(UNBREAKABLE, Unit.INSTANCE);

        builder.set(
                TOOLTIP_DISPLAY,
                builder.getOrDefault(TOOLTIP_DISPLAY, TooltipDisplay.DEFAULT)
                        .withHidden(UNBREAKABLE, true)
        );
    }


    //Golden Armour
    private static void modifyGoldenBoots(DataComponentMap.Builder builder) {
        builder.set(ITEM_NAME, Component.literal("Hermes' Boots"));
        builder.set(LORE, new ItemLore(List.of(
                Component.literal("Golden Armour").withStyle(Style.EMPTY.withColor(ChatFormatting.DARK_GRAY).withItalic(false))
        )));

        builder.set(ATTRIBUTE_MODIFIERS, ItemAttributeModifiers.builder()
                .add(
                        Attributes.ARMOR,
                        new AttributeModifier(
                                DisenchantedMain.id("armour_boots"),
                                1,
                                AttributeModifier.Operation.ADD_VALUE
                        ),
                        EquipmentSlotGroup.FEET
                ).add(
                        Attributes.MOVEMENT_SPEED,
                        new AttributeModifier(
                                DisenchantedMain.id("speed_boots"),
                                0.05,
                                AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL
                        ),
                        EquipmentSlotGroup.FEET
                ).add(
                        Attributes.MOVEMENT_EFFICIENCY,
                        new AttributeModifier(
                                DisenchantedMain.id("soul_speed"),
                                1,
                                AttributeModifier.Operation.ADD_VALUE
                        ),
                        EquipmentSlotGroup.FEET
                )
                .build()
        );

        builder.set(UNBREAKABLE, Unit.INSTANCE);

        builder.set(
                TOOLTIP_DISPLAY,
                builder.getOrDefault(TOOLTIP_DISPLAY, TooltipDisplay.DEFAULT)
                        .withHidden(UNBREAKABLE, true)
        );
    }

    private static void modifyGoldenLeggings(DataComponentMap.Builder builder) {
        builder.set(ITEM_NAME, Component.literal("Hermes' Leggings"));
        builder.set(LORE, new ItemLore(List.of(
                Component.literal("Golden Armour").withStyle(Style.EMPTY.withColor(ChatFormatting.DARK_GRAY).withItalic(false))
        )));

        builder.set(ATTRIBUTE_MODIFIERS, ItemAttributeModifiers.builder()
                .add(
                        Attributes.ARMOR,
                        new AttributeModifier(
                                DisenchantedMain.id("armour_leggings"),
                                3,
                                AttributeModifier.Operation.ADD_VALUE
                        ),
                        EquipmentSlotGroup.LEGS
                ).add(
                        Attributes.MOVEMENT_SPEED,
                        new AttributeModifier(
                                DisenchantedMain.id("speed_leggings"),
                                0.05,
                                AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL
                        ),
                        EquipmentSlotGroup.LEGS
                ).add(
                        Attributes.STEP_HEIGHT,
                        new AttributeModifier(
                                DisenchantedMain.id("strider"),
                                0.4,
                                AttributeModifier.Operation.ADD_VALUE
                        ),
                        EquipmentSlotGroup.LEGS
                )
                .build()
        );

        builder.set(UNBREAKABLE, Unit.INSTANCE);

        builder.set(
                TOOLTIP_DISPLAY,
                builder.getOrDefault(TOOLTIP_DISPLAY, TooltipDisplay.DEFAULT)
                        .withHidden(UNBREAKABLE, true)
        );
    }


    private static void modifyGoldenChestplate(DataComponentMap.Builder builder) {
        builder.set(ITEM_NAME, Component.literal("Hermes' Chestplate"));
        builder.set(LORE, new ItemLore(List.of(
                Component.literal("Golden Armour").withStyle(Style.EMPTY.withColor(ChatFormatting.DARK_GRAY).withItalic(false))
        )));

        builder.set(ATTRIBUTE_MODIFIERS, ItemAttributeModifiers.builder()
                .add(
                        Attributes.ARMOR,
                        new AttributeModifier(
                                DisenchantedMain.id("armour_chestplate"),
                                5,
                                AttributeModifier.Operation.ADD_VALUE
                        ),
                        EquipmentSlotGroup.CHEST
                ).add(
                        Attributes.MOVEMENT_SPEED,
                        new AttributeModifier(
                                DisenchantedMain.id("speed_chestplate"),
                                0.05,
                                AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL
                        ),
                        EquipmentSlotGroup.CHEST
                )
                .build()
        );

        builder.set(UNBREAKABLE, Unit.INSTANCE);

        builder.set(
                TOOLTIP_DISPLAY,
                builder.getOrDefault(TOOLTIP_DISPLAY, TooltipDisplay.DEFAULT)
                        .withHidden(UNBREAKABLE, true)
        );
    }

    private static void modifyGoldenHelmet(DataComponentMap.Builder builder) {
        builder.set(ITEM_NAME, Component.literal("Hermes' Helmet"));
        builder.set(LORE, new ItemLore(List.of(
                Component.literal("Golden Armour").withStyle(Style.EMPTY.withColor(ChatFormatting.DARK_GRAY).withItalic(false))
        )));

        builder.set(ATTRIBUTE_MODIFIERS, ItemAttributeModifiers.builder()
                .add(
                        Attributes.ARMOR,
                        new AttributeModifier(
                                DisenchantedMain.id("armour_helmet"),
                                2,
                                AttributeModifier.Operation.ADD_VALUE
                        ),
                        EquipmentSlotGroup.HEAD
                ).add(
                        Attributes.MOVEMENT_SPEED,
                        new AttributeModifier(
                                DisenchantedMain.id("speed_helmet"),
                                0.05,
                                AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL
                        ),
                        EquipmentSlotGroup.HEAD
                )
                .build()
        );

        builder.set(UNBREAKABLE, Unit.INSTANCE);

        builder.set(
                TOOLTIP_DISPLAY,
                builder.getOrDefault(TOOLTIP_DISPLAY, TooltipDisplay.DEFAULT)
                        .withHidden(UNBREAKABLE, true)
        );
    }


    //Chainmail Armour
    private static void modifyChainmailBoots(DataComponentMap.Builder builder) {
        builder.set(ITEM_NAME, Component.literal("Duelist's Boots"));
        builder.set(LORE, new ItemLore(List.of(
                Component.translatable("item.minecraft.chainmail_boots").withStyle(Style.EMPTY.withColor(ChatFormatting.DARK_GRAY).withItalic(false))
        )));

        builder.set(ATTRIBUTE_MODIFIERS, ItemAttributeModifiers.builder()
                .add(
                        Attributes.ARMOR,
                        new AttributeModifier(
                                DisenchantedMain.id("armour_boots"),
                                1,
                                AttributeModifier.Operation.ADD_VALUE
                        ),
                        EquipmentSlotGroup.FEET
                ).add(
                        Attributes.ARMOR_TOUGHNESS,
                        new AttributeModifier(
                                DisenchantedMain.id("toughness_boots"),
                                1,
                                AttributeModifier.Operation.ADD_VALUE
                        ),
                        EquipmentSlotGroup.FEET
                )
                .build()
        );

        builder.set(RARITY, Rarity.COMMON);

        builder.set(UNBREAKABLE, Unit.INSTANCE);

        builder.set(
                TOOLTIP_DISPLAY,
                builder.getOrDefault(TOOLTIP_DISPLAY, TooltipDisplay.DEFAULT)
                        .withHidden(UNBREAKABLE, true)
        );

        builder.set(DisenchantedDataComponents.BYPASSED_ATTRIBUTE_TOOLTIP, BypassedAttributeTooltip.create(List.of(
                Component.literal("+12.5% Pufferfish Resistance").withColor(TextColor.BLUE)
        )));
    }

    private static void modifyChainmailLeggings(DataComponentMap.Builder builder) {
        builder.set(ITEM_NAME, Component.literal("Duelist's Leggings"));
        builder.set(LORE, new ItemLore(List.of(
                Component.translatable("item.minecraft.chainmail_leggings").withStyle(Style.EMPTY.withColor(ChatFormatting.DARK_GRAY).withItalic(false))
        )));

        builder.set(ATTRIBUTE_MODIFIERS, ItemAttributeModifiers.builder()
                .add(
                        Attributes.ARMOR,
                        new AttributeModifier(
                                DisenchantedMain.id("armour_leggings"),
                                4,
                                AttributeModifier.Operation.ADD_VALUE
                        ),
                        EquipmentSlotGroup.LEGS
                ).add(
                        Attributes.ARMOR_TOUGHNESS,
                        new AttributeModifier(
                                DisenchantedMain.id("toughness_leggings"),
                                1,
                                AttributeModifier.Operation.ADD_VALUE
                        ),
                        EquipmentSlotGroup.LEGS
                )
                .build()
        );

        builder.set(RARITY, Rarity.COMMON);

        builder.set(UNBREAKABLE, Unit.INSTANCE);

        builder.set(
                TOOLTIP_DISPLAY,
                builder.getOrDefault(TOOLTIP_DISPLAY, TooltipDisplay.DEFAULT)
                        .withHidden(UNBREAKABLE, true)
        );

        builder.set(DisenchantedDataComponents.BYPASSED_ATTRIBUTE_TOOLTIP, BypassedAttributeTooltip.create(List.of(
                Component.literal("+12.5% Pufferfish Resistance").withColor(TextColor.BLUE)
        )));
    }


    private static void modifyChainmailChestplate(DataComponentMap.Builder builder) {
        builder.set(ITEM_NAME, Component.literal("Duelist's Chestplate"));
        builder.set(LORE, new ItemLore(List.of(
                Component.translatable("item.minecraft.chainmail_chestplate").withStyle(Style.EMPTY.withColor(ChatFormatting.DARK_GRAY).withItalic(false))
        )));

        builder.set(ATTRIBUTE_MODIFIERS, ItemAttributeModifiers.builder()
                .add(
                        Attributes.ARMOR,
                        new AttributeModifier(
                                DisenchantedMain.id("armour_chestplate"),
                                5,
                                AttributeModifier.Operation.ADD_VALUE
                        ),
                        EquipmentSlotGroup.CHEST
                ).add(
                        Attributes.ARMOR_TOUGHNESS,
                        new AttributeModifier(
                                DisenchantedMain.id("toughness_chestplate"),
                                1,
                                AttributeModifier.Operation.ADD_VALUE
                        ),
                        EquipmentSlotGroup.CHEST
                )
                .build()
        );

        builder.set(RARITY, Rarity.COMMON);

        builder.set(UNBREAKABLE, Unit.INSTANCE);

        builder.set(
                TOOLTIP_DISPLAY,
                builder.getOrDefault(TOOLTIP_DISPLAY, TooltipDisplay.DEFAULT)
                        .withHidden(UNBREAKABLE, true)
        );

        builder.set(DisenchantedDataComponents.BYPASSED_ATTRIBUTE_TOOLTIP, BypassedAttributeTooltip.create(List.of(
                Component.literal("+12.5% Pufferfish Resistance").withColor(TextColor.BLUE)
        )));
    }

    private static void modifyChainmailHelmet(DataComponentMap.Builder builder) {
        builder.set(ITEM_NAME, Component.literal("Duelist's Helmet"));
        builder.set(LORE, new ItemLore(List.of(
                Component.translatable("item.minecraft.chainmail_helmet").withStyle(Style.EMPTY.withColor(ChatFormatting.DARK_GRAY).withItalic(false))
        )));

        builder.set(RARITY, Rarity.COMMON);

        builder.set(UNBREAKABLE, Unit.INSTANCE);

        builder.set(
                TOOLTIP_DISPLAY,
                builder.getOrDefault(TOOLTIP_DISPLAY, TooltipDisplay.DEFAULT)
                        .withHidden(UNBREAKABLE, true)
        );

        builder.set(DisenchantedDataComponents.BYPASSED_ATTRIBUTE_TOOLTIP, BypassedAttributeTooltip.create(List.of(
                Component.literal("+12.5% Pufferfish Resistance").withColor(TextColor.BLUE)
        )));
    }

    //Iron Armour
    private static void modifyIronBoots(DataComponentMap.Builder builder) {
        builder.set(ITEM_NAME, Component.literal("Knight's Boots"));
        builder.set(LORE, new ItemLore(List.of(
                Component.translatable("item.minecraft.iron_boots").withStyle(Style.EMPTY.withColor(ChatFormatting.DARK_GRAY).withItalic(false))
        )));

        builder.set(ATTRIBUTE_MODIFIERS, ItemAttributeModifiers.builder()
                .add(
                        Attributes.ARMOR,
                        new AttributeModifier(
                                DisenchantedMain.id("armour_boots"),
                                1,
                                AttributeModifier.Operation.ADD_VALUE
                        ),
                        EquipmentSlotGroup.FEET
                ).add(
                        Attributes.ARMOR_TOUGHNESS,
                        new AttributeModifier(
                                DisenchantedMain.id("toughness_boots"),
                                1,
                                AttributeModifier.Operation.ADD_VALUE
                        ),
                        EquipmentSlotGroup.FEET
                )
                .build()
        );

        builder.set(UNBREAKABLE, Unit.INSTANCE);

        builder.set(
                TOOLTIP_DISPLAY,
                builder.getOrDefault(TOOLTIP_DISPLAY, TooltipDisplay.DEFAULT)
                        .withHidden(UNBREAKABLE, true)
        );
    }

    private static void modifyIronLeggings(DataComponentMap.Builder builder) {
        builder.set(ITEM_NAME, Component.literal("Knight's Leggings"));
        builder.set(LORE, new ItemLore(List.of(
                Component.translatable("item.minecraft.iron_leggings").withStyle(Style.EMPTY.withColor(ChatFormatting.DARK_GRAY).withItalic(false))
        )));

        builder.set(ATTRIBUTE_MODIFIERS, ItemAttributeModifiers.builder()
                .add(
                        Attributes.ARMOR,
                        new AttributeModifier(
                                DisenchantedMain.id("armour_leggings"),
                                6,
                                AttributeModifier.Operation.ADD_VALUE
                        ),
                        EquipmentSlotGroup.LEGS
                ).add(
                        Attributes.ARMOR_TOUGHNESS,
                        new AttributeModifier(
                                DisenchantedMain.id("toughness_leggings"),
                                2,
                                AttributeModifier.Operation.ADD_VALUE
                        ),
                        EquipmentSlotGroup.LEGS
                )
                .build()
        );

        builder.set(UNBREAKABLE, Unit.INSTANCE);

        builder.set(
                TOOLTIP_DISPLAY,
                builder.getOrDefault(TOOLTIP_DISPLAY, TooltipDisplay.DEFAULT)
                        .withHidden(UNBREAKABLE, true)
        );
    }


    private static void modifyIronChestplate(DataComponentMap.Builder builder) {
        builder.set(ITEM_NAME, Component.literal("Knight's Chestplate"));
        builder.set(LORE, new ItemLore(List.of(
                Component.translatable("item.minecraft.iron_chestplate").withStyle(Style.EMPTY.withColor(ChatFormatting.DARK_GRAY).withItalic(false))
        )));

        builder.set(ATTRIBUTE_MODIFIERS, ItemAttributeModifiers.builder()
                .add(
                        Attributes.ARMOR,
                        new AttributeModifier(
                                DisenchantedMain.id("armour_chestplate"),
                                7,
                                AttributeModifier.Operation.ADD_VALUE
                        ),
                        EquipmentSlotGroup.CHEST
                ).add(
                        Attributes.ARMOR_TOUGHNESS,
                        new AttributeModifier(
                                DisenchantedMain.id("toughness_chestplate"),
                                2,
                                AttributeModifier.Operation.ADD_VALUE
                        ),
                        EquipmentSlotGroup.CHEST
                ).add(
                        Attributes.MOVEMENT_SPEED,
                        new AttributeModifier(
                                DisenchantedMain.id("speed_chestplate"),
                                -0.03,
                                AttributeModifier.Operation.ADD_MULTIPLIED_BASE
                        ),
                        EquipmentSlotGroup.CHEST
                ).add(
                        Attributes.ATTACK_DAMAGE,
                        new AttributeModifier(
                                DisenchantedMain.id("strength"),
                                1,
                                AttributeModifier.Operation.ADD_VALUE
                        ),
                        EquipmentSlotGroup.CHEST
                )
                .build()
        );

        builder.set(UNBREAKABLE, Unit.INSTANCE);

        builder.set(
                TOOLTIP_DISPLAY,
                builder.getOrDefault(TOOLTIP_DISPLAY, TooltipDisplay.DEFAULT)
                        .withHidden(UNBREAKABLE, true)
        );
    }

    private static void modifyIronHelmet(DataComponentMap.Builder builder) {
        builder.set(ITEM_NAME, Component.literal("Knight's Helmet"));
        builder.set(LORE, new ItemLore(List.of(
                Component.translatable("item.minecraft.iron_helmet").withStyle(Style.EMPTY.withColor(ChatFormatting.DARK_GRAY).withItalic(false))
        )));

        builder.set(ATTRIBUTE_MODIFIERS, ItemAttributeModifiers.builder()
                .add(
                        Attributes.ARMOR,
                        new AttributeModifier(
                                DisenchantedMain.id("armour_helmet"),
                                2,
                                AttributeModifier.Operation.ADD_VALUE
                        ),
                        EquipmentSlotGroup.HEAD
                ).add(
                        Attributes.ARMOR_TOUGHNESS,
                        new AttributeModifier(
                                DisenchantedMain.id("toughness_helmet"),
                                1,
                                AttributeModifier.Operation.ADD_VALUE
                        ),
                        EquipmentSlotGroup.HEAD
                )
                .build()
        );

        builder.set(UNBREAKABLE, Unit.INSTANCE);

        builder.set(
                TOOLTIP_DISPLAY,
                builder.getOrDefault(TOOLTIP_DISPLAY, TooltipDisplay.DEFAULT)
                        .withHidden(UNBREAKABLE, true)
        );
    }


    //Diamond Armour
    private static void modifyDiamondBoots(DataComponentMap.Builder builder) {
        builder.set(ITEM_NAME, Component.literal("Paladin's Boots"));
        builder.set(LORE, new ItemLore(List.of(
                Component.translatable("item.minecraft.diamond_boots").withStyle(Style.EMPTY.withColor(ChatFormatting.DARK_GRAY).withItalic(false))
        )));

        builder.set(ENCHANTMENT_GLINT_OVERRIDE, true);
        builder.set(RARITY, Rarity.RARE);

        builder.set(UNBREAKABLE, Unit.INSTANCE);

        builder.set(
                TOOLTIP_DISPLAY,
                builder.getOrDefault(TOOLTIP_DISPLAY, TooltipDisplay.DEFAULT)
                        .withHidden(UNBREAKABLE, true)
        );
    }

    private static void modifyDiamondLeggings(DataComponentMap.Builder builder) {
        builder.set(ITEM_NAME, Component.literal("Paladin's Leggings"));
        builder.set(LORE, new ItemLore(List.of(
                Component.translatable("item.minecraft.diamond_leggings").withStyle(Style.EMPTY.withColor(ChatFormatting.DARK_GRAY).withItalic(false))
        )));

        builder.set(ENCHANTMENT_GLINT_OVERRIDE, true);
        builder.set(RARITY, Rarity.RARE);

        builder.set(UNBREAKABLE, Unit.INSTANCE);

        builder.set(
                TOOLTIP_DISPLAY,
                builder.getOrDefault(TOOLTIP_DISPLAY, TooltipDisplay.DEFAULT)
                        .withHidden(UNBREAKABLE, true)
        );
    }


    private static void modifyDiamondChestplate(DataComponentMap.Builder builder) {
        builder.set(ITEM_NAME, Component.literal("Paladin's Chestplate"));
        builder.set(LORE, new ItemLore(List.of(
                Component.translatable("item.minecraft.diamond_chestplate").withStyle(Style.EMPTY.withColor(ChatFormatting.DARK_GRAY).withItalic(false))
        )));

        builder.set(ENCHANTMENT_GLINT_OVERRIDE, true);
        builder.set(RARITY, Rarity.RARE);

        builder.set(UNBREAKABLE, Unit.INSTANCE);

        builder.set(
                TOOLTIP_DISPLAY,
                builder.getOrDefault(TOOLTIP_DISPLAY, TooltipDisplay.DEFAULT)
                        .withHidden(UNBREAKABLE, true)
        );
    }

    private static void modifyDiamondHelmet(DataComponentMap.Builder builder) {
        builder.set(ITEM_NAME, Component.literal("Paladin's Helmet"));
        builder.set(LORE, new ItemLore(List.of(
                Component.translatable("item.minecraft.diamond_helmet").withStyle(Style.EMPTY.withColor(ChatFormatting.DARK_GRAY).withItalic(false))
        )));

        builder.set(ENCHANTMENT_GLINT_OVERRIDE, true);
        builder.set(RARITY, Rarity.RARE);

        builder.set(UNBREAKABLE, Unit.INSTANCE);

        builder.set(
                TOOLTIP_DISPLAY,
                builder.getOrDefault(TOOLTIP_DISPLAY, TooltipDisplay.DEFAULT)
                        .withHidden(UNBREAKABLE, true)
        );
    }

    //Netherite Armour
    private static void modifyNetheriteBoots(DataComponentMap.Builder builder) {
        builder.set(ITEM_NAME, Component.literal("Titan's Boots"));
        builder.set(LORE, new ItemLore(List.of(
                Component.translatable("item.minecraft.netherite_boots").withStyle(Style.EMPTY.withColor(ChatFormatting.DARK_GRAY).withItalic(false))
        )));

        builder.set(ATTRIBUTE_MODIFIERS, ItemAttributeModifiers.builder()
                .add(
                        Attributes.ARMOR,
                        new AttributeModifier(
                                DisenchantedMain.id("armour_boots"),
                                3,
                                AttributeModifier.Operation.ADD_VALUE
                        ),
                        EquipmentSlotGroup.FEET
                ).add(
                        Attributes.ARMOR_TOUGHNESS,
                        new AttributeModifier(
                                DisenchantedMain.id("toughness_boots"),
                                3,
                                AttributeModifier.Operation.ADD_VALUE
                        ),
                        EquipmentSlotGroup.FEET

                ).add(
                        Attributes.KNOCKBACK_RESISTANCE,
                        new AttributeModifier(
                                DisenchantedMain.id("kbres_boots"),
                                0.1,
                                AttributeModifier.Operation.ADD_VALUE
                        ),
                        EquipmentSlotGroup.FEET
                ).add(
                        Attributes.MOVEMENT_SPEED,
                        new AttributeModifier(
                                DisenchantedMain.id("speed_boots"),
                                -0.05,
                                AttributeModifier.Operation.ADD_MULTIPLIED_BASE
                        ),
                        EquipmentSlotGroup.FEET
                ).add(
                        Attributes.MAX_HEALTH,
                        new AttributeModifier(
                                DisenchantedMain.id("health_boots"),
                                1,
                                AttributeModifier.Operation.ADD_VALUE
                        ),
                        EquipmentSlotGroup.FEET
                )
                .build()
        );

        builder.set(ENCHANTMENT_GLINT_OVERRIDE,true);
        builder.set(RARITY, Rarity.RARE);

        builder.set(UNBREAKABLE, Unit.INSTANCE);

        builder.set(
                TOOLTIP_DISPLAY,
                builder.getOrDefault(TOOLTIP_DISPLAY, TooltipDisplay.DEFAULT)
                        .withHidden(UNBREAKABLE, true)
        );
    }

    private static void modifyNetheriteLeggings(DataComponentMap.Builder builder) {
        builder.set(ITEM_NAME, Component.literal("Titan's Leggings"));
        builder.set(LORE, new ItemLore(List.of(
                Component.translatable("item.minecraft.netherite_leggings").withStyle(Style.EMPTY.withColor(ChatFormatting.DARK_GRAY).withItalic(false))
        )));

        builder.set(ATTRIBUTE_MODIFIERS, ItemAttributeModifiers.builder()
                .add(
                        Attributes.ARMOR,
                        new AttributeModifier(
                                DisenchantedMain.id("armour_leggings"),
                                6,
                                AttributeModifier.Operation.ADD_VALUE
                        ),
                        EquipmentSlotGroup.LEGS
                ).add(
                        Attributes.ARMOR_TOUGHNESS,
                        new AttributeModifier(
                                DisenchantedMain.id("toughness_leggings"),
                                3,
                                AttributeModifier.Operation.ADD_VALUE
                        ),
                        EquipmentSlotGroup.LEGS
                ).add(
                        Attributes.KNOCKBACK_RESISTANCE,
                        new AttributeModifier(
                                DisenchantedMain.id("kbres_leggings"),
                                0.1,
                                AttributeModifier.Operation.ADD_VALUE
                        ),
                        EquipmentSlotGroup.LEGS
                ).add(
                        Attributes.MOVEMENT_SPEED,
                        new AttributeModifier(
                                DisenchantedMain.id("speed_leggings"),
                                -0.05,
                                AttributeModifier.Operation.ADD_MULTIPLIED_BASE
                        ),
                        EquipmentSlotGroup.LEGS
                ).add(
                        Attributes.MAX_HEALTH,
                        new AttributeModifier(
                                DisenchantedMain.id("health_leggings"),
                                1,
                                AttributeModifier.Operation.ADD_VALUE
                        ),
                        EquipmentSlotGroup.LEGS
                )
                .build()
        );

        builder.set(ENCHANTMENT_GLINT_OVERRIDE,true);
        builder.set(RARITY, Rarity.RARE);

        builder.set(UNBREAKABLE, Unit.INSTANCE);

        builder.set(
                TOOLTIP_DISPLAY,
                builder.getOrDefault(TOOLTIP_DISPLAY, TooltipDisplay.DEFAULT)
                        .withHidden(UNBREAKABLE, true)
        );
    }


    private static void modifyNetheriteChestplate(DataComponentMap.Builder builder) {
        builder.set(ITEM_NAME, Component.literal("Titan's Chestplate"));
        builder.set(LORE, new ItemLore(List.of(
                Component.translatable("item.minecraft.netherite_chestplate").withStyle(Style.EMPTY.withColor(ChatFormatting.DARK_GRAY).withItalic(false))
        )));

        builder.set(ATTRIBUTE_MODIFIERS, ItemAttributeModifiers.builder()
                .add(
                        Attributes.ARMOR,
                        new AttributeModifier(
                                DisenchantedMain.id("armour_chestplate"),
                                8,
                                AttributeModifier.Operation.ADD_VALUE
                        ),
                        EquipmentSlotGroup.CHEST
                ).add(
                        Attributes.ARMOR_TOUGHNESS,
                        new AttributeModifier(
                                DisenchantedMain.id("toughness_chestplate"),
                                3,
                                AttributeModifier.Operation.ADD_VALUE
                        ),
                        EquipmentSlotGroup.CHEST
                ).add(
                        Attributes.KNOCKBACK_RESISTANCE,
                        new AttributeModifier(
                                DisenchantedMain.id("kbres_chestplate"),
                                0.1,
                                AttributeModifier.Operation.ADD_VALUE
                        ),
                        EquipmentSlotGroup.CHEST
                ).add(
                        Attributes.MOVEMENT_SPEED,
                        new AttributeModifier(
                                DisenchantedMain.id("speed_chestplate"),
                                -0.05,
                                AttributeModifier.Operation.ADD_MULTIPLIED_BASE
                        ),
                        EquipmentSlotGroup.CHEST
                ).add(
                        Attributes.MAX_HEALTH,
                        new AttributeModifier(
                                DisenchantedMain.id("health_chestplate"),
                                1,
                                AttributeModifier.Operation.ADD_VALUE
                        ),
                        EquipmentSlotGroup.CHEST
                )
                .build()
        );

        builder.set(ENCHANTMENT_GLINT_OVERRIDE,true);
        builder.set(RARITY, Rarity.RARE);

        builder.set(UNBREAKABLE, Unit.INSTANCE);

        builder.set(
                TOOLTIP_DISPLAY,
                builder.getOrDefault(TOOLTIP_DISPLAY, TooltipDisplay.DEFAULT)
                        .withHidden(UNBREAKABLE, true)
        );
    }

    private static void modifyNetheriteHelmet(DataComponentMap.Builder builder) {
        builder.set(ITEM_NAME, Component.literal("Titan's Helmet"));
        builder.set(LORE, new ItemLore(List.of(
                Component.translatable("item.minecraft.netherite_helmet").withStyle(Style.EMPTY.withColor(ChatFormatting.DARK_GRAY).withItalic(false))
        )));

        builder.set(ATTRIBUTE_MODIFIERS, ItemAttributeModifiers.builder()
                .add(
                        Attributes.ARMOR,
                        new AttributeModifier(
                                DisenchantedMain.id("armour_helmet"),
                                3,
                                AttributeModifier.Operation.ADD_VALUE
                        ),
                        EquipmentSlotGroup.HEAD
                ).add(
                        Attributes.ARMOR_TOUGHNESS,
                        new AttributeModifier(
                                DisenchantedMain.id("toughness_helmet"),
                                3,
                                AttributeModifier.Operation.ADD_VALUE
                        ),
                        EquipmentSlotGroup.HEAD
                ).add(
                        Attributes.KNOCKBACK_RESISTANCE,
                        new AttributeModifier(
                                DisenchantedMain.id("kbres_helmet"),
                                0.1,
                                AttributeModifier.Operation.ADD_VALUE
                        ),
                        EquipmentSlotGroup.HEAD

                ).add(
                        Attributes.MOVEMENT_SPEED,
                        new AttributeModifier(
                                DisenchantedMain.id("speed_helmet"),
                                -0.05,
                                AttributeModifier.Operation.ADD_MULTIPLIED_BASE
                        ),
                        EquipmentSlotGroup.HEAD
                ).add(
                        Attributes.MAX_HEALTH,
                        new AttributeModifier(
                                DisenchantedMain.id("health_helmet"),
                                1,
                                AttributeModifier.Operation.ADD_VALUE
                        ),
                        EquipmentSlotGroup.HEAD
                )
                .build()
        );

        builder.set(ENCHANTMENT_GLINT_OVERRIDE,true);
        builder.set(RARITY, Rarity.RARE);

        builder.set(UNBREAKABLE, Unit.INSTANCE);

        builder.set(
                TOOLTIP_DISPLAY,
                builder.getOrDefault(TOOLTIP_DISPLAY, TooltipDisplay.DEFAULT)
                        .withHidden(UNBREAKABLE, true)
        );
        ItemEnchantments itemEnchantments = builder.getOrDefault(ENCHANTMENTS, ItemEnchantments.EMPTY);
        ItemEnchantments.Mutable mutableEnchantments = new ItemEnchantments.Mutable(itemEnchantments);

    }

}
