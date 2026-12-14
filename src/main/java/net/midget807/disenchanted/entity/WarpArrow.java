package net.midget807.disenchanted.entity;

import net.midget807.disenchanted.registry.DisenchantedEntities;
import net.midget807.disenchanted.registry.DisenchantedItems;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.jspecify.annotations.Nullable;

public class WarpArrow extends AbstractArrow {
    public WarpArrow(EntityType<? extends AbstractArrow> type, Level level) {
        super(type, level);
    }

    public WarpArrow(Level level, double x, double y, double z, ItemStack pickupItemStack, @Nullable ItemStack firedFromWeapon) {
        super(DisenchantedEntities.WARP_ARROW, x, y, z, level, pickupItemStack, firedFromWeapon);
    }

    public WarpArrow(Level level, LivingEntity mob, ItemStack pickupItemStack, @Nullable ItemStack firedFromWeapon) {
        super(DisenchantedEntities.WARP_ARROW, mob, level, pickupItemStack, firedFromWeapon);
    }

    @Override
    protected ItemStack getDefaultPickupItem() {
        return new ItemStack(DisenchantedItems.WARP_ARROW);
    }
}
