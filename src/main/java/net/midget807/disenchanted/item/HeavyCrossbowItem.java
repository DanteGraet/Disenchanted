package net.midget807.disenchanted.item;

import com.mojang.serialization.DataResult;
import net.midget807.disenchanted.component.TripleShotContents;
import net.midget807.disenchanted.component.TripleShotTooltip;
import net.minecraft.core.component.DataComponents;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.ARGB;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.SlotAccess;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ClickAction;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.inventory.tooltip.TooltipComponent;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.ItemUtils;
import net.minecraft.world.item.component.ChargedProjectiles;
import net.minecraft.world.item.component.TooltipDisplay;
import org.apache.commons.lang3.math.Fraction;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Optional;

import static net.midget807.disenchanted.registry.DisenchantedDataComponents.TRIPLE_SHOT_CONTENTS;

public class HeavyCrossbowItem extends CrossbowItem {
    public HeavyCrossbowItem(Properties properties) {
        super(properties);
    }

    // Loading and Shooting Override


    // Bundling

    @Override
    public boolean overrideStackedOnOther(ItemStack self, Slot slot, ClickAction clickAction, Player player) {
        TripleShotContents initialContents = self.get(TRIPLE_SHOT_CONTENTS);
        if (initialContents == null) {
            return false;
        }

        ItemStack other = slot.getItem();
        TripleShotContents.Mutable contents = initialContents.asMutable();
        if (clickAction == ClickAction.PRIMARY && !other.isEmpty()) {
            if (contents.tryTransfer(slot, player) > 0) {
                playInsertSound(player);
            } else {
                playInsertFailSound(player);
            }

            self.set(TRIPLE_SHOT_CONTENTS, contents.toImmutable());
            this.broadcastChangesOnContainerMenu(player);
            return true;
        } else if (clickAction == ClickAction.SECONDARY && other.isEmpty()) {
            ItemStack itemStack = contents.removeOne();
            if (itemStack != null) {
                ItemStack remainder = slot.safeInsert(itemStack);
                if (remainder.getCount() > 0) {
                    contents.tryInsert(remainder);
                } else {
                    playRemoveOneSound(player);
                }
            }

            self.set(TRIPLE_SHOT_CONTENTS, contents.toImmutable());
            this.broadcastChangesOnContainerMenu(player);
            return true;
        } else {
            return false;
        }
    }

    @Override
    public boolean overrideOtherStackedOnMe(ItemStack self, ItemStack other, Slot slot, ClickAction clickAction, Player player, SlotAccess carriedItem) {
        if (clickAction == ClickAction.PRIMARY && other.isEmpty()) {
            toggleSelectedSelf(self, -1);
            return false;
        }

        TripleShotContents initialContents = self.get(TRIPLE_SHOT_CONTENTS);
        if (initialContents == null) {
            return false;
        }

        TripleShotContents.Mutable contents = initialContents.asMutable();
        if (clickAction == ClickAction.PRIMARY && !other.isEmpty()) {
            if (slot.allowModification(player) && contents.tryInsert(other) > 0) {
                playInsertSound(player);
            } else {
                playInsertFailSound(player);
            }

            self.set(TRIPLE_SHOT_CONTENTS, contents.toImmutable());
            this.broadcastChangesOnContainerMenu(player);
            return true;
        } else if (clickAction == ClickAction.SECONDARY && other.isEmpty()) {
            if (slot.allowModification(player)) {
                ItemStack removed = contents.removeOne();
                if (removed != null) {
                    playRemoveOneSound(player);
                    carriedItem.set(removed);
                }
            }

            self.set(TRIPLE_SHOT_CONTENTS, contents.toImmutable());
            this.broadcastChangesOnContainerMenu(player);
            return true;
        } else {
            toggleSelectedSelf(self, -1);
            return false;
        }
    }

    private void toggleSelectedSelf(ItemStack self, int i) {

    }

    private void broadcastChangesOnContainerMenu(Player player) {
        AbstractContainerMenu containerMenu = player.containerMenu;
        if (containerMenu != null) {
            containerMenu.slotsChanged(player.getInventory());
        }
    }

