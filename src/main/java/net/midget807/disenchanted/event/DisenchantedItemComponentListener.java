package net.midget807.disenchanted.event;

import net.fabricmc.fabric.api.item.v1.DefaultItemComponentEvents;
import net.midget807.disenchanted.DisenchantedMain;
import net.midget807.disenchanted.component.ExpandableTooltip;
import net.midget807.disenchanted.registry.DisenchantedDataComponents;
import net.midget807.disenchanted.registry.DisenchantedItems;
import net.midget807.disenchanted.util.DisenchantedTags;
import net.minecraft.ChatFormatting;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.util.Unit;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.component.ItemLore;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.item.enchantment.ItemEnchantments;

import java.util.List;

import static net.minecraft.core.component.DataComponents.*;

public class DisenchantedItemComponentListener {
    public static void execute() {
        DefaultItemComponentEvents.MODIFY.register(context -> {
            context.modify(DisenchantedItems.OVERWORLD_TABLET, builder -> modifyOverworldTablet(builder));
            context.modify(DisenchantedItems.UNDERWORLD_TABLET, builder -> modifyUnderworldTablet(builder));

            context.modify(DisenchantedItems.HARVEST_TABLET_FRAGMENT, builder -> modifyHarvestTabletFragment(builder));
            context.modify(DisenchantedItems.VAULT_TABLET_FRAGMENT, builder -> modifyVaultTabletFragment(builder));
            context.modify(DisenchantedItems.FORTRESS_TABLET_FRAGMENT, builder -> modifyFortressTabletFragment(builder));
            context.modify(DisenchantedItems.BASTION_TABLET_FRAGMENT, builder -> modifyBastionTabletFragment(builder));

            context.modify(DisenchantedItems.DRACONIAN_EDGE, builder -> modifyFirebirb(builder));
            context.modify(DisenchantedItems.SCYLLA, builder -> modifyDigdag(builder));
            context.modify(DisenchantedItems.SKY_FRACTURE, builder -> modifySkyFracture(builder));
            context.modify(DisenchantedItems.ABYSSAL_FANG, builder -> modifyAbyssopalegicShard(builder));
            context.modify(DisenchantedItems.INFERNAL_SHARD, builder -> modifyInfernalShard(builder));
            context.modify(DisenchantedItems.FRACTURED_SHARD, builder -> modifyFracturedShard(builder));
            //context.modify(DisenchantedItems.AERIALITE_SHARD, builder -> modifyAerialiteShard(builder));

            context.modify(DisenchantedItems.TERMINATOR, builder -> modifyTerminator(builder));
            context.modify(DisenchantedItems.COBWEB_CLEANERS, builder -> modifyCobwebCleaners(builder));

        });
    }






    private static void modifyUnderworldTablet(DataComponentMap.Builder builder) {
        builder.set(DisenchantedDataComponents.EXPANDABLE_TOOLTIP, ExpandableTooltip.create(List.of(
                Component.literal("Contains the Ancient secret of smithing with the forbidden alloy. \\n \\n").withStyle(Style.EMPTY.withColor(ChatFormatting.GRAY)),
                Component.literal("Upgrades Iron gear to Netherite. \\n \\n").withStyle(Style.EMPTY.withColor(ChatFormatting.WHITE))
        )));

        builder.set(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, true);
        //builder.set(
        //        DisenchantedDataComponents.EXPANDABLE_TOOLTIP,
        //        builder.getOrDefault(DisenchantedDataComponents.EXPANDABLE_TOOLTIP, ExpandableTooltip.DEFAULT)
        //                .withLines(
        //                        Component.translatable("item.disenchanted.lore.overworld_tablet_line3").withStyle(Style.EMPTY.withColor(ChatFormatting.RED).withBold(true))
        //                )
        //);
    }

    private static void modifyOverworldTablet(DataComponentMap.Builder builder) {
        builder.set(DisenchantedDataComponents.EXPANDABLE_TOOLTIP, ExpandableTooltip.create(List.of(
                Component.literal("Contains the Artisanal secret of alloying iron with dense crystal. \\n \\n").withStyle(Style.EMPTY.withColor(ChatFormatting.GRAY)),
                Component.literal("Upgrades Iron gear to Diamond. \\n \\n").withStyle(Style.EMPTY.withColor(ChatFormatting.WHITE))
        )));

        builder.set(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, true);
    }

