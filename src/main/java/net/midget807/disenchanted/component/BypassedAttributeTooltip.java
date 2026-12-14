package net.midget807.disenchanted.component;

import com.mojang.blaze3d.platform.InputConstants;
import com.mojang.serialization.Codec;
import net.midget807.disenchanted.util.DisenchantedTextUtil;
import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.ComponentSerialization;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.TextColor;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.util.Util;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.ItemLore;
import net.minecraft.world.item.component.TooltipProvider;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public record BypassedAttributeTooltip(List<Component> lines, List<MutableComponent> styledLines) implements TooltipProvider {
    public static final ItemLore EMPTY = new ItemLore(List.of());
    public static final int MAX_LINES = 256;
    public static final Codec<BypassedAttributeTooltip> CODEC = ComponentSerialization.CODEC.sizeLimitedListOf(MAX_LINES).xmap(BypassedAttributeTooltip::new, BypassedAttributeTooltip::lines);
    public static final StreamCodec<RegistryFriendlyByteBuf, BypassedAttributeTooltip> STREAM_CODEC = ComponentSerialization.STREAM_CODEC
            .apply(ByteBufCodecs.list(MAX_LINES))
            .map(BypassedAttributeTooltip::new, BypassedAttributeTooltip::lines);
    public static final BypassedAttributeTooltip DEFAULT = new BypassedAttributeTooltip(List.of(Component.empty()), List.of(Component.empty()));

    private BypassedAttributeTooltip(final List<Component> lines) {
        List<MutableComponent> mutableComponents = new ArrayList<>();
        lines.forEach(line -> mutableComponents.add(line.copy().setStyle(line.getStyle())));
        this(lines, mutableComponents);
    }

    /** Creates an {@link BypassedAttributeTooltip} from a {@link List} of {@link MutableComponent}s. The {@link Component}s are
     * automatically appended into one {@link MutableComponent}. Each {@link Component} with a different {@link Style}
     * must be its own element in the {@link List}. <br>
     * To add line breaks, use {@code \\n}.
     * */
    public static BypassedAttributeTooltip create(final List<MutableComponent> lines) {
        List<Component> components = new ArrayList<>(lines);
        return new BypassedAttributeTooltip(components);
    }

    public BypassedAttributeTooltip {
        if (lines.size() > MAX_LINES) {
            throw new IllegalArgumentException("Got " + lines.size() + " lines, but maximum is " + MAX_LINES);
        }
    }

    public BypassedAttributeTooltip withLineAdded(final Component line) {
        this.styledLines.add(line.copy());
        return create(this.styledLines);
    }

    @Override
    public void addToTooltip(Item.TooltipContext context, Consumer<Component> consumer, TooltipFlag flag, DataComponentGetter components) {
        this.styledLines.forEach(consumer);
    }

}
