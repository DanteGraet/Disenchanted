package net.midget807.disenchanted.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.midget807.disenchanted.util.DisenchantedTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

//WARNING: THIS IMPLEMENTATION SUCKS!!!

@Mixin(Item.class)
public abstract class ItemMixin {

    @ModifyReturnValue(method = "isFoil", at = @At("RETURN"))
    private boolean disenchanted$applyGlintless(boolean original) {
        ItemStack itemStack = new ItemStack(((Item)((Object) this)));
        if (itemStack.is(DisenchantedTags.Items.GLINTLESS)) {
            return false;
        }
        return original;
    }

}