    private static void modifyHarvestTabletFragment(DataComponentMap.Builder builder) {
        builder.set(DisenchantedDataComponents.EXPANDABLE_TOOLTIP, ExpandableTooltip.create(List.of(
                Component.literal("A fragment of knowledge which manifests in bountiful harvests. \\n \\n May drop when ").withStyle(Style.EMPTY.withColor(ChatFormatting.GRAY)),
                Component.literal("harvesting crops ").withStyle(Style.EMPTY.withColor(ChatFormatting.WHITE)),
                Component.literal("or ").withStyle(Style.EMPTY.withColor(ChatFormatting.GRAY)),
                Component.literal("fishing ").withStyle(Style.EMPTY.withColor(ChatFormatting.WHITE)),
                Component.literal("in open waters. \\n \\n One half of an ").withStyle(Style.EMPTY.withColor(ChatFormatting.GRAY)),
                Component.literal("Overworld Tablet").withStyle(Style.EMPTY.withColor(ChatFormatting.WHITE)),
                Component.literal(".").withStyle(Style.EMPTY.withColor(ChatFormatting.GRAY))
        )));

        builder.set(DataComponents.RARITY, Rarity.UNCOMMON);
    }

    private static void modifyVaultTabletFragment(DataComponentMap.Builder builder) {
        builder.set(DisenchantedDataComponents.EXPANDABLE_TOOLTIP, ExpandableTooltip.create(List.of(
                Component.literal("A fragment of knowledge, lost deep underground. \\n \\n Found primarily in ").withStyle(Style.EMPTY.withColor(ChatFormatting.GRAY)),
                Component.literal("Trial Chambers").withStyle(Style.EMPTY.withColor(ChatFormatting.WHITE)),
                Component.literal(", or elsewhere in ").withStyle(Style.EMPTY.withColor(ChatFormatting.GRAY)),
                Component.literal("underground chests").withStyle(Style.EMPTY.withColor(ChatFormatting.WHITE)),
                Component.literal(". \\n \\n One half of an ").withStyle(Style.EMPTY.withColor(ChatFormatting.GRAY)),
                Component.literal("Overworld Tablet").withStyle(Style.EMPTY.withColor(ChatFormatting.WHITE)),
                Component.literal(".").withStyle(Style.EMPTY.withColor(ChatFormatting.GRAY))
        )));

        builder.set(DataComponents.RARITY, Rarity.UNCOMMON);
    }

    private static void modifyFortressTabletFragment(DataComponentMap.Builder builder) {
        builder.set(DisenchantedDataComponents.EXPANDABLE_TOOLTIP, ExpandableTooltip.create(List.of(
                Component.literal("A fragment of knowledge, stolen and hoarded in nether fortresses. \\n \\n Found in ").withStyle(Style.EMPTY.withColor(ChatFormatting.GRAY)),
                Component.literal("Fortress ").withStyle(Style.EMPTY.withColor(ChatFormatting.WHITE)),
                Component.literal("chests or dropped by ").withStyle(Style.EMPTY.withColor(ChatFormatting.GRAY)),
                Component.literal("Wither Skeletons").withStyle(Style.EMPTY.withColor(ChatFormatting.WHITE)),
                Component.literal(". \\n \\n One half of an ").withStyle(Style.EMPTY.withColor(ChatFormatting.GRAY)),
                Component.literal("Underworld Tablet").withStyle(Style.EMPTY.withColor(ChatFormatting.WHITE)),
                Component.literal(".").withStyle(Style.EMPTY.withColor(ChatFormatting.GRAY))
        )));

        builder.set(DataComponents.RARITY, Rarity.UNCOMMON);
    }

    private static void modifyBastionTabletFragment(DataComponentMap.Builder builder) {
        builder.set(DisenchantedDataComponents.EXPANDABLE_TOOLTIP, ExpandableTooltip.create(List.of(
                Component.literal("A fragment of knowledge entrusted upon the Piglins. \\n \\n ").withStyle(Style.EMPTY.withColor(ChatFormatting.GRAY)),
                Component.literal("Barter with Piglins ").withStyle(Style.EMPTY.withColor(ChatFormatting.WHITE)),
                Component.literal("or raid ").withStyle(Style.EMPTY.withColor(ChatFormatting.GRAY)),
                Component.literal("Bastion ").withStyle(Style.EMPTY.withColor(ChatFormatting.WHITE)),
                Component.literal("chests to find this fragment. \\n \\n One half of an ").withStyle(Style.EMPTY.withColor(ChatFormatting.GRAY)),
                Component.literal("Underworld Tablet").withStyle(Style.EMPTY.withColor(ChatFormatting.WHITE)),
                Component.literal(".").withStyle(Style.EMPTY.withColor(ChatFormatting.GRAY))
        )));

        builder.set(DataComponents.RARITY, Rarity.UNCOMMON);
    }


