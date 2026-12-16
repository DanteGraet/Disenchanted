package net.midget807.disenchanted.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootSubProvider;
import net.midget807.disenchanted.registry.DisenchantedBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.IntLimit;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.entries.LootPoolEntryContainer;
import net.minecraft.world.level.storage.loot.entries.UniformContainerBase;
import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount;
import net.minecraft.world.level.storage.loot.functions.LimitCount;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;

import java.util.concurrent.CompletableFuture;

public class DisenchantedBlockLootTableProvider extends FabricBlockLootSubProvider {
    public DisenchantedBlockLootTableProvider(FabricPackOutput packOutput, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(packOutput, registriesFuture);
    }

    @Override
    public void generate() {
        add(DisenchantedBlocks.GLISTERING_MELON, createMultiOreDrops(DisenchantedBlocks.GLISTERING_MELON, Items.GLISTERING_MELON_SLICE, 3, 7, 9));
    }

    // this is entirely from (with slight changes (max))
    // https://www.youtube.com/watch?v=K3N2S7tJROo&list=PLKGarocXCE1H4l8g3c_KoRMsFzBsVjjAx&index=6
    public LootTable.Builder createMultiOreDrops(final Block block, Item item, int minDrops, int maxDrops, int max) {
        return this.createSilkTouchDispatchTable(block, (LootPoolEntryContainer.Builder)this.applyExplosionDecay(
                        block, ((UniformContainerBase.Builder) LootItem.lootTableItem(item)
                                .apply(SetItemCountFunction.setCount(ContextIntProviders.between(minDrops, maxDrops))))
                                .apply(ApplyBonusCount.addOreBonusCount(this.enchantments.getOrThrow(Enchantments.FORTUNE))))
                                .apply(LimitCount.limitCount(IntLimit.upperBound(max))));
    }
}
