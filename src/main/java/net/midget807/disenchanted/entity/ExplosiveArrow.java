package net.midget807.disenchanted.entity;

import net.midget807.disenchanted.registry.DisenchantedEntities;
import net.midget807.disenchanted.registry.DisenchantedItems;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import org.jspecify.annotations.Nullable;

public class ExplosiveArrow extends AbstractArrow {
    public ExplosiveArrow(EntityType<? extends AbstractArrow> type, Level level) {
        super(type, level);
    }

    public ExplosiveArrow(Level level, double x, double y, double z, ItemStack pickupItemStack, @Nullable ItemStack firedFromWeapon) {
        super(DisenchantedEntities.EXPLOSIVE_ARROW, x, y, z, level, pickupItemStack, firedFromWeapon);
    }

    public ExplosiveArrow(Level level, LivingEntity mob, ItemStack pickupItemStack, @Nullable ItemStack firedFromWeapon) {
        super(DisenchantedEntities.EXPLOSIVE_ARROW, mob, level, pickupItemStack, firedFromWeapon);
    }

    @Override
    protected ItemStack getDefaultPickupItem() {
        return new ItemStack(DisenchantedItems.EXPLOSIVE_ARROW);
    }

    @Override
    protected void onHit(HitResult hitResult) {
        super.onHit(hitResult);
        this.level().explode(this, this.getX(), this.getY(), this.getZ(), 1.0f, Level.ExplosionInteraction.NONE);
        this.discard();
    }

    @Override
    public void tick() {
        super.tick();
        if (!this.isInGround()) {
            spawnParticles(1);
        }
    }

    private void spawnParticles(int amount) {
        for (int i = 0; i < amount; ++i) {
            this.level().addParticle(ParticleTypes.SMOKE, this.getX(), this.getY(), this.getZ(), Mth.randomBetween(random, -0.5f, 0.5f) * 0.083333336f * 0.05, 0.05f, Mth.randomBetween(random, -0.5f, 0.5f) * 0.083333336f * 0.05);
        }
    }
}
