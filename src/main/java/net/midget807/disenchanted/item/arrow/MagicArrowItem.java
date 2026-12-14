package net.midget807.disenchanted.item.arrow;

import net.midget807.disenchanted.component.ExpandableTooltip;
import net.midget807.disenchanted.entity.MagicArrow;
import net.midget807.disenchanted.registry.DisenchantedDataComponents;
import net.minecraft.core.Direction;
import net.minecraft.core.Position;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.TextColor;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.item.ArrowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.level.Level;
import org.jspecify.annotations.Nullable;

import java.util.List;
import java.util.function.Consumer;

public class MagicArrowItem extends ArrowItem {
    public static final int FLIGHT_DURATION = 40;

    public MagicArrowItem(Properties properties) {
        properties.component(DisenchantedDataComponents.EXPANDABLE_TOOLTIP, ExpandableTooltip.create(List.of(
                Component.translatable("item.disenchanted.magic_arrow.desc").withColor(TextColor.GRAY)
        )));
        super(properties);
    }

    @Override
    public AbstractArrow createArrow(Level level, ItemStack itemStack, LivingEntity owner, @Nullable ItemStack firedFromWeapon) {
        MagicArrow magicArrow = new MagicArrow(level, owner, itemStack.copyWithCount(1), firedFromWeapon);
        magicArrow.setXRot(owner.getXRot());
        magicArrow.setYRot(owner.getYRot());
        return magicArrow;
    }

    @Override
    public Projectile asProjectile(Level level, Position position, ItemStack itemStack, Direction direction) {
        MagicArrow arrow = new MagicArrow(level, position.x(), position.y(), position.z(), itemStack.copyWithCount(1), null);
        arrow.pickup = AbstractArrow.Pickup.DISALLOWED;
        return arrow;
    }

    @Override
    public ItemStack getDefaultInstance() {
        ItemStack itemStack = super.getDefaultInstance();
        itemStack.set(DisenchantedDataComponents.ARROW_INT_DATA, FLIGHT_DURATION);
        return itemStack;
    }
}
