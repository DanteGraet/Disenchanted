package net.midget807.disenchanted.entity;

import net.midget807.disenchanted.registry.DisenchantedDataComponents;
import net.midget807.disenchanted.registry.DisenchantedEntities;
import net.midget807.disenchanted.registry.DisenchantedItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ProjectileDeflection;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;

public class RicochetArrow extends AbstractArrow {
    public int bounces;
    private static final float VELOCITY_MODIFIER = 0.75f;

    public RicochetArrow(EntityType<? extends AbstractArrow> type, Level level) {
        super(type, level);
    }

    public RicochetArrow(Level level, double x, double y, double z, ItemStack pickupItemStack, @Nullable ItemStack firedFromWeapon) {
        super(DisenchantedEntities.RICOCHET_ARROW, x, y, z, level, pickupItemStack, firedFromWeapon);
        this.bounces = pickupItemStack.getOrDefault(DisenchantedDataComponents.ARROW_INT_DATA, 2);
    }

    public RicochetArrow(Level level, LivingEntity mob, ItemStack pickupItemStack, @Nullable ItemStack firedFromWeapon) {
        super(DisenchantedEntities.RICOCHET_ARROW, mob, level, pickupItemStack, firedFromWeapon);
        this.bounces = pickupItemStack.getOrDefault(DisenchantedDataComponents.ARROW_INT_DATA, 2);
    }

    @Override
    protected ItemStack getDefaultPickupItem() {
        return new ItemStack(DisenchantedItems.RICOCHET_ARROW);
    }

    @Override
    public void tick() {
        super.tick();
        if (!this.isInGround()) {
            this.spawnParticles(4);
        }
    }

    public void spawnParticles(int amount) {
        for (int i = 0; i < amount; ++i) {
            this.level().addParticle(ParticleTypes.CRIT, this.getX(), this.getY(), this.getZ(), 0.05, 0.05, 0.05);
        }
    }

    @Override
    protected void onHit(HitResult hitResult) {
        HitResult.Type type = hitResult.getType();
        if (type == HitResult.Type.BLOCK) {
            BlockHitResult blockHit = (BlockHitResult)hitResult;
            this.onHitBlock(blockHit);
            return;
        }
        super.onHit(hitResult);
    }

    @Override
    protected ProjectileDeflection hitTargetOrDeflectSelf(HitResult hitResult) {
        if (hitResult instanceof BlockHitResult blockHitResult) {
            if (!blockHitResult.isWorldBorderHit()) {
                BlockState collidedWith = this.level().getBlockState(blockHitResult.getBlockPos());
                if (collidedWith.isAir()) {
                    return ProjectileDeflection.NONE;
                }
            } else if (this.shouldBounceOnWorldBorder()) {
                ProjectileDeflection deflection = ProjectileDeflection.REVERSE;
                if (this.deflect(deflection, null, this.owner, false, 0.2)) {
                    return deflection;
                }
            }
        }
        return super.hitTargetOrDeflectSelf(hitResult);
    }

    @Override
    protected void onHitBlock(BlockHitResult hitResult) {
        Direction direction = hitResult.getDirection();
        if (this.getOwner() != null && this.getOwner() instanceof Player player) {
            player.sendSystemMessage(Component.literal("Landed: "));
            player.sendOverlayMessage(Component.literal("Vec: " + this.getDeltaMovement()));
        }
        Vec3 vec3 = this.getDeltaMovement();
        if (this.bounces == 0) {
            super.onHitBlock(hitResult);
            this.bounces = 2;
        } else {
            setInGround(false);
            if (direction == Direction.UP) {
                this.setDeltaMovement(vec3.x * VELOCITY_MODIFIER, -vec3.y * VELOCITY_MODIFIER, vec3.z * VELOCITY_MODIFIER);
                this.bounces--;
            }
            if (direction == Direction.DOWN) {
                this.setDeltaMovement(vec3.x * VELOCITY_MODIFIER, vec3.y * VELOCITY_MODIFIER * -1, vec3.z * VELOCITY_MODIFIER);
                this.bounces--;
            }
            if (direction == Direction.EAST) {
                this.setDeltaMovement(-vec3.x * VELOCITY_MODIFIER, vec3.y * VELOCITY_MODIFIER, vec3.z * VELOCITY_MODIFIER);
                this.bounces--;
            }
            if (direction == Direction.WEST) {
                this.setDeltaMovement(vec3.x * VELOCITY_MODIFIER * -1, vec3.y * VELOCITY_MODIFIER, vec3.z * VELOCITY_MODIFIER);
                this.bounces--;
            }
            if (direction == Direction.SOUTH) {
                this.setDeltaMovement(vec3.x * VELOCITY_MODIFIER, vec3.y * VELOCITY_MODIFIER, -vec3.z * VELOCITY_MODIFIER);
                this.bounces--;
            }
            if (direction == Direction.NORTH) {
                this.setDeltaMovement(vec3.x * VELOCITY_MODIFIER, vec3.y * VELOCITY_MODIFIER, vec3.z * VELOCITY_MODIFIER * -1);
                this.bounces--;
            }
        }
    }
}
