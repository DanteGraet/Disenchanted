package net.midget807.disenchanted.entity;

import net.midget807.disenchanted.registry.DisenchantedEntities;
import net.midget807.disenchanted.registry.DisenchantedItems;
import net.midget807.disenchanted.registry.DisenchantedParticles;
import net.midget807.disenchanted.registry.DisenchantedSounds;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

public class EchoArrow extends AbstractArrow {
    public static final EntityDataAccessor<Integer> PULSES_REMAINING = SynchedEntityData.defineId(EchoArrow.class, EntityDataSerializers.INT);
    public static final int PULSE_INTERVAL = 60;
    public static final int PULSE_REVEAL_DURATION = 20;
    public static final int MAX_PULSES = 3;
    public static final int REVEAL_RADIUS = 16;

    public EchoArrow(EntityType<? extends AbstractArrow> type, Level level) {
        super(type, level);
    }

    public EchoArrow(Level level, double x, double y, double z, ItemStack pickupItemStack, @Nullable ItemStack firedFromWeapon) {
        super(DisenchantedEntities.ECHO_ARROW, x, y, z, level, pickupItemStack, firedFromWeapon);
    }

    public EchoArrow(Level level, LivingEntity mob, ItemStack pickupItemStack, @Nullable ItemStack firedFromWeapon) {
        super(DisenchantedEntities.ECHO_ARROW, mob, level, pickupItemStack, firedFromWeapon);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder entityData) {
        super.defineSynchedData(entityData);
        entityData.define(PULSES_REMAINING, MAX_PULSES);
    }

    public int getPulsesRemaining() {
        return this.entityData.get(PULSES_REMAINING);
    }
    public void setPulsesRemaining(int pulses) {
        this.entityData.set(PULSES_REMAINING, pulses);
    }
    public void decrementPulsesRemaining() {
        this.setPulsesRemaining(this.getPulsesRemaining() - 1);
    }

    @Override
    protected ItemStack getDefaultPickupItem() {
        return new ItemStack(DisenchantedItems.ECHO_ARROW);
    }

    @Override
    public void tick() {
        super.tick();
        if (this.isInGround() && this.isAlive()) {
            if (this.inGroundTime % PULSE_INTERVAL == 0 && this.inGroundTime > 0) {
                List<Entity> squareEntities = this.level().getEntities(this, this.getBoundingBox().inflate(REVEAL_RADIUS));
                List<LivingEntity> entities = new ArrayList<>();
                for (Entity entity : squareEntities) {
                    if (this.getOwner() != null && entity.equals(this.getOwner())) {
                        continue;
                    }
                    if (this.distanceToSqr(entity) <= REVEAL_RADIUS * REVEAL_RADIUS && entity instanceof LivingEntity livingEntity) {
                        entities.add(livingEntity);
                    }
                }
                this.playSound(DisenchantedSounds.SONAR_PULSE, 1.0F, 0.6F);
                this.level().addParticle(DisenchantedParticles.SONAR_PULSE, this.getX(), this.getY(), this.getZ(), 0, 0, 0);
                entities.forEach(entity -> entity.addEffect(new MobEffectInstance(MobEffects.GLOWING, PULSE_REVEAL_DURATION, 0, true, false, true)));
            }
            if (this.inGroundTime >= PULSE_INTERVAL * MAX_PULSES + PULSE_REVEAL_DURATION) {
                ItemStack itemStack = this.getDefaultPickupItem();
                ItemEntity itemEntity = new ItemEntity(this.level(), this.getX(), this.getY(), this.getZ(), itemStack);
                this.level().addFreshEntity(itemEntity);
                this.discard();
            }
        }
        if (!this.isInGround()) {
            spawnParticles(2);
        }
    }

    private void spawnParticles(int amount) {
        for (int i = 0; i < amount; ++i) {
            this.level().addParticle(ParticleTypes.SCULK_CHARGE_POP, this.getX(), this.getY(), this.getZ(), Mth.randomBetween(random, -0.5f, 0.5f) * 0.083333336f * 0.05, 0.05f, Mth.randomBetween(random, -0.5f, 0.5f) * 0.083333336f * 0.05);
        }
    }

    @Override
    protected boolean tryPickup(Player player) {
        if (this.getPulsesRemaining() > 0 && !player.isCreative()) {
            return false;
        }
        return super.tryPickup(player);
    }
}
