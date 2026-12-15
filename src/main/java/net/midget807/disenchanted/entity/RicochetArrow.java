package net.midget807.disenchanted.entity;

import net.midget807.disenchanted.mixin.accessor.AbstractArrowAccessor;
import net.midget807.disenchanted.registry.DisenchantedDataComponents;
import net.midget807.disenchanted.registry.DisenchantedEntities;
import net.midget807.disenchanted.registry.DisenchantedItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ProjectileDeflection;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jspecify.annotations.Nullable;

public class RicochetArrow extends AbstractArrow {
    public static final EntityDataAccessor<Integer> BOUNCES_REMAINING = SynchedEntityData.defineId(RicochetArrow.class, EntityDataSerializers.INT);
    private static final float VELOCITY_MODIFIER = 0.75f;

    public RicochetArrow(EntityType<? extends AbstractArrow> type, Level level) {
        super(type, level);
    }

    public RicochetArrow(Level level, double x, double y, double z, ItemStack pickupItemStack, @Nullable ItemStack firedFromWeapon) {
        super(DisenchantedEntities.RICOCHET_ARROW, x, y, z, level, pickupItemStack, firedFromWeapon);
    }

    public RicochetArrow(Level level, LivingEntity mob, ItemStack pickupItemStack, @Nullable ItemStack firedFromWeapon) {
        super(DisenchantedEntities.RICOCHET_ARROW, mob, level, pickupItemStack, firedFromWeapon);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder entityData) {
        super.defineSynchedData(entityData);
        entityData.define(BOUNCES_REMAINING, 2);
    }

    public int getBouncesRemaining() {
        return this.entityData.get(BOUNCES_REMAINING);
    }
    public void setBouncesRemaining(int value) {
        this.entityData.set(BOUNCES_REMAINING, value);
    }
    public void decrementBouncesRemaining() {
        this.setBouncesRemaining(this.getBouncesRemaining() - 1);
    }

    @Override
    protected ItemStack getDefaultPickupItem() {
        return new ItemStack(DisenchantedItems.RICOCHET_ARROW);
    }

    @Override
    public void tick() {
        this.abstractArrowClassTick();
        if (!this.isInGround()) {
            this.spawnParticles(4);
        }
    }