    private static void modifyFirebirb(DataComponentMap.Builder builder) {

        builder.set(DataComponents.ITEM_NAME, Component.empty()
                .append(Component.literal("D").withColor(0xAA0000))
                .append(Component.literal("r").withColor(0xC31505))
                .append(Component.literal("a").withColor(0xC82A0A))
                .append(Component.literal("c").withColor(0xCE3F0F))
                .append(Component.literal("o").withColor(0xD35415))
                .append(Component.literal("n").withColor(0xD8691A))
                .append(Component.literal("i").withColor(0xDE7F1F))
                .append(Component.literal("a").withColor(0xE39424))
                .append(Component.literal("n ").withColor(0xE8A92A))
                .append(Component.literal("E").withColor(0xEEBE2F))
                .append(Component.literal("d").withColor(0xF3D334))
                .append(Component.literal("g").withColor(0xF8E839))
                .append(Component.literal("e").withColor(0xFFFF55))
        );
        builder.set(DataComponents.CUSTOM_NAME, Component.empty().withStyle(style -> style.withItalic(false))
                .append(Component.literal("D").withColor(0xAA0000))
                .append(Component.literal("r").withColor(0xC31505))
                .append(Component.literal("a").withColor(0xC82A0A))
                .append(Component.literal("c").withColor(0xCE3F0F))
                .append(Component.literal("o").withColor(0xD35415))
                .append(Component.literal("n").withColor(0xD8691A))
                .append(Component.literal("i").withColor(0xDE7F1F))
                .append(Component.literal("a").withColor(0xE39424))
                .append(Component.literal("n ").withColor(0xE8A92A))
                .append(Component.literal("E").withColor(0xEEBE2F))
                .append(Component.literal("d").withColor(0xF3D334))
                .append(Component.literal("g").withColor(0xF8E839))
                .append(Component.literal("e").withColor(0xFFFF55))
        );
        builder.set(DataComponents.RARITY, Rarity.EPIC);
        builder.set(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, true);
        builder.set(DataComponents.REPAIR_COST, 999);
        builder.set(DataComponents.UNBREAKABLE, Unit.INSTANCE);
        builder.set(DisenchantedDataComponents.EXPANDABLE_TOOLTIP, ExpandableTooltip.create(List.of(
                Component.literal("『").withColor(0xD80A0A),
                Component.literal("A").withColor(0xD9140C),
                Component.literal("s").withColor(0xDB1F0E),
                Component.literal("h").withColor(0xDC2910),
                Component.literal("e").withColor(0xDE3413),
                Component.literal("n ").withColor(0xE03F15),
                Component.literal("S").withColor(0xE14917),
                Component.literal("c").withColor(0xE3541A),
                Component.literal("a").withColor(0xE55E1C),
                Component.literal("l").withColor(0xE6691E),
                Component.literal("e").withColor(0xE87421),
                Component.literal("s").withColor(0xEA7E23),
                Component.literal(", ").withColor(0xEB8925),
                Component.literal("D").withColor(0xED9327),
                Component.literal("y").withColor(0xEF9E2A),
                Component.literal("i").withColor(0xF0A92C),
                Component.literal("n").withColor(0xF2B32E),
                Component.literal("g ").withColor(0xF4BE31),
                Component.literal("E").withColor(0xF5C833),
                Component.literal("m").withColor(0xF7D335),
                Component.literal("b").withColor(0xF9DE38),
                Component.literal("e").withColor(0xFAE83A),
                Component.literal("r").withColor(0xFCF33C),
                Component.literal("』 \\n \\n").withColor(0xFFFF55),
                Component.literal("E").withColor(0x55FF55),
                Component.literal("n").withColor(0x44FA3E),
                Component.literal("c").withColor(0x4AF73E),
                Component.literal("h").withColor(0x4FF43D),
                Component.literal("a").withColor(0x55F13D),
                Component.literal("n").withColor(0x5AED3D),
                Component.literal("t").withColor(0x60EA3C),
                Component.literal("e").withColor(0x65E73C),
                Component.literal("d ").withColor(0x6BE43B),
                Component.literal("W").withColor(0x70E03B),
                Component.literal("i").withColor(0x76DD3B),
                Component.literal("t").withColor(0x7BDA3A),
                Component.literal("h ").withColor(0x81D73A),
                Component.literal("D").withColor(0x86D339),
                Component.literal("r").withColor(0x8CD039),
                Component.literal("a").withColor(0x91CD39),
                Component.literal("g").withColor(0x97CA38),
                Component.literal("o").withColor(0x9CC638),
                Component.literal("n").withColor(0xA2C337),
                Component.literal("f").withColor(0xA7C037),
                Component.literal("i").withColor(0xADBD37),
                Component.literal("r").withColor(0xB2B936),
                Component.literal("e ").withColor(0xB8B636),
                Component.literal("A").withColor(0xBDB335),
                Component.literal("s").withColor(0xC3B035),
                Component.literal("p").withColor(0xC8AC35),
                Component.literal("e").withColor(0xCEA934),
                Component.literal("c").withColor(0xD3A634),
                Component.literal("t \\n \\n").withColor(0xFFAA00),
                Component.literal("Resistance Scorch \\n").withColor(0xAA0000),
                Component.literal("Every hit reduces a Player's Fire Resistance By 60s. \\n \\n").withColor(0xFFFFFF),
                Component.literal("Vermillion Veil \\n").withColor(0xAA0000),
                Component.literal("When falling below 3 Hearts, gain Resistance 3 For 10s. \\n").withColor(0xFFFFFF),
                Component.literal("Cooldown: 150s \\n \\n").withColor(0xFFFFFF),
                Component.literal("Shattercry \\n").withColor(0xAA0000),
                Component.literal("Holding Shift-Right Click for 2s generates a shockwave that deals heavy damage and knockback, applies Weakness for 10s, and briefly stuns Players within 7 blocks. \\n").withColor(0xFFFFFF),
                Component.literal("Cooldown: 90s \\n \\n").withColor(0xFFFFFF)

                //Component.translatable("item.disenchanted.lore.draconian_edge").withStyle(Style.EMPTY.withColor(ChatFormatting.WHITE).withItalic(false))
        )));

    }

