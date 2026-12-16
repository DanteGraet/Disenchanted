/*
package net.midget807.disenchanted.component;

import com.google.common.base.Suppliers;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import net.midget807.disenchanted.registry.DisenchantedDataComponents;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.inventory.tooltip.TooltipComponent;
import net.minecraft.world.item.ItemInstance;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.component.ContainerComponent;
import net.minecraft.world.item.component.GrowableMutableContainer;
import org.apache.commons.lang3.math.Fraction;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;
import java.util.stream.Stream;

public class TripleShotContents implements ContainerComponent<TripleShotContents>, TooltipComponent {
    public static final TripleShotContents EMPTY = new TripleShotContents(List.of());
    public static final Codec<TripleShotContents> CODEC = ItemStackTemplate.CODEC.listOf().xmap(TripleShotContents::new, contents -> contents.items);
    public static final StreamCodec<RegistryFriendlyByteBuf, TripleShotContents> STREAM_CODEC = ItemStackTemplate.STREAM_CODEC
            .apply(ByteBufCodecs.list())
            .map(TripleShotContents::new, contents -> contents.items());
    private static final int NO_STACK_INDEX = -1;
    public static final int NO_SELECTED_ITEM_INDEX = -1;
    private final List<ItemStackTemplate> items;
    private final int selectedItem;
    private final Supplier<DataResult<Fraction>> weight;

    private TripleShotContents(List<ItemStackTemplate> items, int selectedItem) {
        this.items = items;
        this.selectedItem = selectedItem;
        this.weight = Suppliers.memoize(() -> computeContentWeight(this.items));
    }

    public TripleShotContents(List<ItemStackTemplate> items) {
        this(items, NO_SELECTED_ITEM_INDEX);
    }

    public static DataResult<Fraction> computeContentWeight(List<ItemStackTemplate> items) {
        try {
            Fraction weight = Fraction.ZERO;

            for (ItemInstance stack : items) {
                DataResult<Fraction> itemWeight = getWeight(stack);
                if (itemWeight.isError()) {
                    return itemWeight;
                }
                weight = weight.add(itemWeight.getOrThrow().multiplyBy(Fraction.getFraction(stack.count(), 1)));
            }
        } catch (ArithmeticException exception) {
            return DataResult.error(() -> "Excessive total triple shot weight");
        }
        return null;
    }

    private static DataResult<Fraction> getWeight(ItemInstance item) {
        TripleShotContents tripleShotContents = item.get(DisenchantedDataComponents.TRIPLE_SHOT_CONTENTS);

        return DataResult.success(Fraction.getFraction(1, item.getMaxStackSize()));
    }

    public static boolean canItemBeInBundle(ItemStack itemToAdd) {
        return !itemToAdd.isEmpty() && itemToAdd.getItem().canFitInsideContainerItems() && !itemToAdd.is(ItemTags.ARROWS);
    }

    public int getNumberOfItemsToShow() {
        return 3;
    }

    @Override
    public Stream<ItemStack> itemCopies() {
        return this.items.stream().map(ItemStackTemplate::create);
    }

    public List<ItemStackTemplate> items() {
        return this.items;
    }

    @Override
    public int size() {
        return this.items.size();
    }

    public DataResult<Fraction> weight() {
        return this.weight.get();
    }

    public boolean isEmpty() {
        return this.items.isEmpty();
    }

    public int getSelectedItemIndex() {
        return this.selectedItem;
    }

    public @Nullable ItemStackTemplate getSelectedItem() {
        return this.selectedItem == -1 ? null : this.items.get(this.selectedItem);
    }

    public TripleShotContents copyWithContents(final Stream<ItemStack> newContents) {
        TripleShotContents.Mutable builder = new TripleShotContents.Mutable();
        newContents.forEach(builder::tryInsert);
        return builder.toImmutable();
    }

    public TripleShotContents.Mutable asMutable() {
        DataResult<Fraction> currentWeight = this.weight.get();
        if (currentWeight.isError()) {
            return new TripleShotContents.Mutable();
        }

        List<ItemStack> itemsList = new ArrayList<>(this.items.size());

        for (ItemStackTemplate item : this.items) {
            itemsList.add(item.create());
        }

        return new TripleShotContents.Mutable(itemsList, currentWeight.getOrThrow(), this.selectedItem);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        } else {
            return obj instanceof TripleShotContents contents ? this.items.equals(contents.items) : false;
        }
    }

    @Override
    public int hashCode() {
        return this.items.hashCode();
    }

    @Override
    public String toString() {
        return "TripleShotContents" + this.items;
    }

    public static class Mutable extends GrowableMutableContainer<TripleShotContents> {
        private Fraction weight;
        private int selectedItem;
        private boolean needsFlattening;

        private Mutable(List<ItemStack> items, Fraction weight, int selectedItem) {
            super(items);
            this.weight = weight;
            this.selectedItem = selectedItem;
        }
        public Mutable() {
            this(new ArrayList<>(), Fraction.ZERO, NO_SELECTED_ITEM_INDEX);
        }
        public TripleShotContents.Mutable clearItems() {
            this.items.clear();
            this.weight = Fraction.ZERO;
            this.selectedItem = NO_SELECTED_ITEM_INDEX;
            return this;
        }

        private int findStackIndexWithinRange(ItemStack itemsToAdd, int minInclusive, int maxInclusive) {
            if (!itemsToAdd.isStackable()) {
                return NO_STACK_INDEX;
            }

            int startIndex = Math.max(minInclusive, 0);
            int endIndex = Math.min(maxInclusive, this.items.size());

            for (int i = startIndex; i < endIndex; i++) {
                if (ItemStack.isSameItemSameComponents(this.items.get(i), itemsToAdd)) {
                    return i;
                }
            }
            return NO_STACK_INDEX;
        }

        private int
    }
}
*/