    private void abstractArrowClassTick() {
        boolean physicsEnabled = !this.isNoPhysics();
        Vec3 movement = this.getDeltaMovement();
        BlockPos blockPos = this.blockPosition();
        BlockState blockState = this.level().getBlockState(blockPos);
        if (!blockState.isAir() && physicsEnabled && this.getBouncesRemaining() == 0) {
            VoxelShape shape = blockState.getCollisionShape(this.level(), blockPos);
            if (!shape.isEmpty()) {
                Vec3 position = this.position();

                for (AABB aabb : shape.toAabbs()) {
                    if (aabb.move(blockPos).contains(position)) {
                        this.setDeltaMovement(Vec3.ZERO);
                        this.setInGround(true);
                        break;
                    }
                }
            }
        }

        if (this.shakeTime > 0) {
            this.shakeTime--;
        }

        if (this.isInWaterOrRain()) {
            this.clearFire();
        }

        if (this.isInGround() && physicsEnabled) {
            if (!this.level().isClientSide()) {
                if (((AbstractArrowAccessor) this).disenchanted$getLastState() != blockState && ((AbstractArrowAccessor) this).disenchanted$shouldFall()) {
                    ((AbstractArrowAccessor) this).disenchanted$startFalling();
                } else {
                    this.tickDespawn();
                }
            }

            this.inGroundTime++;
            if (this.isAlive()) {
                this.applyEffectsFromBlocks();
            }

            if (!this.level().isClientSide()) {
                this.setSharedFlagOnFire(this.getRemainingFireTicks() > 0);
            }
        } else {
            this.inGroundTime = 0;
            Vec3 originalPosition = this.position();
            if (this.isInWater()) {
                ((AbstractArrowAccessor) this).disenchanted$setApplyInertia(this.getWaterInertia());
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
            if (!physicsEnabled) {
                yRot = (float)(Mth.atan2(-movement.x, -movement.z) * 180.0F / (float)Math.PI);
            } else {
                yRot = (float)(Mth.atan2(movement.x, movement.z) * 180.0F / (float)Math.PI);
            }

            float xRot = (float)(Mth.atan2(movement.y, movement.horizontalDistance()) * 180.0F / (float)Math.PI);
            this.setXRot(lerpRotation(this.getXRot(), xRot));
            this.setYRot(lerpRotation(this.getYRot(), yRot));
            this.checkLeftOwner();
            if (physicsEnabled) {
                BlockHitResult blockHitResult = this.level()
                        .clipIncludingBorder(new ClipContext(originalPosition, originalPosition.add(movement), ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, this));
                ((AbstractArrowAccessor) this).disenchanted$stepMoveAndHit(blockHitResult);
            } else {
                this.setPos(originalPosition.add(movement));
                this.applyEffectsFromBlocks();
            }

            if (!this.isInWater()) {
                ((AbstractArrowAccessor) this).disenchanted$setApplyInertia(this.getAirDrag());
            }

            if (physicsEnabled && !this.isInGround()) {
                this.applyGravity();
            }

            super.tick();
        }
    }

    public void spawnParticles(int amount) {
        for (int i = 0; i < amount; ++i) {
            this.level().addParticle(ParticleTypes.CRIT, this.getX(), this.getY(), this.getZ(), 0.05, 0.05, 0.05);
        }
    }
    public void spawnSplatParticles(int amount) {
        for (int i = 0; i < amount; ++i) {
            this.level().addParticle(ParticleTypes.ITEM_SLIME, this.getX(), this.getY(), this.getZ(), 0.05, 0.05, 0.05);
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

        Vec3 vec3 = this.getDeltaMovement();
        // bounces are initialised as 2
        if (this.getBouncesRemaining() == 0) {
            super.onHitBlock(hitResult);
            this.setBouncesRemaining(2);
        } else {
            setInGround(false);
            if (!this.level().isClientSide()) {
                if (direction == Direction.UP) {
                    this.setDeltaMovement(vec3.x * VELOCITY_MODIFIER, -vec3.y * VELOCITY_MODIFIER, vec3.z * VELOCITY_MODIFIER);
                    this.decrementBouncesRemaining();
                }
                if (direction == Direction.DOWN) {
                    this.setDeltaMovement(vec3.x * VELOCITY_MODIFIER, vec3.y * VELOCITY_MODIFIER * -1, vec3.z * VELOCITY_MODIFIER);
                    this.decrementBouncesRemaining();
                }
                if (direction == Direction.EAST) {
                    this.setDeltaMovement(-vec3.x * VELOCITY_MODIFIER, vec3.y * VELOCITY_MODIFIER, vec3.z * VELOCITY_MODIFIER);
                    this.decrementBouncesRemaining();
                }
                if (direction == Direction.WEST) {
                    this.setDeltaMovement(vec3.x * VELOCITY_MODIFIER * -1, vec3.y * VELOCITY_MODIFIER, vec3.z * VELOCITY_MODIFIER);
                    this.decrementBouncesRemaining();
                }
                if (direction == Direction.SOUTH) {
                    this.setDeltaMovement(vec3.x * VELOCITY_MODIFIER, vec3.y * VELOCITY_MODIFIER, -vec3.z * VELOCITY_MODIFIER);
                    this.decrementBouncesRemaining();
                }
                if (direction == Direction.NORTH) {
                    this.setDeltaMovement(vec3.x * VELOCITY_MODIFIER, vec3.y * VELOCITY_MODIFIER, vec3.z * VELOCITY_MODIFIER * -1);
                    this.decrementBouncesRemaining();
                }
            }
            this.playSound(SoundEvents.SLIME_SQUISH, 1.0F, (this.random.nextFloat() - this.random.nextFloat()) * 0.2F + 1.0F);
            this.spawnSplatParticles(20);
        }
    }
}
