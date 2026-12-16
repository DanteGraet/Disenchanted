package net.midget807.disenchanted.mixin;

import net.midget807.disenchanted.util.DisenchantedTags;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

//WARNING: THIS IMPLEMENTATION SUCKS!!!

@Mixin(Item.class)
public abstract class ItemMixin {

    @Inject( method = "isFoil", at = @At("HEAD"), cancellable = true)
    private void returnFalse(ItemStack itemStack, CallbackInfoReturnable<Boolean> cir) {
        cir.setReturnValue(Boolean.FALSE); //this makes sure that enchanted items do not have a glint; only items with glint override will.
    }

    @Inject( method = "inventoryTick", at = @At("HEAD"))
    private void applyInnateEnchantments(
            ItemStack itemStack,
            ServerLevel level,
            Entity owner,
            EquipmentSlot slot,
            CallbackInfo ci
    ) {

        if (!itemStack.is(DisenchantedTags.Items.HAS_INNATE_ENCHANTMENTS)) { return; }
        else {

            if (itemStack.is(DisenchantedTags.Items.INNATE_SILK_TOUCH)) {

                Holder<Enchantment> enchant = level.registryAccess().lookupOrThrow(Registries.ENCHANTMENT)
                        .getOrThrow(Enchantments.SILK_TOUCH);

                if (itemStack.getEnchantments() == ItemEnchantments.EMPTY) {
                    itemStack.enchant(enchant, 1);
                }

            }

            if (itemStack.is(DisenchantedTags.Items.INNATE_FORTUNE)) {

                Holder<Enchantment> enchant = level.registryAccess().lookupOrThrow(Registries.ENCHANTMENT)
                        .getOrThrow(Enchantments.FORTUNE);

                if (itemStack.getEnchantments() == ItemEnchantments.EMPTY) {
                    itemStack.enchant(enchant, 2);
                }

            }

            if (itemStack.is(DisenchantedTags.Items.INNATE_BLAST_PROTECTION)) {

                Holder<Enchantment> enchant = level.registryAccess().lookupOrThrow(Registries.ENCHANTMENT)
                        .getOrThrow(Enchantments.BLAST_PROTECTION);

                if (itemStack.getEnchantments() == ItemEnchantments.EMPTY) {
                    itemStack.enchant(enchant, 2);
                }

            }

            if (itemStack.is(DisenchantedTags.Items.INNATE_PROJECTILE_PROTECTION)) {

                Holder<Enchantment> enchant = level.registryAccess().lookupOrThrow(Registries.ENCHANTMENT)
                        .getOrThrow(Enchantments.PROJECTILE_PROTECTION);

                if (itemStack.getEnchantments() == ItemEnchantments.EMPTY) {
                    itemStack.enchant(enchant, 2);
                }

            }

            if (itemStack.is(DisenchantedTags.Items.INNATE_FIRE_PROTECTION)) {

                Holder<Enchantment> enchant = level.registryAccess().lookupOrThrow(Registries.ENCHANTMENT)
                        .getOrThrow(Enchantments.FIRE_PROTECTION);

                if (itemStack.getEnchantments() == ItemEnchantments.EMPTY) {
                    itemStack.enchant(enchant, 2);
                }

            }

            if (itemStack.is(DisenchantedTags.Items.INNATE_BANE_OF_ARTHROPODS)) {

                Holder<Enchantment> enchant = level.registryAccess().lookupOrThrow(Registries.ENCHANTMENT)
                        .getOrThrow(Enchantments.BANE_OF_ARTHROPODS);

                if (itemStack.getEnchantments() == ItemEnchantments.EMPTY) {
                    itemStack.enchant(enchant, 3);
                }

            }

            if (itemStack.is(DisenchantedTags.Items.INNATE_KNOCKBACK)) {

                Holder<Enchantment> enchant = level.registryAccess().lookupOrThrow(Registries.ENCHANTMENT)
                        .getOrThrow(Enchantments.KNOCKBACK);

                if (itemStack.getEnchantments() == ItemEnchantments.EMPTY) {
                    itemStack.enchant(enchant, 1);
                }

            }

            if (itemStack.is(DisenchantedTags.Items.INNATE_SWEEPING_EDGE)) {

                Holder<Enchantment> enchant = level.registryAccess().lookupOrThrow(Registries.ENCHANTMENT)
                        .getOrThrow(Enchantments.SWEEPING_EDGE);

                if (itemStack.getEnchantments() == ItemEnchantments.EMPTY) {
                    itemStack.enchant(enchant, 3);
                }

            }

            if (itemStack.is(DisenchantedTags.Items.INNATE_SMITE)) {

                Holder<Enchantment> enchant = level.registryAccess().lookupOrThrow(Registries.ENCHANTMENT)
                        .getOrThrow(Enchantments.SMITE);

                if (itemStack.getEnchantments() == ItemEnchantments.EMPTY) {
                    itemStack.enchant(enchant, 3);
                }

            }

            if (itemStack.is(DisenchantedTags.Items.INNATE_LOYALTY)) {

                Holder<Enchantment> enchant = level.registryAccess().lookupOrThrow(Registries.ENCHANTMENT)
                        .getOrThrow(Enchantments.LOYALTY);

                if (itemStack.getEnchantments() == ItemEnchantments.EMPTY) {
                    itemStack.enchant(enchant, 3);
                }

            }

        }
    }
}
