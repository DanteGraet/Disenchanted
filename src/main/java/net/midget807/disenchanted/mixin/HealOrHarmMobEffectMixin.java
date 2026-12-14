package net.midget807.disenchanted.mixin;

import net.minecraft.world.effect.HealOrHarmMobEffect;
import net.minecraft.world.effect.InstantaneousMobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(HealOrHarmMobEffect.class)
public abstract class HealOrHarmMobEffectMixin extends InstantaneousMobEffect {
    public HealOrHarmMobEffectMixin(MobEffectCategory category, int color) {
        super(category, color);
    }
}
