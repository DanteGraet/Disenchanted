package net.midget807.disenchanted.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import net.midget807.disenchanted.registry.DisenchantedDamageTypes;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.animal.fish.AbstractFish;
import net.minecraft.world.entity.animal.fish.Pufferfish;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(Pufferfish.class)
public abstract class PufferfishMixin extends AbstractFish {
    public PufferfishMixin(EntityType<? extends AbstractFish> type, Level level) {
        super(type, level);
    }

    @ModifyArg(method = "touch", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/Mob;hurtServer(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/damagesource/DamageSource;F)Z"), index = 1)
    private DamageSource disenchanted$modifyPufferfishDamageSource(DamageSource source, @Local(argsOnly = true, name = "mob") Mob mob) {
        return DisenchantedDamageTypes.pufferfish(mob, (Pufferfish) ((Object) this));
    }
    @ModifyArg(method = "playerTouch", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/player/Player;hurtServer(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/damagesource/DamageSource;F)Z"), index = 1)
    private DamageSource disenchanted$modifyPufferfishDamageSourcePlayer(DamageSource source, @Local(argsOnly = true, name = "player") Player player) {
        return DisenchantedDamageTypes.pufferfish(player, (Pufferfish) ((Object) this));
    }
}