    private static void modifyDigdag(DataComponentMap.Builder builder) {

        builder.set(DataComponents.ITEM_NAME, Component.empty()
                .append(Component.literal("S").withColor(0x00AA00))
                .append(Component.literal("c").withColor(0x07C51C))
                .append(Component.literal("y").withColor(0x0ECC38))
                .append(Component.literal("l").withColor(0x15D354))
                .append(Component.literal("l").withColor(0x1CDA70))
                .append(Component.literal("a ").withColor(0x23E18D))
                .append(Component.literal("F").withColor(0x2AE8A9))
                .append(Component.literal("a").withColor(0x31EFC5))
                .append(Component.literal("n").withColor(0x38F6E1))
                .append(Component.literal("g").withColor(0x55FFFF))
        );
        builder.set(DataComponents.CUSTOM_NAME, Component.empty().withStyle(style -> style.withItalic(false))
                .append(Component.literal("S").withColor(0x00AA00))
                .append(Component.literal("c").withColor(0x07C51C))
                .append(Component.literal("y").withColor(0x0ECC38))
                .append(Component.literal("l").withColor(0x15D354))
                .append(Component.literal("l").withColor(0x1CDA70))
                .append(Component.literal("a ").withColor(0x23E18D))
                .append(Component.literal("F").withColor(0x2AE8A9))
                .append(Component.literal("a").withColor(0x31EFC5))
                .append(Component.literal("n").withColor(0x38F6E1))
                .append(Component.literal("g").withColor(0x55FFFF))
        );
        builder.set(DataComponents.RARITY, Rarity.EPIC);
        builder.set(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, true);
        builder.set(DataComponents.REPAIR_COST, 999);
        builder.set(DataComponents.UNBREAKABLE, Unit.INSTANCE);
        builder.set(DisenchantedDataComponents.EXPANDABLE_TOOLTIP, ExpandableTooltip.create(List.of(
                Component.literal("『").withColor(0x0000AA),
                Component.literal("W").withColor(0x0000B7),
                Component.literal("i").withColor(0x0000B0),
                Component.literal("t").withColor(0x0000A9),
                Component.literal("h").withColor(0x0000A2),
                Component.literal("e").withColor(0x00009C),
                Component.literal("r").withColor(0x000095),
                Component.literal("i").withColor(0x00008E),
                Component.literal("n").withColor(0x000087),
                Component.literal("g ").withColor(0x000080),
                Component.literal("F").withColor(0x00007A),
                Component.literal("a").withColor(0x000073),
                Component.literal("n").withColor(0x00006C),
                Component.literal("g").withColor(0x000065),
                Component.literal(", ").withColor(0x00005F),
                Component.literal("A").withColor(0x000058),
                Component.literal("b").withColor(0x000051),
                Component.literal("y").withColor(0x00004A),
                Component.literal("s").withColor(0x000043),
                Component.literal("s").withColor(0x00003D),
                Component.literal("a").withColor(0x000036),
                Component.literal("l ").withColor(0x00002F),
                Component.literal("D").withColor(0x000028),
                Component.literal("e").withColor(0x000021),
                Component.literal("p").withColor(0x00001B),
                Component.literal("t").withColor(0x000014),
                Component.literal("h").withColor(0x00000D),
                Component.literal("s").withColor(0x000006),
                Component.literal("』 \\n \\n").withColor(0x000000),
                Component.literal("E").withColor(0x55FF55),
                Component.literal("n").withColor(0x3FFE46),
                Component.literal("c").withColor(0x3FFE4D),
                Component.literal("h").withColor(0x3FFE55),
                Component.literal("a").withColor(0x3FFE5C),
                Component.literal("n").withColor(0x3FFE63),
                Component.literal("t").withColor(0x3FFD6B),
                Component.literal("e").withColor(0x3FFE72),
                Component.literal("d ").withColor(0x3FFE79),
                Component.literal("W").withColor(0x3FFE81),
                Component.literal("i").withColor(0x3FFE88),
                Component.literal("t").withColor(0x3EFE8F),
                Component.literal("h ").withColor(0x3FFE97),
                Component.literal("A").withColor(0x3FFE9E),
                Component.literal("n").withColor(0x3FFEA5),
                Component.literal("c").withColor(0x3FFEAD),
                Component.literal("i").withColor(0x3FFEB4),
                Component.literal("e").withColor(0x3FFEBB),
                Component.literal("n").withColor(0x3FFEC3),
                Component.literal("t ").withColor(0x3FFECA),
                Component.literal("R").withColor(0x3FFED1),
                Component.literal("i").withColor(0x3FFED9),
                Component.literal("p").withColor(0x3FFEE0),
                Component.literal("t").withColor(0x3FFEE7),
                Component.literal("i").withColor(0x3FFEEF),
                Component.literal("d").withColor(0x3FFEF6),
                Component.literal("e \\n \\n").withColor(0x55FFFF),
                Component.literal("Hadal Blight \\n").withColor(0x5555FF),
                Component.literal("On hit applies Poison for 2s. \\n \\n").withColor(0xFFFFFF),
                Component.literal("Abyssal Mark \\n").withColor(0x5555FF),
                Component.literal("Every 5th hit deals double damage and drags the Player towards you. \\n \\n").withColor(0xFFFFFF),
                Component.literal("Eutrophication \\n").withColor(0x5555FF),
                Component.literal("Applies Weakness for 5s to Players in water within a 7 block radius after hit. \\n \\n").withColor(0xFFFFFF)
               // Component.translatable("item.disenchanted.lore.scylla").withStyle(Style.EMPTY.withColor(ChatFormatting.WHITE).withItalic(false))
        )));

    }

