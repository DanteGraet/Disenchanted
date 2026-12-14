package net.midget807.disenchanted.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.midget807.disenchanted.registry.DisenchantedItems;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.jspecify.annotations.Nullable;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(AbstractArrow.class)
public abstract class AbstractArrowMixin extends Projectile {
    @Shadow
    @Nullable
    public abstract ItemStack getWeaponItem();

    /**
     * Access widened by fabric-transitive-access-wideners-v1 to accessible
     *
     * @param type
     * @param level
     */
    public AbstractArrowMixin(EntityType<? extends Projectile> type, Level level) {
        super(type, level);
    }

    @ModifyExpressionValue(method = "onHitEntity", at = @At(value = "FIELD", target = "Lnet/minecraft/world/entity/projectile/arrow/AbstractArrow;baseDamage:D", opcode = Opcodes.GETFIELD))
    private double disenchanted$extraDamageForLongbow(double original) {
        if (this.getWeaponItem() != null && this.getWeaponItem().is(DisenchantedItems.LONGBOW)) {
            return 4.0;
        }
        return original;
    }
}
