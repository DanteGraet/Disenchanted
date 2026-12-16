package net.midget807.disenchanted.item;

import net.minecraft.client.resources.sounds.Sound;
import net.minecraft.client.resources.sounds.SoundEventRegistration;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.entity.LightningBolt;
import org.jspecify.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class SkyFractureItem extends Item {
    public SkyFractureItem(Properties properties) {
        super(properties.stacksTo(1));
    }

    private final Map<UUID, Integer> fracture_marks = new HashMap<>();
    private final Map<UUID, Long> marking_time = new HashMap<>();

    @Override
    public void hurtEnemy(ItemStack itemStack, LivingEntity mob, LivingEntity attacker) {
        super.hurtEnemy(itemStack, mob, attacker);

        if (mob instanceof ServerPlayer target_player) {

            if (target_player.isBlocking()) {
                target_player.stopUsingItem();

                target_player.getCooldowns().addCooldown(new ItemStack(Items.SHIELD), 20*8);

                double dx = attacker.getX() - target_player.getX();
                double dy = attacker.getY() - target_player.getY();
                DamageSource source = attacker.createDamageSource();
                target_player.knockback(0.7, dx, dy, source, 0.0F);

                target_player.addEffect(
                        new MobEffectInstance(
                                MobEffects.MINING_FATIGUE,
                                20*2,
                                0,
                                false,
                                true,
                                true
                        )
                );

                target_player.level().playSound(
                        null,
                        target_player.getX(),
                        target_player.getY(),
                        target_player.getZ(),
                        SoundEvents.IRON_GOLEM_REPAIR,
                        SoundSource.MASTER,
                        1.0F,
                        0.6F
                );
            }

        }

        if (attacker.fallDistance >= 10.0F && mob.level() instanceof ServerLevel serverLevel) {

            LightningBolt bolt = new LightningBolt(EntityTypes.LIGHTNING_BOLT, serverLevel);
            bolt.setPos(mob.getX(), mob.getY(), mob.getZ());
            bolt.setVisualOnly(true);
            serverLevel.addFreshEntity(bolt);
            serverLevel.addFreshEntity(bolt);
            DamageSource source = attacker.createDamageSource();
            mob.setInvulnerableTime(0);
            mob.hurtServer(serverLevel, source, 15.0F);
            mob.addEffect(
                    new MobEffectInstance(
                            MobEffects.SLOWNESS,
                            20*2,
                            5,
                            false,
                            true,
                            true
                    )
            );
            serverLevel.sendParticles(
                    ParticleTypes.ELECTRIC_SPARK,
                    mob.getX(),
                    mob.getY() + 1.5,
                    mob.getZ(),
                    25,
                    1.0,
                    0.5,
                    1.0,
                    0.03
            );
            attacker.addEffect(
                    new MobEffectInstance(
                            MobEffects.SLOW_FALLING,
                            20,
                            0,
                            false,
                            true,
                            true
                    )
            );
        }

    }

    @Override
    public void inventoryTick(ItemStack itemStack, ServerLevel level, Entity owner, @Nullable EquipmentSlot slot) {
        super.inventoryTick(itemStack, level, owner, slot);

        if (owner instanceof LivingEntity && (slot == EquipmentSlot.MAINHAND || slot == EquipmentSlot.OFFHAND)) {
            ((LivingEntity) owner).addEffect(
                    new MobEffectInstance(
                            MobEffects.SPEED,
                            20*5,
                            0,
                            false,
                            false,
                            true
                    )

            );
        }


        Holder<Enchantment> lunge = level.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.LUNGE);

        if (itemStack.getEnchantments().getLevel(lunge) != 3) {
            itemStack.enchant(lunge, 3);
        }

        Component defaultName = itemStack.getItem().components().get(DataComponents.CUSTOM_NAME);

        if (defaultName != null && !defaultName.equals(itemStack.get(DataComponents.CUSTOM_NAME))) {
            itemStack.set(DataComponents.CUSTOM_NAME, defaultName);
        }

    }

    public static ItemAttributeModifiers addAttributes() {
        return ItemAttributeModifiers.builder()
                .add(Attributes.ATTACK_DAMAGE, new AttributeModifier(BASE_ATTACK_DAMAGE_ID, 5.0, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
                .add(Attributes.ATTACK_SPEED, new AttributeModifier(BASE_ATTACK_SPEED_ID, -3.0, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
                .add(Attributes.FALL_DAMAGE_MULTIPLIER, new AttributeModifier(Identifier.fromNamespaceAndPath("disenchanted", "sky_fracture_fall_reduction"), -0.45, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
                .build();
    }
}
