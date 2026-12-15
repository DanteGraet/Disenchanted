package net.midget807.disenchanted.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.world.effect.HealOrHarmMobEffect;
import net.minecraft.world.effect.InstantaneousMobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(HealOrHarmMobEffect.class)
public abstract class HealOrHarmMobEffectMixin extends InstantaneousMobEffect {

    public HealOrHarmMobEffectMixin(MobEffectCategory category, int color) {
        super(category, color);
    }

    @ModifyArg(
            method = "applyEffectTick",
            at = @At(value = "INVOKE",
                    target = "Lnet/minecraft/world/entity/LivingEntity;hurtServer(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/damagesource/DamageSource;F)Z"),
            index = 2)
    public float hurtServerTick(float damage) {

        return damage/2;

    }

    @ModifyArg(
            method = "applyInstantaneousEffect",
            at = @At(value = "INVOKE",
                    target = "Lnet/minecraft/world/entity/LivingEntity;hurtServer(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/damagesource/DamageSource;F)Z"),
            index = 2)
    public float hurtServerInstantaneous(float damage) {

        return damage/2;

    }




}
