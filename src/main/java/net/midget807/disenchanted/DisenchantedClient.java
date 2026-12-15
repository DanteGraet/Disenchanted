package net.midget807.disenchanted;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.particle.v1.ParticleProviderRegistry;
import net.midget807.disenchanted.entity.client.EchoArrowRenderer;
import net.midget807.disenchanted.entity.client.ExplosiveArrowRenderer;
import net.midget807.disenchanted.entity.client.FrostArrowRenderer;
import net.midget807.disenchanted.entity.client.MagicArrowRenderer;
import net.midget807.disenchanted.entity.client.RicochetArrowRenderer;
import net.midget807.disenchanted.entity.client.WarpArrowRenderer;
import net.midget807.disenchanted.event.client.ClientRecipeSynchronizedListener;
import net.midget807.disenchanted.particle.SonarPulseParticle;
import net.midget807.disenchanted.registry.DisenchantedEntities;
import net.midget807.disenchanted.registry.DisenchantedMenus;
import net.midget807.disenchanted.registry.DisenchantedParticles;
import net.midget807.disenchanted.screen.FletchingScreen;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.renderer.entity.EntityRenderers;

public class DisenchantedClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        MenuScreens.register(DisenchantedMenus.FLETCHING, FletchingScreen::new);

        EntityRenderers.register(DisenchantedEntities.FROST_ARROW, FrostArrowRenderer::new);
        EntityRenderers.register(DisenchantedEntities.EXPLOSIVE_ARROW, ExplosiveArrowRenderer::new);
        EntityRenderers.register(DisenchantedEntities.WARP_ARROW, WarpArrowRenderer::new);
        EntityRenderers.register(DisenchantedEntities.RICOCHET_ARROW, RicochetArrowRenderer::new);
        EntityRenderers.register(DisenchantedEntities.MAGIC_ARROW, MagicArrowRenderer::new);
        EntityRenderers.register(DisenchantedEntities.ECHO_ARROW, EchoArrowRenderer::new);

        ParticleProviderRegistry.getInstance().register(DisenchantedParticles.SONAR_PULSE, SonarPulseParticle.Provider::new);

        ClientRecipeSynchronizedListener.execute();
    }
}