    private static void modifySkyFracture(DataComponentMap.Builder builder) {

        builder.set(DataComponents.ITEM_NAME, Component.empty()
                .append(Component.literal("S").withColor(0x0000AA))
                .append(Component.literal("k").withColor(0x0619C4))
                .append(Component.literal("y ").withColor(0x0C32CA))
                .append(Component.literal("F").withColor(0x124CD1))
                .append(Component.literal("r").withColor(0x1965D7))
                .append(Component.literal("a").withColor(0x1F7FDE))
                .append(Component.literal("c").withColor(0x2598E4))
                .append(Component.literal("t").withColor(0x2CB1EA))
                .append(Component.literal("u").withColor(0x32CBF1))
                .append(Component.literal("r").withColor(0x38E4F7))
                .append(Component.literal("e").withColor(0x55FFFF))
        );
        builder.set(DataComponents.CUSTOM_NAME, Component.empty().withStyle(style -> style.withItalic(false))
                .append(Component.literal("S").withColor(0x0000AA))
                .append(Component.literal("k").withColor(0x0619C4))
                .append(Component.literal("y ").withColor(0x0C32CA))
                .append(Component.literal("F").withColor(0x124CD1))
                .append(Component.literal("r").withColor(0x1965D7))
                .append(Component.literal("a").withColor(0x1F7FDE))
                .append(Component.literal("c").withColor(0x2598E4))
                .append(Component.literal("t").withColor(0x2CB1EA))
                .append(Component.literal("u").withColor(0x32CBF1))
                .append(Component.literal("r").withColor(0x38E4F7))
                .append(Component.literal("e").withColor(0x55FFFF))
        );
        builder.set(DataComponents.RARITY, Rarity.EPIC);
        builder.set(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, true);
        builder.set(DataComponents.REPAIR_COST, 999);
        builder.set(DataComponents.UNBREAKABLE, Unit.INSTANCE);
        builder.set(DisenchantedDataComponents.EXPANDABLE_TOOLTIP, ExpandableTooltip.create(List.of(
                Component.literal("『").withColor(0x5555FF),
                Component.literal("S").withColor(0x3F45FE),
                Component.literal("p").withColor(0x3F4BFE),
                Component.literal("l").withColor(0x3F52FE),
                Component.literal("i").withColor(0x3F58FE),
                Component.literal("t").withColor(0x3F5EFE),
                Component.literal("t").withColor(0x3F65FE),
                Component.literal("i").withColor(0x3F6BFE),
                Component.literal("n").withColor(0x3F71FE),
                Component.literal("g ").withColor(0x3E78FE),
                Component.literal("T").withColor(0x3F7EFE),
                Component.literal("h").withColor(0x3F85FD),
                Component.literal("u").withColor(0x3F8BFE),
                Component.literal("n").withColor(0x3F91FE),
                Component.literal("d").withColor(0x3F98FE),
                Component.literal("e").withColor(0x3F9EFE),
                Component.literal("r").withColor(0x3FA4FE),
                Component.literal(", ").withColor(0x3FABFE),
                Component.literal("S").withColor(0x3FB1FE),
                Component.literal("h").withColor(0x3FB7FE),
                Component.literal("a").withColor(0x3FBEFE),
                Component.literal("t").withColor(0x3FC4FE),
                Component.literal("t").withColor(0x3FCBFE),
                Component.literal("e").withColor(0x3FD1FE),
                Component.literal("r").withColor(0x3FD7FE),
                Component.literal("e").withColor(0x3FDEFE),
                Component.literal("d ").withColor(0x3FE4FE),
                Component.literal("S").withColor(0x3FEAFE),
                Component.literal("k").withColor(0x3FF1FE),
                Component.literal("y").withColor(0x3FF7FE),
                Component.literal("』 \\n \\n").withColor(0x55FFFF),
                Component.literal("E").withColor(0x55FF55),
                Component.literal("n").withColor(0x3FFE4A),
                Component.literal("c").withColor(0x3FFE55),
                Component.literal("h").withColor(0x3FFE60),
                Component.literal("a").withColor(0x3FFE6B),
                Component.literal("n").withColor(0x3FFE77),
                Component.literal("t").withColor(0x3FFE82),
                Component.literal("e").withColor(0x3FFE8D),
                Component.literal("d ").withColor(0x3FFE98),
                Component.literal("w").withColor(0x3FFEA4),
                Component.literal("i").withColor(0x3FFEAF),
                Component.literal("t").withColor(0x3FFEBA),
                Component.literal("h ").withColor(0x3FFEC5),
                Component.literal("L").withColor(0x3FFED1),
                Component.literal("u").withColor(0x3FFEDC),
                Component.literal("n").withColor(0x3FFEE7),
                Component.literal("g").withColor(0x3FFEF2),
                Component.literal("e \\n \\n").withColor(0x55FFFF),
                Component.literal("Skyfall \\n").withColor(0x55FFFF),
                Component.literal("Hitting players after falling 10 blocks strikes them with lightning, dealing heavy damage, and briefly stuns them. \\n \\n").withColor(0xFFFFFF),
                Component.literal("Heaven Piercer \\n").withColor(0x55FFFF),
                Component.literal("On hitting a shielding Player, disables their shield for 8s and applies Mining Fatigue for 3s. \\n \\n").withColor(0xFFFFFF),
                Component.literal("Stormstrde \\n").withColor(0x55FFFF),
                Component.literal("Provides innate Speed when in Main or Off-Hand, and reduces fall damage by half. \\n \\n").withColor(0xFFFFFF)
        )));

    }

