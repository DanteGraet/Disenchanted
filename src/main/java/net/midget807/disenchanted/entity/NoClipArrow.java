package net.midget807.disenchanted.entity;

import net.midget807.disenchanted.mixin.accessor.AbstractArrowAccessor;
import net.midget807.disenchanted.mixin.accessor.ProjectileAccessor;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.ProjectileDeflection;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Objects;

public class NoClipArrow extends AbstractArrow {

    public NoClipArrow(EntityType<? extends AbstractArrow> type, Level level) {
        super(type, level);
    }

    public NoClipArrow(EntityType<? extends AbstractArrow> type, double x, double y, double z, Level level, ItemStack pickupItemStack, @Nullable ItemStack firedFromWeapon) {
        super(type, x, y, z, level, pickupItemStack, firedFromWeapon);
    }

    public NoClipArrow(EntityType<? extends AbstractArrow> type, LivingEntity mob, Level level, ItemStack pickupItemStack, @Nullable ItemStack firedFromWeapon) {
        super(type, mob, level, pickupItemStack, firedFromWeapon);
    }

    @Override
    public void tick() {
        boolean physicsEnabled = !this.isNoPhysics();
        Vec3 movement = this.getDeltaMovement();
        BlockPos blockPos = this.blockPosition();
        BlockState blockState = this.level().getBlockState(blockPos);
        if (!blockState.isAir() && physicsEnabled) {
            // removed
        }
        if (this.shakeTime > 0) {
            this.shakeTime--;
        }

        if (this.isInWaterOrRain()) {
            this.clearFire();
        }

        if (this.isInGround() && physicsEnabled) {
            // Removed
        } else {
            this.inGroundTime = 0;
            Vec3 originalPosition = this.position();
            if (this.isInWater()) {
                ((AbstractArrowAccessor) this).disenchanted$addBubbleParticles(originalPosition);
            }

            if (this.isCritArrow()) {
                for (int i = 0; i < 4; i++) {
                    this.level()
                            .addParticle(
                                    ParticleTypes.CRIT,
                                    originalPosition.x + movement.x * i / 4.0,
                                    originalPosition.y + movement.y * i / 4.0,
                                    originalPosition.z + movement.z * i / 4.0,
                                    -movement.x,
                                    -movement.y + 0.2,
                                    -movement.z
                            );
                }
            }

            float yRot;

            yRot = (float)(Mth.atan2(movement.x, movement.z) * 180.0F / (float)Math.PI);

            float xRot = (float)(Mth.atan2(movement.y, movement.horizontalDistance()) * 180.0F / (float)Math.PI);
            this.setXRot(xRot);
            this.setYRot(yRot);
            this.checkLeftOwner();
            if (physicsEnabled) {
            } else {
                BlockHitResult blockHitResult = this.level()
                        .clipIncludingBorder(new ClipContext(originalPosition, originalPosition.add(movement), ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, this));
                this.disenchanted$stepMoveAndHit(blockHitResult, originalPosition, originalPosition.add(movement));
                this.setPos(originalPosition.add(movement));
            }

            if (!this.isInWater()) {
                ((AbstractArrowAccessor) this).disenchanted$setApplyInertia(this.getAirDrag());
            }

            if (physicsEnabled && !this.isInGround()) {
                this.applyGravity();
            }
            this.projectileClassTick();
        }
    }

    @Override
    protected ItemStack getDefaultPickupItem() {
        return new ItemStack(Items.ARROW);
    }

    private void disenchanted$stepMoveAndHit(BlockHitResult blockHitResult, Vec3 originalPosition, Vec3 nextPosition) {
        while (this.isAlive()) {
            Vec3 initialPosition = this.position();
            ArrayList<EntityHitResult> entitiesHit = new ArrayList<>(this.findHitEntities(originalPosition, nextPosition));
            entitiesHit.sort(Comparator.comparingDouble(c -> initialPosition.distanceToSqr(c.getEntity().position())));
            EntityHitResult firstEntityHit = entitiesHit.isEmpty() ? null : entitiesHit.getFirst();
            Vec3 nextLocation = Objects.requireNonNullElse(firstEntityHit, blockHitResult).getLocation();

            this.applyEffectsFromBlocks(initialPosition, nextLocation);
            if (this.portalProcess != null && this.portalProcess.isInsidePortalThisTick()) {
                this.handlePortal();
            }

            if (entitiesHit.isEmpty()) {
                if (this.isAlive() && blockHitResult.getType() != HitResult.Type.MISS) {
                    this.hitTargetOrDeflectSelf(blockHitResult);
                    this.needsSync = true;
                }
                break;
            } else if (this.isAlive()) {
                ProjectileDeflection deflection = ((AbstractArrowAccessor) this).disenchanted$hitTargetsOrDeflectSelf(entitiesHit);
                this.needsSync = true;
                if (this.getPierceLevel() > 0 && deflection == ProjectileDeflection.NONE) {
                    continue;
                }
                break;
            }
        }
    }

    private void projectileClassTick() {
        if (!((ProjectileAccessor) this).disenchanted$getHasBeenShot()) {
            this.gameEvent(GameEvent.PROJECTILE_SHOOT, this.getOwner());
            ((ProjectileAccessor) this).disenchanted$setHasBeenShot(true);
        }

        this.checkLeftOwner();
        super.baseTick();
        ((ProjectileAccessor) this).disenchanted$setLeftOwnerChecked(false);
    }
}
