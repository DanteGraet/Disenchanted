package net.midget807.disenchanted.item;

import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundSetEntityMotionPacket;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TridentItem;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class ScyllaItem extends TridentItem {
    public ScyllaItem(Properties properties) {
        super(properties.stacksTo(1));
    }

    private final Map<UUID, Integer> abyssal_marks = new HashMap<>();
    private final Map<UUID, Long> marking_time = new HashMap<>();

    @Override
    public void hurtEnemy(ItemStack itemStack, LivingEntity mob, LivingEntity attacker) {
        super.hurtEnemy(itemStack, mob, attacker);

        mob.addEffect(
                new MobEffectInstance(
                        MobEffects.POISON,
                20*3,
                0,
                false,
                true,
                true
                )
        );

        UUID mob_id = mob.getUUID();
        long present_mark_time = mob.level().getGameTime();

        if (present_mark_time - marking_time.getOrDefault(mob_id, 0L) > 20*5) {
            abyssal_marks.put(mob_id, 0);
        }
        marking_time.put(mob_id, present_mark_time);

        int mark_count = abyssal_marks.getOrDefault(mob_id, 0) + 1;

        if (mark_count >= 5) {
            mark_count = 0;

            if (mob.level() instanceof ServerLevel serverLevel) {
                DamageSource source = attacker.createDamageSource();
                mob.setInvulnerableTime(0);
                mob.hurtServer(serverLevel, source, 6.5F);

                double dx = mob.getX() - attacker.getX();
                double dz = mob.getZ() - attacker.getZ();
                mob.knockback(0.4, dx, dz, source, 0.0F);
                if (mob instanceof ServerPlayer victim) {
                    victim.connection.send(new ClientboundSetEntityMotionPacket(victim));
                }

                mob.addEffect(
                        new MobEffectInstance(
                                MobEffects.GLOWING,
                                20*1,
                                0,
                                false,
                                true,
                                true
                        )
                );
                mob.level().playSound(
                        null,
                        mob.getX(),
                        mob.getY(),
                        mob.getZ(),
                        SoundEvents.ELDER_GUARDIAN_CURSE,
                        SoundSource.MASTER,
                        1.25F,
                        1.0F
                );

                serverLevel.sendParticles(
                        ParticleTypes.NAUTILUS,
                        mob.getX(),
                        mob.getY() + 1.0,
                        mob.getZ(),
                        25,
                        1.0,
                        0.5,
                        1.0,
                        0.03
                );

            }

        }

        abyssal_marks.put(mob_id, mark_count);


    }

    @Override
    public void inventoryTick(ItemStack itemStack, ServerLevel level, Entity owner, @Nullable EquipmentSlot slot) {
        super.inventoryTick(itemStack, level, owner, slot);

        if (owner instanceof LivingEntity ownerEntity && slot == EquipmentSlot.MAINHAND) {

            AABB area = ownerEntity.getBoundingBox().inflate(7.0);

            List<LivingEntity> targets = level.getEntitiesOfClass(LivingEntity.class, area, entity -> entity != ownerEntity && entity.isInWater());

            for (LivingEntity target : targets) {

                UUID id = target.getUUID();
                int marks = abyssal_marks.getOrDefault(id, 0);
                boolean recent = level.getGameTime() - marking_time.getOrDefault(id, 0L) <= 20*5;

                if (marks >= 1) {
                    target.addEffect(
                            new MobEffectInstance(
                                    MobEffects.WEAKNESS,
                                    20*5,
                                    0,
                                    false,
                                    true,
                                    true
                            )
                    );
                }
            }
        }

        Holder<Enchantment> riptide = level.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.RIPTIDE);

        if (itemStack.getEnchantments().getLevel(riptide) != 2) {
            itemStack.enchant(riptide, 2);
        }

        Component defaultName = itemStack.getItem().components().get(DataComponents.CUSTOM_NAME);

        if (defaultName != null && !defaultName.equals(itemStack.get(DataComponents.CUSTOM_NAME))) {
            itemStack.set(DataComponents.CUSTOM_NAME, defaultName);
        }

    }

    public static ItemAttributeModifiers addAttributes() {
        return ItemAttributeModifiers.builder()
                .add(Attributes.ATTACK_DAMAGE, new AttributeModifier(BASE_ATTACK_DAMAGE_ID, 5.5, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
                .add(Attributes.ATTACK_SPEED, new AttributeModifier(BASE_ATTACK_SPEED_ID, -2.0, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
                .add(Attributes.WATER_MOVEMENT_EFFICIENCY, new AttributeModifier(Identifier.fromNamespaceAndPath("disenchanted", "scylla_movement"),1.0,AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
                .add(Attributes.FALL_DAMAGE_MULTIPLIER, new AttributeModifier(Identifier.fromNamespaceAndPath("disenchanted", "scylla_fall_reduction"), -0.3, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
                .build();
    }
}
