package net.midget807.disenchanted.mixin;


import net.minecraft.world.effect.MobEffects;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.Slice;

@Mixin(MobEffects.class)
public abstract class MobEffectsMixin {

    @ModifyArg(
            method = "<clinit>",
            slice = @Slice(from = @At(value = "CONSTANT", args = "stringValue=strength")),
            at = @At(value = "INVOKE", target = "Lnet/minecraft/world/effect/MobEffect;addAttributeModifier(Lnet/minecraft/core/Holder;Lnet/minecraft/resources/Identifier;DLnet/minecraft/world/entity/ai/attributes/AttributeModifier$Operation;)Lnet/minecraft/world/effect/MobEffect;", ordinal = 0),
            index = 2
    )
    private static double modifyStrengthAmount(
            double amount
    ) {
        return 1.0;
    }

    @ModifyArg(
            method = "<clinit>",
            slice = @Slice(from = @At(value = "CONSTANT", args = "stringValue=weakness")),
            at = @At(value = "INVOKE", target = "Lnet/minecraft/world/effect/MobEffect;addAttributeModifier(Lnet/minecraft/core/Holder;Lnet/minecraft/resources/Identifier;DLnet/minecraft/world/entity/ai/attributes/AttributeModifier$Operation;)Lnet/minecraft/world/effect/MobEffect;", ordinal = 0),
            index = 2
    )
    private static double modifyWeaknessAmount(
            double amount
    ) {
        return -2.0;
    }



}


/*

holy shit that was a pain
i gotta be real this is nothing like the other mixins ive done so far and the mixin
 tutorial was just not cutting it so i resorted to having a LLM babysit me and explain
  pretty much every step to me, um, feel free to throw tomatos i deserve it.
   but hey it works! baby's first mixinExtras
   (it's great this shit is so overpowered like what do you mean i can modify a
    specific arguement of a specific method the heck???)


       anyway im off to go play sea of sorrow instead of properly test this because that dropped like 5 minutes ago
 */
