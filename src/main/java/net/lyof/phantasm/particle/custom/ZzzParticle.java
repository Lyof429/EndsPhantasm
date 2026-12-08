package net.lyof.phantasm.particle.custom;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.*;
import net.minecraft.core.particles.SimpleParticleType;
import org.jetbrains.annotations.Nullable;

public class ZzzParticle extends TextureSheetParticle {
    public ZzzParticle(ClientLevel clientWorld, double x, double y, double z) {
        super(clientWorld, x, y, z);
    }

    public ZzzParticle(ClientLevel clientWorld, double x, double y, double z, SpriteSet sprite, float vx, float vy, float vz) {
        super(clientWorld, x, y, z);

        this.pickSprite(sprite);

        this.setPos(x, y, z);
        this.setParticleSpeed(vx, vy, vz);

        this.gravity = 0;
        this.lifetime = 100;
    }

    @Override
    public void tick() {
        float ratio = (float) (this.lifetime - this.age) / this.lifetime;

        //this.scale = ;
        super.tick();
    }

    @Override
    public ParticleRenderType getRenderType() {
        return ParticleRenderType.PARTICLE_SHEET_OPAQUE;
    }

    @Environment(EnvType.CLIENT)
    public static class Factory implements ParticleProvider<SimpleParticleType> {
        private final SpriteSet sprites;

        public Factory(SpriteSet spriteProvider) {
            this.sprites = spriteProvider;
        }

        @Nullable
        @Override
        public Particle createParticle(SimpleParticleType parameters, ClientLevel world, double x, double y, double z, double velocityX, double velocityY, double velocityZ) {
            return new ZzzParticle(world, x, y, z, this.sprites, (float) velocityX, (float) velocityY, (float) velocityZ);
        }
    }
}