    private static void modifyAbyssopalegicShard(DataComponentMap.Builder builder) {

        builder.set(DataComponents.RARITY, Rarity.EPIC);
        builder.set(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, true);

        builder.set(DataComponents.LORE, new ItemLore(List.of(
                Component.literal("Mythic Ritual Shard").withStyle(Style.EMPTY.withColor(ChatFormatting.DARK_GRAY).withItalic(false))
        )));

        builder.set(DisenchantedDataComponents.EXPANDABLE_TOOLTIP, ExpandableTooltip.create(List.of(
                Component.literal("Holds the enchanted power of the mythical ").withStyle(Style.EMPTY.withColor(ChatFormatting.GRAY)),
                Component.literal("Scylla Fang").withStyle(Style.EMPTY.withColor(ChatFormatting.GOLD).withItalic(Boolean.TRUE)),
                Component.literal(". \\n \\n Use this item at the ").withStyle(Style.EMPTY.withColor(ChatFormatting.GRAY)),
                Component.literal("mythic altar ").withStyle(Style.EMPTY.withColor(ChatFormatting.WHITE)),
                Component.literal("to begin a ").withStyle(Style.EMPTY.withColor(ChatFormatting.GRAY)),
                Component.literal("summoning ritual. ").withStyle(Style.EMPTY.withColor(ChatFormatting.WHITE)),
                Component.literal("You will gain ").withStyle(Style.EMPTY.withColor(ChatFormatting.GRAY)),
                Component.literal("Resistance I ").withStyle(Style.EMPTY.withColor(ChatFormatting.DARK_PURPLE)),
                Component.literal("for the duration of the ritual. \\n \\n  ").withStyle(Style.EMPTY.withColor(ChatFormatting.GRAY)),
                Component.literal("Be warned! Beginning a ritual will alert all online players...").withStyle(Style.EMPTY.withColor(ChatFormatting.DARK_RED).withItalic(Boolean.TRUE))
        )));

    }

