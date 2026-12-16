package net.midget807.disenchanted.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import net.midget807.disenchanted.util.DisenchantedTags;
import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.PlayerEnderChestContainer;
import net.minecraft.world.item.ItemStack;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ChestMenu.class)
public abstract class ChestMenuMixin extends AbstractContainerMenu {
    @Shadow
    @Final
    private Container container;

    public ChestMenuMixin(@Nullable MenuType<?> menuType, int containerId) {
        super(menuType, containerId);
    }

    @Inject(method = "quickMoveStack", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;copy()Lnet/minecraft/world/item/ItemStack;"), cancellable = true)
    public void disenchanted$preventEnderChesting(Player player, int slotIndex, CallbackInfoReturnable<ItemStack> cir, @Local(name = "clicked") ItemStack clicked) {
        if (clicked.is(DisenchantedTags.Items.NO_ENDERCHEST) && this.container instanceof PlayerEnderChestContainer) {
            cir.setReturnValue(ItemStack.EMPTY);
        }
    }
}
