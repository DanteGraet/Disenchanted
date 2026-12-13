package net.midget807.disenchanted.item;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.fabricmc.fabric.api.event.player.AttackEntityCallback;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public class MaceCooldownEvents {
    private static final int COOLDOWN_TICKS = 20 * 60;   // 60 seconds

    private record PendingSmash(long tick, Item item) {
    }

    private static final Map<UUID, PendingSmash> pendingSmash = new HashMap<>();

    private static void startCooldownIfSmashed(ServerPlayer attacker) {
        PendingSmash pending = pendingSmash.remove(attacker.getUUID());

        if (pending != null
                && pending.tick() == attacker.level().getGameTime()
                && pending.item() == Items.MACE) {
            attacker.getCooldowns().addCooldown(new ItemStack(Items.MACE), COOLDOWN_TICKS);
        }
    }

    public static void register() {
        AttackEntityCallback.EVENT.register((player, world, hand, entity, hitResult) -> {
            ItemStack held = player.getItemInHand(hand);

            if (!(entity instanceof LivingEntity)) {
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
                pendingSmash.put(player.getUUID(), new PendingSmash(world.getGameTime(), held.getItem()));
            }
            return InteractionResult.PASS;
        });

        ServerLivingEntityEvents.AFTER_DAMAGE.register((entity, source, baseDamage, damageTaken, blocked) -> {
            if (source.getEntity() instanceof ServerPlayer attacker && !blocked && damageTaken > 0) {
                startCooldownIfSmashed(attacker);
            }
        });

        ServerLivingEntityEvents.AFTER_DEATH.register((entity, source) -> {
            if (source.getEntity() instanceof ServerPlayer attacker) {
                startCooldownIfSmashed(attacker);
            }
        });
    }
}
