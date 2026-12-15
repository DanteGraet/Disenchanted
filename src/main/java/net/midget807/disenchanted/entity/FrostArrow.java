package net.midget807.disenchanted.entity;

import net.midget807.disenchanted.item.arrow.FrostArrowItem;
import net.midget807.disenchanted.registry.DisenchantedEntities;
import net.midget807.disenchanted.registry.DisenchantedItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LayeredCauldronBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;

public class FrostArrow extends AbstractArrow {
    public FrostArrow(EntityType<? extends AbstractArrow> type, Level level) {
        super(type, level);
    }

    public FrostArrow(Level level, double x, double y, double z, ItemStack pickupItemStack, @Nullable ItemStack firedFromWeapon) {
        super(DisenchantedEntities.FROST_ARROW, x, y, z, level, pickupItemStack, firedFromWeapon);
    }

    public FrostArrow(Level level, LivingEntity mob, ItemStack pickupItemStack, @Nullable ItemStack firedFromWeapon) {
        super(DisenchantedEntities.FROST_ARROW, mob, level, pickupItemStack, firedFromWeapon);
    }

    @Override
    public void tick() {
        super.tick();
        BlockPos pos = this.blockPosition();
        Vec3 movement = this.getDeltaMovement();
        Vec3 originalPosition = this.position();
        HitResult hitResult = this.pick(movement.length(), 0.0f, true);
        BlockState state = this.level().getBlockState(pos);
        freezeWater(pos, state);

        if (hitResult.getType() == HitResult.Type.BLOCK) {
            BlockHitResult blockHitResult = (BlockHitResult) hitResult;
            BlockPos hitPos = blockHitResult.getBlockPos();
            BlockState hitState = this.level().getBlockState(hitPos);
            freezeWater(pos, hitState);
        }

        if (!this.isInGround()) {
            spawnParticles(2);
        }
    }


    private void spawnParticles(int amount) {
        for (int i = 0; i < amount; ++i) {
            this.level().addParticle(ParticleTypes.SNOWFLAKE, this.getX(), this.getY(), this.getZ(), Mth.randomBetween(random, -0.5f, 0.5f) * 0.083333336f * 0.05, 0.05f, Mth.randomBetween(random, -0.5f, 0.5f) * 0.083333336f * 0.05);
        }
    }

    private void freezeWater(BlockPos pos, BlockState state) {
        if (state.is(Blocks.WATER) || state.is(Blocks.WATER_CAULDRON)) {
            if (state.is(Blocks.WATER)) {
                this.level().setBlock(pos, Blocks.ICE.defaultBlockState(), 2);
                this.level().updateNeighborsAt(pos, this.level().getBlockState(pos).getBlock());
            } else {
                int level = state.getValue(LayeredCauldronBlock.LEVEL);
                this.level().setBlock(pos, Blocks.POWDER_SNOW_CAULDRON.defaultBlockState().setValue(LayeredCauldronBlock.LEVEL, level), 2);
            }
        }
    }

    @Override
    protected ItemStack getDefaultPickupItem() {
        return new ItemStack(DisenchantedItems.FROST_ARROW);
    }

    @Override
    protected void onHitEntity(EntityHitResult hitResult) {
        super.onHitEntity(hitResult);
        Entity entity = hitResult.getEntity();
        if (entity instanceof LivingEntity mob) {
            mob.setTicksFrozen(FrostArrowItem.FREEZE_DURATION + mob.getTicksRequiredToFreeze() * 2);
        }
    }

}
