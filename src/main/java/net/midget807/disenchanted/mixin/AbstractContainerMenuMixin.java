package net.midget807.disenchanted.mixin;

import net.midget807.disenchanted.item.HeavyCrossbowItem;
import net.midget807.disenchanted.util.injector.TripleShotMenuInjector;
import net.minecraft.core.NonNullList;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(AbstractContainerMenu.class)
public abstract class AbstractContainerMenuMixin implements TripleShotMenuInjector {

    @Shadow
    @Final
    public NonNullList<Slot> slots;

    @Override
    public void disenchanted$setSelectedTripleShotItem(int slotIndex, int selectedItemIndex) {
        if (slotIndex >= 0 && slotIndex < this.slots.size()) {
            ItemStack itemStack = this.slots.get(slotIndex).getItem();
            HeavyCrossbowItem.toggleSelectedItem(itemStack, selectedItemIndex);
        }
    }
}
