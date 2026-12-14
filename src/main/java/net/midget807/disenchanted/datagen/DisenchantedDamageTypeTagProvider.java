package net.midget807.disenchanted.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.midget807.disenchanted.DisenchantedMain;
import net.midget807.disenchanted.registry.DisenchantedDamageTypes;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.damagesource.DamageTypes;

import java.util.concurrent.CompletableFuture;

public class DisenchantedDamageTypeTagProvider extends FabricTagsProvider<DamageType> {

    public DisenchantedDamageTypeTagProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
        super(output, Registries.DAMAGE_TYPE, registryLookupFuture);
    }

    public static final TagKey<DamageType> MYTHICS_IMMUNE_TO = TagKey.create(Registries.DAMAGE_TYPE, DisenchantedMain.id("mythics_immune_to"));

    @Override
    protected void addTags(HolderLookup.Provider wrapperLookup) {

        builder(MYTHICS_IMMUNE_TO)
                .add(DamageTypes.IN_FIRE)
                .add(DamageTypes.EXPLOSION)
                .add(DamageTypes.BAD_RESPAWN_POINT)
                .add(DamageTypes.FIREWORKS)
                .add(DamageTypes.PLAYER_EXPLOSION)
                .add(DamageTypes.CACTUS);
    }

}
