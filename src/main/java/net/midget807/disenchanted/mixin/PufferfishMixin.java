package net.midget807.disenchanted.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import net.midget807.disenchanted.registry.DisenchantedDamageTypes;
import net.midget807.disenchanted.util.DisenchantedTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.animal.fish.AbstractFish;
import net.minecraft.world.entity.animal.fish.Pufferfish;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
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
    @ModifyArg(method = "touch", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/Mob;hurtServer(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/damagesource/DamageSource;F)Z"), index = 2)
    private float disenchanted$chainmailPufferfishDamageReduction(float damage, @Local(argsOnly = true, name = "mob") Mob mob) {
        float increment = damage / 8;
        float newDamage = damage;
        if (mob.getItemBySlot(EquipmentSlot.HEAD) != ItemStack.EMPTY && mob.getItemBySlot(EquipmentSlot.HEAD).is(DisenchantedTags.Items.CHAINMAIL_ARMOR)) {
            newDamage -= increment;
        }
        if (mob.getItemBySlot(EquipmentSlot.CHEST) != ItemStack.EMPTY && mob.getItemBySlot(EquipmentSlot.CHEST).is(DisenchantedTags.Items.CHAINMAIL_ARMOR)) {
            newDamage -= increment;
        }
        if (mob.getItemBySlot(EquipmentSlot.LEGS) != ItemStack.EMPTY && mob.getItemBySlot(EquipmentSlot.LEGS).is(DisenchantedTags.Items.CHAINMAIL_ARMOR)) {
            newDamage -= increment;
        }
        if (mob.getItemBySlot(EquipmentSlot.FEET) != ItemStack.EMPTY && mob.getItemBySlot(EquipmentSlot.FEET).is(DisenchantedTags.Items.CHAINMAIL_ARMOR)) {
            newDamage -= increment;
        }
        return newDamage;
    }
    @ModifyArg(method = "playerTouch", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/player/Player;hurtServer(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/damagesource/DamageSource;F)Z"), index = 2)
    private float disenchanted$chainmailPufferfishDamageReduction(float damage, @Local(argsOnly = true, name = "player") Player mob) {
        float increment = damage / 8;
        float newDamage = damage;
        if (mob.getItemBySlot(EquipmentSlot.HEAD) != ItemStack.EMPTY && mob.getItemBySlot(EquipmentSlot.HEAD).is(DisenchantedTags.Items.CHAINMAIL_ARMOR)) {
            newDamage -= increment;
        }
        if (mob.getItemBySlot(EquipmentSlot.CHEST) != ItemStack.EMPTY && mob.getItemBySlot(EquipmentSlot.CHEST).is(DisenchantedTags.Items.CHAINMAIL_ARMOR)) {
            newDamage -= increment;
        }
        if (mob.getItemBySlot(EquipmentSlot.LEGS) != ItemStack.EMPTY && mob.getItemBySlot(EquipmentSlot.LEGS).is(DisenchantedTags.Items.CHAINMAIL_ARMOR)) {
            newDamage -= increment;
        }
        if (mob.getItemBySlot(EquipmentSlot.FEET) != ItemStack.EMPTY && mob.getItemBySlot(EquipmentSlot.FEET).is(DisenchantedTags.Items.CHAINMAIL_ARMOR)) {
            newDamage -= increment;
        }
        return newDamage;
    }
}
