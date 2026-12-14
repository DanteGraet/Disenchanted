package net.midget807.disenchanted.effect;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.InstantaneousMobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import org.jspecify.annotations.Nullable;

public class ModifiedHealOrHarmMobEffect extends InstantaneousMobEffect {
    private final boolean isHarm;

    public ModifiedHealOrHarmMobEffect(final MobEffectCategory category, final int color, final boolean isHarm) {
        super(category, color);
        this.isHarm = isHarm;
    }

    @Override
    public boolean applyEffectTick(final ServerLevel level, final LivingEntity mob, final int amplification) {
        if (this.isHarm == mob.isInvertedHealAndHarm()) {
            mob.heal(Math.max(3 << amplification, 0));
        } else {
            mob.hurtServer(level, mob.damageSources().magic(), 2 << amplification);
        }

        return true;
    }

    @Override
    public void applyInstantaneousEffect(
            final ServerLevel serverLevel,
            final @Nullable Entity source,
            final @Nullable Entity owner,
            final LivingEntity mob,
            final int amplification,
            final double scale
    ) {
        if (this.isHarm == mob.isInvertedHealAndHarm()) {
            int amount = (int)(scale * (3 << amplification) + 0.5);
            mob.heal(amount);
        } else {
            int amount = (int)(scale * (2 << amplification) + 0.5);
            if (source == null) {
                mob.hurtServer(serverLevel, mob.damageSources().magic(), amount);
            } else {
                mob.hurtServer(serverLevel, mob.damageSources().indirectMagic(source, owner), amount);
            }
        }
    }
}