    private static void playRemoveOneSound(final Entity entity) {
        entity.playSound(SoundEvents.BUNDLE_REMOVE_ONE, 0.8F, 0.8F + entity.level().getRandom().nextFloat() * 0.4F);
    }

    private static void playInsertSound(final Entity entity) {
        entity.playSound(SoundEvents.BUNDLE_INSERT, 0.8F, 0.8F + entity.level().getRandom().nextFloat() * 0.4F);
    }

    private static void playInsertFailSound(final Entity entity) {
        entity.playSound(SoundEvents.BUNDLE_INSERT_FAIL, 1.0F, 1.0F);
    }

    @Override
    public void onDestroyed(ItemEntity entity) {
        TripleShotContents contents = entity.getItem().get(TRIPLE_SHOT_CONTENTS);
        if (contents != null) {
            entity.getItem().set(TRIPLE_SHOT_CONTENTS, TripleShotContents.EMPTY);
            ItemUtils.onContainerDestroyed(entity, contents.itemCopies());
        }
    }

    @Override
    public Optional<TooltipComponent> getTooltipImage(ItemStack crossbow) {
        TooltipDisplay display = crossbow.getOrDefault(DataComponents.TOOLTIP_DISPLAY, TooltipDisplay.DEFAULT);
        return !display.shows(TRIPLE_SHOT_CONTENTS)
                ? Optional.empty()
                : Optional.ofNullable(crossbow.get(TRIPLE_SHOT_CONTENTS)).map(TripleShotTooltip::new);
    }

    public static int getNumberOfItemsToShow(ItemStack stack) {
        TripleShotContents contents = stack.getOrDefault(TRIPLE_SHOT_CONTENTS, TripleShotContents.EMPTY);
        return contents.getNumberOfItemsToShow();
    }

    @Nullable
    public static ItemStackTemplate getSelectedItem(ItemStack stack) {
        return stack.getOrDefault(TRIPLE_SHOT_CONTENTS, TripleShotContents.EMPTY).getSelectedItem();
    }

    public static int getSelectedItemIndex(ItemStack stack) {
        return stack.getOrDefault(TRIPLE_SHOT_CONTENTS, TripleShotContents.EMPTY).getSelectedItemIndex();
    }

    public static void toggleSelectedItem(ItemStack stack, int selectedItem) {
        TripleShotContents initialContents = stack.get(TRIPLE_SHOT_CONTENTS);
        if (initialContents != null) {
            TripleShotContents.Mutable contents = initialContents.asMutable();
            contents.toggleSelectedItem(selectedItem);
            stack.set(TRIPLE_SHOT_CONTENTS, contents.toImmutable());
        }
    }

    @Override
    public boolean isBarVisible(ItemStack stack) {
        TripleShotContents contents = stack.getOrDefault(TRIPLE_SHOT_CONTENTS, TripleShotContents.EMPTY);
        return getWeightSafe(contents).compareTo(Fraction.ZERO) > 0;
    }

    @Override
    public int getBarColor(ItemStack stack) {
        return ARGB.colorFromFloat(1.0f, 0.44f, 0.53f, 1.0f);
    }

    @Override
    public int getBarWidth(ItemStack stack) {
        TripleShotContents contents = stack.getOrDefault(TRIPLE_SHOT_CONTENTS, TripleShotContents.EMPTY);
        return Math.min(1 + Mth.mulAndTruncate(getWeightSafe(contents), 12), 13);
    }

    public static Fraction getWeightSafe(TripleShotContents contents) {
        return switch (contents.weight()) {
            case DataResult.Success<Fraction> success -> (Fraction) success.value();
            case DataResult.Error<?> error -> Fraction.ONE;
            default -> throw new MatchException(null, null);
        };
    }

    public static float getFullnessDisplay(ItemStack itemStack) {
        TripleShotContents contents = itemStack.getOrDefault(TRIPLE_SHOT_CONTENTS, TripleShotContents.EMPTY);
        return getWeightSafe(contents).floatValue();
    }
}
