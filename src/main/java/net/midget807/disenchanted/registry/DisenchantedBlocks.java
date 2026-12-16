// ok so i have no idea what im doing but this guy seems to so...
// https://youtube.com/playlist?list=PLKGarocXCE1H4l8g3c_KoRMsFzBsVjjAx&si=aQECBrCwG2v8VIxM
// And im doing my best to merge what he says and what is done here already

package net.midget807.disenchanted.registry;

import net.midget807.disenchanted.DisenchantedMain;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

public class DisenchantedBlocks {
    public static final Map<Identifier, Block> BLOCKS = new HashMap<>();

    public static final Block GLISTERING_MELON = register("glistering_melon", properties -> new Block(
            properties.strength(2f).requiresCorrectToolForDrops().sound(SoundType.GILDED_BLACKSTONE).pushReaction(PushReaction.POPPED).lightLevel(state -> 2).mapColor(MapColor.COLOR_YELLOW)));

    private static Block register(String name, Function<BlockBehaviour.Properties, Block> function) {
        Identifier id = DisenchantedMain.id(name);
        Block registered = Registry.register(BuiltInRegistries.BLOCK, id,
                function.apply(BlockBehaviour.Properties.of().setId(ResourceKey.create(Registries.BLOCK, id))));
        registerItem(name, registered);
        BLOCKS.put(id, registered);
        return registered;
    }

    private static void registerItem(String name, Block block) {
        Identifier id = Identifier.fromNamespaceAndPath(DisenchantedMain.MOD_ID, name);
        Registry.register(BuiltInRegistries.ITEM, id,
                new BlockItem(block, new Item.Properties().useBlockDescriptionPrefix()
                        .setId(ResourceKey.create(Registries.ITEM, id))));
    }

    public static ResourceKey<Block> getResourceKey(Block block) {
        return BuiltInRegistries.BLOCK.getResourceKey(block).get();
    }

    public static ResourceKey<Item> getResourceKey(Item item) {
        return BuiltInRegistries.ITEM.getResourceKey(item).get();
    }

    public static void registerModBlocks() {
        DisenchantedMain.LOGGER.info("Registering Glistering Melon :D");
    }
}
