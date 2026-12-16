package net.midget807.disenchanted.component;

import com.mojang.serialization.Codec;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.inventory.tooltip.TooltipComponent;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.component.BundleContents;
import net.minecraft.world.item.component.ContainerComponent;

import java.util.List;
/*
public class TripleShotContents implements ContainerComponent<TripleShotContents>, TooltipComponent {
    public static final BundleContents EMPTY = new TripleShotContents(List.of());
    public static final Codec<BundleContents> CODEC = ItemStackTemplate.CODEC.listOf().xmap(TripleShotContents::new, contents -> contents.items);
    public static final StreamCodec
}*/
