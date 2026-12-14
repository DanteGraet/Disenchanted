package net.midget807.disenchanted.registry;

import net.midget807.disenchanted.DisenchantedMain;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.entity.LivingEntity;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class DisenchantedDamageTypes {
    public static final ResourceKey<DamageType> PUFFERFISH = ResourceKey.create(Registries.DAMAGE_TYPE, DisenchantedMain.id("pufferfish"));

    public static DamageSource pufferfish(@NotNull LivingEntity livingEntity) {
        DamageSource source = pufferfish(livingEntity, null);
        return source;
    }
    public static DamageSource pufferfish(@NotNull LivingEntity livingEntity, @Nullable LivingEntity attacker) {
        DamageSource source = livingEntity.damageSources().source(PUFFERFISH, attacker);
        return source;
    }

    public static void registerModDamageTypes() {
        DisenchantedMain.LOGGER.info("Registering Disenchanted Damage Types");
    }
}
