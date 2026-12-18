package net.midget807.disenchanted.item;

import net.midget807.disenchanted.registry.DisenchantedItems;
import net.midget807.disenchanted.registry.DisenchantedSounds;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.AABB;

public class InfernalShardItem extends Item {
    public InfernalShardItem(Properties properties) {
        super(properties.stacksTo(1));
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {


        Level level = context.getLevel();
        Player player = context.getPlayer();
        ItemStack itemStack = context.getItemInHand();
        BlockPos pos = context.getClickedPos();

        if (level.getBlockState(pos).is(Blocks.REINFORCED_DEEPSLATE)) {
            if (level instanceof ServerLevel serverLevel) {

                if (RitualManager.isClaimed(ShardType.INFERNAL.id())) {
                    if (player != null) {

                        Component message = Component.literal("The Draconic Flame continues, unwavering; its power has already manifested.").withColor(0xAA0000);

                        player.sendSystemMessage(message);

                        serverLevel.playSound(
                                    null,
                                    pos,
                                    SoundEvents.ALLAY_HURT,
                                    SoundSource.BLOCKS,
                                    0.4F,
                                    0.5F
                            );

                    }
                    return InteractionResult.FAIL;

                } else if (!RitualManager.isRitualTime()) {
                    if (player != null) {
                        player.sendSystemMessage(
                                Component.literal("Ancient spirits whisper... \"Is this guy seriously trying to start a ritual outside of 7-10pm? smh\"").withColor(0x808080));

                        serverLevel.playSound(
                                null,
                                pos,
                                DisenchantedSounds.CAT_LAUGH,
                                SoundSource.MASTER,
                                0.4F,
                                1F
                        );

                    }
                    return InteractionResult.FAIL;
                }

                RitualManager.start(serverLevel, pos, ShardType.INFERNAL,
                        player != null ? player.getName().getString() : "unknown");

                for (ServerPlayer p : serverLevel.getServer().getPlayerList().getPlayers()) {
                    p.level().playSound(
                            null,
                            p.blockPosition(),
                            SoundEvents.ENDER_DRAGON_GROWL,
                            SoundSource.MASTER,
                            1.0F,
                            0.8F
                    );
                    p.level().playSound(
                            null,
                            p.blockPosition(),
                            SoundEvents.END_PORTAL_SPAWN,
                            SoundSource.MASTER,
                            0.25F,
                            0.8F
                    );
                }
                serverLevel.sendParticles(
                        ParticleTypes.TRIAL_SPAWNER_DETECTED_PLAYER_OMINOUS,
                        pos.getX() + 0.5,
                        pos.getY() + 1.0,
                        pos.getZ() + 0.5,
                        50,
                        1.0,
                        0.5,
                        1.0,
                        0.03
                );

                if (player != null) {

                    Component message = Component.literal("The Draconic Flame rekindles...").withColor(0xAA0000);

                    for (ServerPlayer p : serverLevel.getServer().getPlayerList().getPlayers()) {
                        p.sendSystemMessage(message);
                    }

                    for (ServerPlayer nearby : serverLevel.getEntitiesOfClass(ServerPlayer.class,
                            new AABB(pos).inflate(15.0))) {
                        nearby.addEffect(
                                new MobEffectInstance(
                                        MobEffects.GLOWING,
                                        20*60*16,
                                        0,
                                        false,
                                        true,
                                        true
                                )
                        );
                        nearby.addEffect(
                                new MobEffectInstance(
                                        MobEffects.RESISTANCE,
                                        20*60*16,
                                        0,
                                        false,
                                        true,
                                        true
                                )
                        );
                    }
                }

                itemStack.shrink(1);
            }
            return InteractionResult.SUCCESS;
        }
        return InteractionResult.PASS;
    }


    public static void finishRitual(ServerLevel serverLevel, BlockPos pos) {

        ItemStack dropStack = new ItemStack(DisenchantedItems.DRACONIAN_EDGE);

        ItemEntity itemEntity = new ItemEntity(
                serverLevel,
                pos.getX() + 0.5,
                pos.getY() + 1.5,
                pos.getZ() + 0.5,
                dropStack
        );

        serverLevel.addFreshEntity(itemEntity);


        for (ServerPlayer p : serverLevel.getServer().getPlayerList().getPlayers()) {
            p.level().playSound(
                    null,
                    p.blockPosition(),
                    SoundEvents.END_PORTAL_SPAWN,
                    SoundSource.MASTER,
                    1.0F,
                    0.8F
            );
            p.level().playSound(
                    null,
                    p.blockPosition(),
                    SoundEvents.TOTEM_USE,
                    SoundSource.MASTER,
                    1.0F,
                    0.5F
            );
        }

        serverLevel.sendParticles(
                ParticleTypes.SOUL,
                pos.getX() + 0.5,
                pos.getY() + 3.0,
                pos.getZ() + 0.5,
                40,
                0.5,
                1,
                0.5,
                0.03
        );

        serverLevel.sendParticles(
                ParticleTypes.SOUL_FIRE_FLAME,
                pos.getX() + 0.5,
                pos.getY() + 3.0,
                pos.getZ() + 0.5,
                50,
                0.5,
                1,
                0.5,
                0.03
        );

        serverLevel.sendParticles(
                ParticleTypes.ENCHANT,
                pos.getX() + 0.5,
                pos.getY() + 3.0,
                pos.getZ() + 0.5,
                75,
                3,
                1,
                3,
                0.07
        );

    }
}
