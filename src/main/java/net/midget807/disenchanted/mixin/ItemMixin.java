package net.midget807.disenchanted.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.midget807.disenchanted.util.DisenchantedTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

//WARNING: THIS IMPLEMENTATION SUCKS!!!

@Mixin(Item.class)
public abstract class ItemMixin {

    @ModifyReturnValue(method = "isFoil", at = @At("RETURN"))
    private boolean disenchanted$applyGlintless(boolean original) {
        ItemStack itemStack = new ItemStack(((Item)((Object) this)));
        if (itemStack.is(DisenchantedTags.Items.GLINTLESS)) {
            return false;
        }
        return original;
    }

    /*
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
                    itemStack.enchant(enchant, 1);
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
    */
}
