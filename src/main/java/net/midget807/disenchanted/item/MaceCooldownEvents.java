package net.midget807.disenchanted.item;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.fabricmc.fabric.api.event.player.AttackEntityCallback;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public class MaceCooldownEvents {
    private static final Map<UUID, Long> pendingSmash = new HashMap<>();

    public static void register() {
        AttackEntityCallback.EVENT.register((player, world, hand, entity, hitResult) -> {
            ItemStack held = player.getItemInHand(hand);

            if (!held.is(Items.MACE) || !(entity instanceof LivingEntity)) {
                return InteractionResult.PASS;
            }

            boolean wouldSmash = player.fallDistance > 1.5F && !player.isFallFlying();
            if (!wouldSmash) {
                return InteractionResult.PASS;
            }

            if (player.getCooldowns().isOnCooldown(held)) {
                return InteractionResult.FAIL;
            }

            if (player instanceof ServerPlayer) {
                pendingSmash.put(player.getUUID(), world.getGameTime());
            }
            return InteractionResult.PASS;
        });

        ServerLivingEntityEvents.AFTER_DAMAGE.register((entity, source, baseDamage, damageTaken, blocked) -> {
            if (source.getEntity() instanceof ServerPlayer attacker
                    && attacker.getMainHandItem().is(Items.MACE)
                    && !blocked
                    && damageTaken > 0) {

                Long when = pendingSmash.remove(attacker.getUUID());
                if (when != null && when == attacker.level().getGameTime()) {
                    attacker.getCooldowns().addCooldown(attacker.getMainHandItem(), 20 * 60);
                }
            }
        });
    }
}
