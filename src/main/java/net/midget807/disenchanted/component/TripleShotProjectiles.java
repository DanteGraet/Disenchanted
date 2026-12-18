package net.midget807.disenchanted.component;

import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemProvider;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.ContainerComponent;
import net.minecraft.world.item.component.GrowableMutableContainer;
import net.minecraft.world.item.component.TooltipProvider;
import org.slf4j.Logger;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.stream.Stream;

public record TripleShotProjectiles(List<ItemStackTemplate> items) implements ContainerComponent<TripleShotProjectiles>, TooltipProvider {
    private static final Logger LOGGER = LogUtils.getLogger();
    private static final int MAX_SIZE = 1024;
    public static final TripleShotProjectiles EMPTY = new TripleShotProjectiles(List.of());
    public static final Codec<TripleShotProjectiles> CODEC = ItemStackTemplate.CODEC
            .sizeLimitedListOf(1024)
            .xmap(TripleShotProjectiles::new, projectiles -> projectiles.items);
    public static final StreamCodec<RegistryFriendlyByteBuf, TripleShotProjectiles> STREAM_CODEC = ItemStackTemplate.STREAM_CODEC
            .apply(ByteBufCodecs.list(1024))
            .map(TripleShotProjectiles::new, projectiles -> projectiles.items);

    public TripleShotProjectiles {
        if (items.size() > 1024) {
            throw new IllegalArgumentException("Got " + items.size() + " items, but maximum is 1024");
        }
    }

    public static TripleShotProjectiles of(List<ItemStackTemplate> items) {
        return new TripleShotProjectiles(items);
    }
    public static TripleShotProjectiles ofNonEmpty(List<ItemStack> items) {
        List<ItemStackTemplate> list = items.stream().filter(i -> !i.isEmpty()).map(ItemStackTemplate::fromStack).limit(1024L).toList();
        if (list.size() != items.size()) {
            LOGGER.warn("Tried to load invalid items as charged projectiles");
        }
        return new TripleShotProjectiles(list);
    }

    public boolean contains(Item item) {
        for (ItemStackTemplate projectile : this.items) {
            if (projectile.is(item)) {
                return true;
            }
        }

        return false;
    }

    public boolean contains(ItemStack stack) {
        for (ItemStackTemplate projectile : this.items) {
            if (ItemStack.isSameItemSameComponents(stack, projectile.create())) {
                return true;
            }
        }
        return false;
    }

    @Override
    public Stream<ItemStack> itemCopies() {
        return this.items.stream().map(ItemStackTemplate::create);
    }

    @Override
    public int size() {
        return this.items.size();
    }

    public boolean isEmpty() {
        return this.items.isEmpty();
    }

    @Override
    public TripleShotProjectiles copyWithContents(Stream<ItemStack> newContents) {
        return new TripleShotProjectiles(newContents.filter(s -> !s.isEmpty()).map(ItemStackTemplate::fromNonEmptyStack).toList());
    }

    @Override
    public TripleShotProjectiles.Mutable asMutable() {
        List<ItemStack> itemsList = new ArrayList<>(this.items.size());

        for (ItemStackTemplate item : this.items) {
            itemsList.add(item.create());
        }

        return new TripleShotProjectiles.Mutable(itemsList);
    }

    @Override
    public void addToTooltip(Item.TooltipContext context, Consumer<Component> consumer, TooltipFlag flag, DataComponentGetter components) {
        for (ItemStackTemplate item : this.items) {
            ItemStack projectile = item.create();
        }
    }

    public static class Mutable extends GrowableMutableContainer<TripleShotProjectiles> {

        public Mutable(List<ItemStack> items) {
            super(items);
        }

        @Override
        protected boolean addSlotWithItem(ItemProvider newItems) {
            return newItems.findNextNonEmpty() && super.addSlotWithItem(newItems);
        }

        @Override
        public boolean canInsertNewSlots() {
            return this.items.size() < 1024;
        }

        @Override
        public TripleShotProjectiles toImmutable() {
            List<ItemStackTemplate> nonEmptyItems = new ArrayList<>(this.items.size());

            for (ItemStack item : this.items) {
                if (!item.isEmpty()) {
                    nonEmptyItems.add(ItemStackTemplate.fromNonEmptyStack(item));
                }
            }

            return new TripleShotProjectiles(nonEmptyItems);
        }
    }
}
