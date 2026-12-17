package net.midget807.disenchanted.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.midget807.disenchanted.registry.DisenchantedBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.BlockTags;

import java.util.concurrent.CompletableFuture;

public class DisenchantedBlockTagProvider extends FabricTagsProvider.BlockTagsProvider {
    public DisenchantedBlockTagProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
        super(output, registryLookupFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(DisenchantedBlocks.getResourceKey(DisenchantedBlocks.GLISTERING_MELON))
        ;

        tag(BlockTags.MINEABLE_WITH_AXE)
                .add(DisenchantedBlocks.getResourceKey(DisenchantedBlocks.GLISTERING_MELON))
        ;

        tag(BlockTags.NEEDS_STONE_TOOL)
                .add(DisenchantedBlocks.getResourceKey(DisenchantedBlocks.GLISTERING_MELON))
        ;

        //tag(BlockTags.ENDERMAN_HOLDABLE)
        //        .add(DisenchantedBlocks.getResourceKey(DisenchantedBlocks.GLISTERING_MELON))
        //;
    }
}
