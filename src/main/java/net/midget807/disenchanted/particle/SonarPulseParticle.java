package net.midget807.disenchanted.particle;

import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.SingleQuadParticle;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.client.renderer.state.level.QuadParticleRenderState;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.LightCoordsUtil;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import org.joml.Quaternionf;
import org.jspecify.annotations.Nullable;

public class SonarPulseParticle extends SingleQuadParticle {
    public SonarPulseParticle(ClientLevel level, double x, double y, double z, TextureAtlasSprite sprite) {
        super(level, x, y, z, sprite);
        this.lifetime = 24;
        this.quadSize = 1.0f;
        this.gravity = 0.0f;
        this.rCol = 1.0f;
        this.gCol = 1.0f;
        this.bCol = 1.0f;
    }

    @Override
    public float getQuadSize(float tickDelta) {
        float d = ((float) this.age + tickDelta) / (float) this.lifetime;
        d = Mth.clamp(d, 0.0f, 1.0f);

        double strength = 9.0;
        float logCurve = (float) (Math.log1p(d * strength) / Math.log1p(strength));
        return this.quadSize * logCurve;
    }

    @Override
    public void tick() {
        super.tick();
        if (this.age > 16) {
            float ageRemaining = (float) (this.lifetime - this.age) / 8;
            this.setAlpha(this.alpha * ageRemaining);
        }
    }

    @Override
    public void extract(QuadParticleRenderState particleTypeRenderState, Camera camera, float partialTickTime) {
        Quaternionf rotation = new Quaternionf();
        rotation.rotationX((float) (Math.PI / 2));
        this.extractRotatedQuad(particleTypeRenderState, camera, rotation, partialTickTime);
        rotation.rotationYXZ((float) -Math.PI, -(float) (Math.PI / 2), 0);
        this.extractRotatedQuad(particleTypeRenderState, camera, rotation, partialTickTime);
    }

    @Override
    protected int getLightCoords(float a) {
        return LightCoordsUtil.withBlock(super.getLightCoords(a), 15);
    }

    @Override
    protected Layer getLayer() {
        return Layer.TRANSLUCENT;
    }

    public static class Provider implements ParticleProvider<SimpleParticleType> {
        private final SpriteSet sprite;

        public Provider(SpriteSet sprite) {
            this.sprite = sprite;
        }

        @Override
        public @Nullable Particle createParticle(SimpleParticleType options, ClientLevel level, double x, double y, double z, double xAux, double yAux, double zAux, RandomSource random) {
            SonarPulseParticle particle = new SonarPulseParticle(level, x, y, z, this.sprite.get(random));
            particle.setAlpha(0.8F);
            return particle;
        }
    }
}
