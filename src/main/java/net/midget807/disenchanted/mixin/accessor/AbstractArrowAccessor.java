package net.midget807.disenchanted.mixin.accessor;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.projectile.ProjectileDeflection;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

@Mixin(AbstractArrow.class)
public interface AbstractArrowAccessor {
    @Accessor("lastState")
    BlockState disenchanted$getLastState();

    @Accessor("piercedAndKilledEntities")
    List<Entity> disenchanted$getPiercedAndKilledEntities();

    @Accessor("baseDamage")
    double disenchanted$getBaseDamage();

    @Invoker("applyInertia")
    void disenchanted$setApplyInertia(float value);

    @Invoker("addBubbleParticles")
    void disenchanted$addBubbleParticles(Vec3 originalPosition);

    @Invoker("hitTargetsOrDeflectSelf")
    ProjectileDeflection disenchanted$hitTargetsOrDeflectSelf(Collection<EntityHitResult> entityHitResults);

    @Invoker("stepMoveAndHit")
    void disenchanted$stepMoveAndHit(BlockHitResult blockHitResult);

    @Invoker("startFalling")
    void disenchanted$startFalling();

    @Invoker("shouldFall")
    boolean disenchanted$shouldFall();

}