    private static void modifyInfernalShard(DataComponentMap.Builder builder) {

        builder.set(DataComponents.RARITY, Rarity.EPIC);
        builder.set(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, true);

        builder.set(DataComponents.LORE, new ItemLore(List.of(
                Component.literal("Mythic Ritual Shard").withStyle(Style.EMPTY.withColor(ChatFormatting.DARK_GRAY).withItalic(false))
        )));

        builder.set(DisenchantedDataComponents.EXPANDABLE_TOOLTIP, ExpandableTooltip.create(List.of(
                Component.literal("Holds the enchanted power of the mythical ").withStyle(Style.EMPTY.withColor(ChatFormatting.GRAY)),
                Component.literal("Draconian Edge").withStyle(Style.EMPTY.withColor(ChatFormatting.GOLD).withItalic(Boolean.TRUE)),
                Component.literal(". \\n \\n Use this item at the ").withStyle(Style.EMPTY.withColor(ChatFormatting.GRAY)),
                Component.literal("mythic altar ").withStyle(Style.EMPTY.withColor(ChatFormatting.WHITE)),
                Component.literal("to begin a ").withStyle(Style.EMPTY.withColor(ChatFormatting.GRAY)),
                Component.literal("summoning ritual. ").withStyle(Style.EMPTY.withColor(ChatFormatting.WHITE)),
                Component.literal("You will gain ").withStyle(Style.EMPTY.withColor(ChatFormatting.GRAY)),
                Component.literal("Resistance I ").withStyle(Style.EMPTY.withColor(ChatFormatting.DARK_PURPLE)),
                Component.literal("for the duration of the ritual. \\n \\n  ").withStyle(Style.EMPTY.withColor(ChatFormatting.GRAY)),
                Component.literal("Be warned! Beginning a ritual will alert all online players...").withStyle(Style.EMPTY.withColor(ChatFormatting.DARK_RED).withItalic(Boolean.TRUE))
        )));

    }

