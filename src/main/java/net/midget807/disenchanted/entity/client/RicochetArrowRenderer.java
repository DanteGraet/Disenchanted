package net.midget807.disenchanted.entity.client;

import net.midget807.disenchanted.DisenchantedMain;
import net.midget807.disenchanted.entity.RicochetArrow;
import net.minecraft.client.renderer.entity.ArrowRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.ArrowRenderState;
import net.minecraft.resources.Identifier;

public class RicochetArrowRenderer extends ArrowRenderer<RicochetArrow, ArrowRenderState> {
    public static final Identifier TEXTURE = DisenchantedMain.id("textures/entity/ricochet_arrow.png");

    public RicochetArrowRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    protected Identifier getTextureLocation(ArrowRenderState state) {
        return TEXTURE;
    }

    @Override
    public ArrowRenderState createRenderState() {
        return new ArrowRenderState();
    }
}
