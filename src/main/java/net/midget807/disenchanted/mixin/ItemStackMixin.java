package net.midget807.disenchanted.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.fabricmc.fabric.api.item.v1.FabricItemStack;
import net.midget807.disenchanted.registry.DisenchantedDataComponents;
import net.midget807.disenchanted.util.DisenchantedTags;
import net.minecraft.core.component.DataComponentHolder;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.item.component.TooltipProvider;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.function.Consumer;

@Mixin(ItemStack.class)
public abstract class ItemStackMixin implements DataComponentHolder, ItemInstance, FabricItemStack {

    @Shadow
    public abstract <T extends TooltipProvider> void addToTooltip(DataComponentType<T> type, Item.TooltipContext context, TooltipDisplay display, Consumer<Component> consumer, TooltipFlag flag);

    @Shadow
    public abstract <T> void addToTooltip(DataComponentType<T> type, TooltipProvider.Getter<T> tooltipGetter, Item.TooltipContext context, TooltipDisplay display, Consumer<Component> consumer, TooltipFlag flag);

    @Inject(method = "addDetailsToTooltip", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/Item;appendHoverText(Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/item/Item$TooltipContext;Lnet/minecraft/world/item/component/TooltipDisplay;Ljava/util/function/Consumer;Lnet/minecraft/world/item/TooltipFlag;)V"))
    private void disenchanted$addExpandableTooltipComponent(Item.TooltipContext context, TooltipDisplay display, @Nullable Player player, TooltipFlag tooltipFlag, Consumer<Component> builder, CallbackInfo ci) {
        this.addToTooltip(DisenchantedDataComponents.EXPANDABLE_TOOLTIP, context, display, builder, tooltipFlag);
    }

    @Inject(method = "addDetailsToTooltip", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;addAttributeTooltips(Ljava/util/function/Consumer;Lnet/minecraft/world/item/component/TooltipDisplay;Lnet/minecraft/world/entity/player/Player;)V", shift = At.Shift.AFTER))
    private void disenchanted$addExtraBypassedAttributes(Item.TooltipContext context, TooltipDisplay display, @Nullable Player player, TooltipFlag tooltipFlag, Consumer<Component> builder, CallbackInfo ci) {
        this.addToTooltip(DisenchantedDataComponents.BYPASSED_ATTRIBUTE_TOOLTIP, context, display, builder, tooltipFlag);
    }

    @Inject(method = "addDetailsToTooltip", at = @At(value = "HEAD"))
    private void disenchanted$addSubnameTooltip(Item.TooltipContext context, TooltipDisplay display, @Nullable Player player, TooltipFlag tooltipFlag, Consumer<Component> builder, CallbackInfo ci) {
        this.addToTooltip(DisenchantedDataComponents.SUBNAME_TOOLTIP, context, display, builder, tooltipFlag);
    }

    @Inject(method = "getRarity", at = @At("HEAD"), cancellable = true)
    private void alwaysReturnBaseRarity(CallbackInfoReturnable<Rarity> cir) {
        Rarity baseRarity = this.getOrDefault(DataComponents.RARITY, Rarity.COMMON);
        cir.setReturnValue(baseRarity);
    }

    @ModifyReturnValue(method = "hasFoil", at = @At("RETURN"))
    private boolean disenchanted$applyGlintless(boolean original) {
        if (this.is(DisenchantedTags.Items.GLINTLESS)) {
            return false;
        }
        return original;
    }
}
