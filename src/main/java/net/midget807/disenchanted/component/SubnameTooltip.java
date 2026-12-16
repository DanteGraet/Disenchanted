package net.midget807.disenchanted.component;

import com.google.common.collect.Lists;
import com.mojang.serialization.Codec;
import net.minecraft.ChatFormatting;
import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.ComponentSerialization;
import net.minecraft.network.chat.ComponentUtils;
import net.minecraft.network.chat.Style;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.util.Util;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipProvider;

import java.util.List;
import java.util.function.Consumer;

public record SubnameTooltip(List<Component> lines, List<Component> styledLines) implements TooltipProvider {
    public static final SubnameTooltip EMPTY = new SubnameTooltip(List.of());
    public static final int MAX_LINES = 256;
    private static final Style LORE_STYLE = Style.EMPTY.withColor(ChatFormatting.DARK_PURPLE).withItalic(true);
    public static final Codec<SubnameTooltip> CODEC = ComponentSerialization.CODEC.sizeLimitedListOf(256).xmap(SubnameTooltip::new, SubnameTooltip::lines);
    public static final StreamCodec<RegistryFriendlyByteBuf, SubnameTooltip> STREAM_CODEC = ComponentSerialization.STREAM_CODEC
            .apply(ByteBufCodecs.list(256))
            .map(SubnameTooltip::new, SubnameTooltip::lines);

    public SubnameTooltip(final List<net.minecraft.network.chat.Component> lines) {
        this(lines, Lists.transform(lines, component -> ComponentUtils.mergeStyles(component, LORE_STYLE)));
    }

    public SubnameTooltip {
        if (lines.size() > 256) {
            throw new IllegalArgumentException("Got " + lines.size() + " lines, but maximum is 256");
        }
    }

    public SubnameTooltip withLineAdded(final net.minecraft.network.chat.Component component) {
        return new SubnameTooltip(Util.copyAndAdd(this.lines, component));
    }
    
    @Override
    public void addToTooltip(Item.TooltipContext context, Consumer<net.minecraft.network.chat.Component> consumer, TooltipFlag flag, DataComponentGetter components) {
        this.styledLines.forEach(consumer);
    }
}
