package net.midget807.disenchanted.item;

import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class DraconianEdgeItem extends Item {
    public DraconianEdgeItem(Properties properties) {
        super(properties.stacksTo(1));
    }

    private static final double SHATTERCRY_RADIUS = 7.0;

    private static void drawCircle(ServerLevel level, ParticleOptions particle,
                                   double cx, double cy, double cz, double radius, int points) {
        for (int i = 0; i < points; i++) {
            double angle = 2 * Math.PI * i / points;
            double x = cx + Math.cos(angle) * radius;
            double z = cz + Math.sin(angle) * radius;

            level.sendParticles(particle, x, cy, z, 3, 0, 0, 0, 0);
        }
    }

    private static void spawnRing(ServerLevel level, ParticleOptions particle,
                                  double cx, double cy, double cz, int points, double speed) {
        for (int i = 0; i < points; i++) {
            double angle = 2 * Math.PI * i / points;
            double dx = Math.cos(angle);
            double dz = Math.sin(angle);

            level.sendParticles(particle, cx, cy, cz, 0, dx, 0, dz, speed);
        }
    }

    @Override
    public void hurtEnemy(ItemStack itemStack, LivingEntity mob, LivingEntity attacker) {
        super.hurtEnemy(itemStack, mob, attacker);

        MobEffectInstance existingEffect = mob.getEffect(MobEffects.FIRE_RESISTANCE);

        if (existingEffect != null && !existingEffect.isInfiniteDuration()) {
            int newEffectDuration = existingEffect.getDuration() - Mth.floor(20 * 60);

            mob.removeEffect(MobEffects.FIRE_RESISTANCE);

            if (newEffectDuration > 0) {
                mob.addEffect(
                        new MobEffectInstance(
                                MobEffects.FIRE_RESISTANCE,
                                newEffectDuration,
                                existingEffect.getAmplifier(),
                                existingEffect.isAmbient(),
                                existingEffect.isVisible(),
                                existingEffect.showIcon()
                        )
                );
            }
        }
    }

    private final Map<UUID, Long> last_Triggered = new HashMap<>();

    @Override
    public void inventoryTick(ItemStack itemStack, ServerLevel level, Entity owner, @Nullable EquipmentSlot slot) {
        super.inventoryTick(itemStack, level, owner, slot);

        if (owner instanceof LivingEntity ownerEntity && slot == EquipmentSlot.MAINHAND) {

            ((LivingEntity) owner).addEffect(
                    new MobEffectInstance(
                            MobEffects.FIRE_RESISTANCE,
                            20*3,
                            0,
                            false,
                            false,
                            true
                    )
            );

            long trigger = level.getGameTime();
            long last_trigger = last_Triggered.getOrDefault(owner.getUUID(), -1L);
            boolean ability_ready = last_trigger == -1L || trigger - last_trigger >= 20 * 150;

            if (((LivingEntity) owner).getHealth() < 6 && ability_ready) {
                ((LivingEntity) owner).addEffect(
                        new MobEffectInstance(
                                MobEffects.RESISTANCE,
                                20 * 5,
                                2,
                                false,
                                true,
                                true
                        )
                );
                last_Triggered.put(owner.getUUID(), trigger);
                owner.level().playSound(
                        null,
                        owner.getX(),
                        owner.getY(),
                        owner.getZ(),
                        SoundEvents.TRIAL_SPAWNER_OMINOUS_ACTIVATE,
                        SoundSource.MASTER,
                        1.3F,
                        1.0F
                );
            }
        }

        if (owner instanceof ServerPlayer && slot == EquipmentSlot.MAINHAND && charge.containsKey(owner.getUUID())) {

            long elapsed = level.getGameTime() - charge.get(owner.getUUID());

            if (!owner.isShiftKeyDown() || elapsed > 60) {
                charge.remove(owner.getUUID());
            } else {
                ((ServerPlayer) owner).addEffect(
                        new MobEffectInstance(
                                MobEffects.WEAKNESS,
                                20*2,
                                5,
                                false,
                                true,
                                true
                        )
                );
                ((ServerPlayer) owner).addEffect(
                        new MobEffectInstance(
                                MobEffects.SLOWNESS,
                                20*2,
                                5,
                                false,
                                true,
                                true
                        )
                );
                int count = 2 + (int) (elapsed/10);
                level.sendParticles(
                        ParticleTypes.FLAME,
                        owner.getX(),
                        owner.getY() + 1.0,
                        owner.getZ(),
                        count, 0.2, 0.7, 0.2, 0.03
                );
                level.sendParticles(
                        ParticleTypes.CRIT,
                        owner.getX(),
                        owner.getY() + 1.0,
                        owner.getZ(),
                        count, 0.4, 0,0.7, 0.04
                );

                if (level.getGameTime() % 4 == 0) {
                    drawCircle(level, ParticleTypes.FLAME,
                            owner.getX(), owner.getY() + 0.1, owner.getZ(),
                            SHATTERCRY_RADIUS, 48);
                }

                if (elapsed == 1) {
                    owner.level().playSound(
                            null,
                            owner.getX(),
                            owner.getY(),
                            owner.getZ(),
                            SoundEvents.BLAZE_SHOOT,
                            SoundSource.MASTER,
                            1.2F,
                            1.0F
                    );
                }
                if (elapsed == 30) {
                    owner.level().playSound(
                            null,
                            owner.getX(),
                            owner.getY(),
                            owner.getZ(),
                            SoundEvents.IRON_GOLEM_REPAIR,
                            SoundSource.MASTER,
                            1.2F,
                            0.8F
                    );
                }

                if (elapsed >= 40) {
                    ((ServerPlayer) owner).removeEffect(
                            MobEffects.WEAKNESS
                    );
                    ((ServerPlayer) owner).removeEffect(
                            MobEffects.SLOWNESS
                    );

                    charge.remove(owner.getUUID());
                    shockwave(level, (Player) owner, itemStack);
                }
            }
        }
        Holder<Enchantment> fire_aspect = level.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.FIRE_ASPECT);

        if (itemStack.getEnchantments().getLevel(fire_aspect) != 2) {
            itemStack.enchant(fire_aspect, 2);
        }

        Component defaultName = itemStack.getItem().components().get(DataComponents.CUSTOM_NAME);

        if (defaultName != null && !defaultName.equals(itemStack.get(DataComponents.CUSTOM_NAME))) {
            itemStack.set(DataComponents.CUSTOM_NAME, defaultName);
        }
    }

    private void shockwave(ServerLevel serverLevel, Player player, ItemStack stack){
        AABB area = player.getBoundingBox().inflate(SHATTERCRY_RADIUS);
        List<LivingEntity> targets = serverLevel.getEntitiesOfClass(
                LivingEntity.class,
                area,
                e -> e != player && e.distanceTo(player) <= SHATTERCRY_RADIUS
        );

        double cx = player.getX();
        double cy = player.getY();
        double cz = player.getZ();

        spawnRing(serverLevel, ParticleTypes.FLAME, cx, cy, cz, 120, 1.25);

        DamageSource source = player.createDamageSource();

        for (LivingEntity target : targets) {
            target.damageCooldownTime = 0;
            target.hurtServer(serverLevel, source, 25.0F);

            target.addEffect(
                    new MobEffectInstance(
                            MobEffects.WEAKNESS,
                            20*10,
                            0,
                            false,
                            true,
                            true
                    )
            );
            target.addEffect(
                    new MobEffectInstance(
                            MobEffects.SLOWNESS,
                            20*2,
                            5,
                            false,
                            true,
                            true
                    )
            );
            target.addEffect(
                    new MobEffectInstance(
                            MobEffects.GLOWING,
                            20,
                            0,
                            false,
                            true,
                            true
                    )
            );

            target.igniteForTicks(80);

            double dx = player.getX() - target.getX();
            double dz = player.getZ() - target.getZ();
            target.knockback(1.5, dx, dz, source, 0.0F);
        }

        serverLevel.playSound(
                null,
                player.getX(),
                player.getY(),
                player.getZ(),
                SoundEvents.ENDER_DRAGON_GROWL,
                SoundSource.MASTER,
                1.0F,
                1.0F
        );

        player.getCooldowns().addCooldown(stack, 20 * 90);
    }

    private  final Map<UUID, Long> charge = new HashMap<>();

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        if (!player.isShiftKeyDown() || hand != InteractionHand.MAIN_HAND) {
            return InteractionResult.PASS;
        }

        if (level instanceof ServerLevel serverLevel && !charge.containsKey(player.getUUID())) {
            charge.put(player.getUUID(), serverLevel.getGameTime());
        }

        return InteractionResult.SUCCESS;
    }



    public static ItemAttributeModifiers addAttributes() {
        return ItemAttributeModifiers.builder()
                .add(Attributes.ATTACK_DAMAGE, new AttributeModifier(BASE_ATTACK_DAMAGE_ID, 8.0, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
                .add(Attributes.ATTACK_SPEED, new AttributeModifier(BASE_ATTACK_SPEED_ID, -2.4, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
                .build();
    }
}

