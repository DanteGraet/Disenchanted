package net.midget807.disenchanted.mixin;

import net.midget807.disenchanted.component.TripleShotContents;
import net.midget807.disenchanted.component.TripleShotProjectiles;
import net.midget807.disenchanted.item.HeavyCrossbowItem;
import net.midget807.disenchanted.registry.DisenchantedDataComponents;
import net.midget807.disenchanted.registry.DisenchantedItems;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ProjectileWeaponItem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.List;
import java.util.function.Predicate;

import static net.midget807.disenchanted.registry.DisenchantedDataComponents.*;

@Mixin(CrossbowItem.class)
public abstract class CrossbowItemMixin extends ProjectileWeaponItem {
    public CrossbowItemMixin(Properties properties) {
        super(properties);
    }

    @Inject(method = "tryLoadProjectiles", at = @At("HEAD"), cancellable = true)
    private static void disenchanted$modifyTripleShotLoading(LivingEntity shooter, ItemStack heldItem, CallbackInfoReturnable<Boolean> cir) {
        if (heldItem.is(DisenchantedItems.HEAVY_CROSSBOW)) {
            List<ItemStack> drawn = drawTripleShot(heldItem, getTripleShotProjectiles(heldItem, shooter), shooter);
            if (!drawn.isEmpty()) {
                heldItem.set(TRIPLE_SHOT_PROJECTILES, TripleShotProjectiles.ofNonEmpty(drawn));
                cir.setReturnValue(true);
            } else {
                cir.setReturnValue(false);
            }
        }
    }

    @Unique
    private static List<ItemStack> drawTripleShot(ItemStack heldItem, List<ItemStack> projectile, LivingEntity shooter) {
        return null;
    }

    @Unique
    private static List<ItemStack> getTripleShotProjectiles(ItemStack heldWeapon, LivingEntity shooter) {
        Predicate<ItemStack> supportedProjectiles = ProjectileWeaponItem.ARROW_ONLY;
        TripleShotContents contents = heldWeapon.getOrDefault(DisenchantedDataComponents.TRIPLE_SHOT_CONTENTS, TripleShotContents.EMPTY);
        return null;
    }
}
