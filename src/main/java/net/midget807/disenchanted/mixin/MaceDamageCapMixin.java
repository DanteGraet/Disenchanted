package net.midget807.disenchanted.mixin;

import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.MaceItem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(MaceItem.class)
public abstract class MaceDamageCapMixin {
    private static final float MAX_SMASH_BONUS = 22.0F;

    @Inject(method = "getAttackDamageBonus", at = @At("RETURN"), cancellable = true)
    private void disenchanted$maceDamageCap(Entity victim, float ignoredDamage, DamageSource damageSource, CallbackInfoReturnable<Float> cir) {
        cir.setReturnValue(Math.min(cir.getReturnValue(), MAX_SMASH_BONUS));
    }
}
