package net.midget807.disenchanted.mixin.accessor;

import net.minecraft.world.entity.projectile.Projectile;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(Projectile.class)
public interface ProjectileAccessor {
    @Accessor("hasBeenShot")
    boolean disenchanted$getHasBeenShot();

    @Accessor("hasBeenShot")
    void disenchanted$setHasBeenShot(boolean value);

    @Accessor("leftOwnerChecked")
    boolean disenchanted$getLeftOwnerChecked();

    @Accessor("leftOwnerChecked")
    void disenchanted$setLeftOwnerChecked(boolean value);
}
