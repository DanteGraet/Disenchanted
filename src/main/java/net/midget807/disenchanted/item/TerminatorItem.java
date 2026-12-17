package net.midget807.disenchanted.item;

import net.midget807.disenchanted.registry.DisenchantedSounds;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class TerminatorItem extends BowItem {
    public TerminatorItem(Properties properties) {
        super(properties);
    }

    @Override
    public boolean releaseUsing(ItemStack itemStack, Level level, LivingEntity entity, int remainingTime) {
        level.playSound(null, entity.getX(), entity.getY(), entity.getZ(), DisenchantedSounds.HAHA, SoundSource.PLAYERS, 1.0f, 1.0f);
        return true;
    }
}