    private static void modifyFracturedShard(DataComponentMap.Builder builder) {

        builder.set(DataComponents.RARITY, Rarity.EPIC);
        builder.set(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, true);

        builder.set(DataComponents.LORE, new ItemLore(List.of(
                Component.literal("Mythic Ritual Shard").withStyle(Style.EMPTY.withColor(ChatFormatting.DARK_GRAY).withItalic(false))
        )));

        builder.set(DisenchantedDataComponents.EXPANDABLE_TOOLTIP, ExpandableTooltip.create(List.of(
                Component.literal("Holds the enchanted power of the mythical ").withStyle(Style.EMPTY.withColor(ChatFormatting.GRAY)),
                Component.literal("Sky Fracture").withStyle(Style.EMPTY.withColor(ChatFormatting.GOLD).withItalic(Boolean.TRUE)),
                Component.literal(". \\n \\n Use this item at the ").withStyle(Style.EMPTY.withColor(ChatFormatting.GRAY)),
                Component.literal("mythic altar ").withStyle(Style.EMPTY.withColor(ChatFormatting.WHITE)),
                Component.literal("to begin a ").withStyle(Style.EMPTY.withColor(ChatFormatting.GRAY)),
                Component.literal("summoning ritual. ").withStyle(Style.EMPTY.withColor(ChatFormatting.WHITE)),
                Component.literal("You will gain ").withStyle(Style.EMPTY.withColor(ChatFormatting.GRAY)),
                Component.literal("Resistance I ").withStyle(Style.EMPTY.withColor(ChatFormatting.DARK_PURPLE)),
                Component.literal("for the duration of the ritual. \\n \\n  ").withStyle(Style.EMPTY.withColor(ChatFormatting.GRAY)),
                Component.literal("Be warned! Beginning a ritual will alert all online players...").withStyle(Style.EMPTY.withColor(ChatFormatting.DARK_RED).withItalic(Boolean.TRUE))
        )));

    }

    private static void modifyTerminator(DataComponentMap.Builder builder) {

        builder.set(DataComponents.RARITY, Rarity.EPIC);
        builder.set(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, false);
        builder.set(DisenchantedDataComponents.EXPANDABLE_TOOLTIP, ExpandableTooltip.create(List.of(
                Component.literal("Only those bold enough to craft this bow may learn of its ").withStyle(Style.EMPTY.withColor(ChatFormatting.GRAY).withItalic(true)),
                Component.literal("true power").withStyle(Style.EMPTY.withColor(ChatFormatting.LIGHT_PURPLE).withItalic(true)),
                Component.literal("...").withStyle(Style.EMPTY.withColor(ChatFormatting.GRAY).withItalic(true))
        )));

    }

    private static void modifyCobwebCleaners(DataComponentMap.Builder builder) {

        builder.set(DataComponents.RARITY, Rarity.RARE);
        builder.set(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, true);

        builder.set(DataComponents.LORE, new ItemLore(List.of(
                Component.literal("<READ DESCRIPTION BEFORE USE>").withStyle(Style.EMPTY.withColor(ChatFormatting.RED).withItalic(true))
        )));

        builder.set(DisenchantedDataComponents.EXPANDABLE_TOOLTIP, ExpandableTooltip.create(List.of(
                Component.literal("A Quality-of-Life item that allows you to ").withStyle(Style.EMPTY.withColor(ChatFormatting.GRAY).withItalic(false)),
                Component.literal("instamine cobwebs").withStyle(Style.EMPTY.withColor(ChatFormatting.WHITE).withItalic(false)),
                Component.literal(". This item is ").withStyle(Style.EMPTY.withColor(ChatFormatting.GRAY).withItalic(false)),
                Component.literal("ONLY ").withStyle(Style.EMPTY.withColor(ChatFormatting.RED).withItalic(true).withBold(true)),
                Component.literal("to be used to clean up cobwebs after a battle, and ").withStyle(Style.EMPTY.withColor(ChatFormatting.GRAY).withItalic(false)),
                Component.literal("NOT IN PVP").withStyle(Style.EMPTY.withColor(ChatFormatting.RED).withBold(true).withItalic(false)),
                Component.literal(". \\n \\n Misuse of this item is bannable. \\n").withStyle(Style.EMPTY.withColor(ChatFormatting.GRAY).withItalic(false))
        )));

        builder.set(ATTRIBUTE_MODIFIERS, ItemAttributeModifiers.builder()
                .add(
                        Attributes.MINING_EFFICIENCY,
                        new AttributeModifier(
                                DisenchantedMain.id("instamine"),
                                200,
                                AttributeModifier.Operation.ADD_VALUE
                        ),
                        EquipmentSlotGroup.MAINHAND
                )
                .build()
        );

        builder.set(DataComponents.TOOLTIP_DISPLAY, builder.getOrDefault(TOOLTIP_DISPLAY, TooltipDisplay.DEFAULT)
                        .withHidden(ENCHANTMENTS, true)
                        .withHidden(UNBREAKABLE, true)
        );

    }


}
