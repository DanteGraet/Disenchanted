package net.midget807.disenchanted.entity;

import net.midget807.disenchanted.item.arrow.MagicArrowItem;
import net.midget807.disenchanted.mixin.accessor.AbstractArrowAccessor;
import net.midget807.disenchanted.registry.DisenchantedEntities;
import net.midget807.disenchanted.registry.DisenchantedItems;
import net.minecraft.advancements.triggers.CriteriaTriggers;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.protocol.game.ClientboundGameEventPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.EntityTypeTags;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import org.jspecify.annotations.Nullable;

import java.util.List;

public class MagicArrow extends NoClipArrow {

    public MagicArrow(EntityType<? extends MagicArrow> type, Level level) {
        super(type, level);
        noPhysics = true;
        setNoGravity(true);
    }

    public MagicArrow(Level level, double x, double y, double z, ItemStack pickupItemStack, @Nullable ItemStack firedFromWeapon) {
        super(DisenchantedEntities.MAGIC_ARROW, x, y, z, level, pickupItemStack, firedFromWeapon);
        noPhysics = true;
        setNoGravity(true);

    }

    public MagicArrow(Level level, LivingEntity mob, ItemStack pickupItemStack, @Nullable ItemStack firedFromWeapon) {
        super(DisenchantedEntities.MAGIC_ARROW, mob, level, pickupItemStack, firedFromWeapon);
        noPhysics = true;
        setNoGravity(true);
        this.setRot(mob.yHeadRot, mob.getXRot());
    }

    @Override
    public ItemStack getDefaultPickupItem() {
        return new ItemStack(DisenchantedItems.MAGIC_ARROW);
    }

    @Override
    public void tick() {
        super.tick();
        if (this.tickCount >= MagicArrowItem.FLIGHT_DURATION) {
            this.destroy();
        }
        if (this.level().isClientSide()) {
            // client shit
            this.spawnParticles(4);
        }
    }

    private void spawnDiscardParticles(int amount) {
        for (int i = 0; i < amount; ++i) {
            this.level().addParticle(ParticleTypes.GLOW, this.getX(), this.getY(), this.getZ(), 0.1, 0.05, 0.1);
        }
    }


    private void spawnParticles(int amount) {
        for (int i = 0; i < amount; ++i) {
            this.level().addParticle(ParticleTypes.GLOW, this.getX(), this.getY(), this.getZ(), Mth.randomBetween(random, -0.5f, 0.5f) * 0.083333336f * 0.05, 0.05f, Mth.randomBetween(random, -0.5f, 0.5f) * 0.083333336f * 0.05);
        }
    }

    private void destroy() {
        if (this.level().isClientSide()) {
            this.spawnDiscardParticles(15);
        }
        this.discard();
        this.level().gameEvent(GameEvent.ENTITY_DAMAGE, this.position(), GameEvent.Context.of(this));
    }

    @Override
    public boolean isNoPhysics() {
        return true;
    }

    @Override
    public boolean isNoGravity() {
        return true;
    }

    @Override
    protected void onHitEntity(EntityHitResult hitResult) {
        Entity entity = hitResult.getEntity();
        float pow = (float) this.getDeltaMovement().length();
        double arrowDamage = this.getWeaponItem() != null && this.getWeaponItem().is(DisenchantedItems.LONGBOW) ? 4.0f : ((AbstractArrowAccessor) this).disenchanted$getBaseDamage();
        Entity currentOwner = this.getOwner();
        DamageSource damageSource = this.damageSources().arrow(this, currentOwner != null ? currentOwner : this);
        if (this.getWeaponItem() != null && this.level() instanceof ServerLevel serverLevel) {
            arrowDamage = EnchantmentHelper.modifyDamage(serverLevel, this.getWeaponItem(), entity, damageSource, (float)arrowDamage);
        }
        int damage = Mth.ceil(Mth.clamp(pow * arrowDamage, 0.0, 2.147483647E9));

        if (this.isCritArrow()) {
            long dmgIncrease = this.random.nextInt(damage / 2 + 2);
            damage = (int)Math.min(dmgIncrease + damage, 2147483647L);
        }

        if (currentOwner instanceof LivingEntity livingOwner) {
            livingOwner.setLastHurtMob(entity);
        }

        if (this.isOnFire()) {
            this.clearFire();
        }

        if (entity.hurtOrSimulate(damageSource, damage)) {
            if (entity instanceof LivingEntity mob) {
                if (!this.level().isClientSide()) {
                    mob.setArrowCount(mob.getArrowCount() + 1);
                }

                this.doKnockback(mob, damageSource);
                if (this.level() instanceof ServerLevel serverLevel) {
                    EnchantmentHelper.doPostAttackEffectsWithItemSource(serverLevel, mob, damageSource, this.getWeaponItem());
                }

                this.doPostHurtEffects(mob);
                if (mob instanceof Player && currentOwner instanceof ServerPlayer ownerPlayer && !this.isSilent() && mob != ownerPlayer) {
                    ownerPlayer.connection.send(new ClientboundGameEventPacket(ClientboundGameEventPacket.PLAY_ARROW_HIT_SOUND, 0.0F));
                }

                if (!this.level().isClientSide() && currentOwner instanceof ServerPlayer player) {
                    if (((AbstractArrowAccessor) this).disenchanted$getPiercedAndKilledEntities() != null) {
                        CriteriaTriggers.KILLED_BY_ARROW.trigger(player, ((AbstractArrowAccessor) this).disenchanted$getPiercedAndKilledEntities(), this.getWeaponItem());
                    } else if (!entity.isAlive()) {
                        CriteriaTriggers.KILLED_BY_ARROW.trigger(player, List.of(entity), this.getWeaponItem());
                    }
                }
            }
        }
    }

    @Override
    protected void onHit(HitResult hitResult) {
        HitResult.Type type = hitResult.getType();
        if (type == HitResult.Type.ENTITY) {
            EntityHitResult entityHitResult = (EntityHitResult)hitResult;
            Entity entityHit = entityHitResult.getEntity();
            if (entityHit.is(EntityTypeTags.REDIRECTABLE_PROJECTILE) && entityHit instanceof Projectile projectile) {
                this.onRedirectProjectile(projectile);
            }

            this.onHitEntity(entityHitResult);
        }
    }


    @Override
    protected void onHitBlock(BlockHitResult hitResult) {
        return;
    }

    @Override
    public boolean fireImmune() {
        return true;
    }

    @Override
    protected SoundEvent getDefaultHitGroundSoundEvent() {
        return SoundEvents.GLOW_SQUID_AMBIENT;
    }

    @Override
    protected boolean tryPickup(Player player) {
        return false;
    }
}
