package dev.anvilcraft.tofusthinking.client.particle;

import dev.anvilcraft.tofusthinking.particle.FluidParticleOption;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleRenderType;
import net.minecraft.client.particle.TextureSheetParticle;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import org.jspecify.annotations.NonNull;

@OnlyIn(Dist.CLIENT)
public class FluidParticle extends TextureSheetParticle {
    protected FluidParticle(
            ClientLevel level,
            FluidParticleOption option,
            double x,
            double y,
            double z,
            double xd,
            double yd,
            double zd
    ) {
        super(level, x, y, z, xd, yd, zd);

        setSprite(Minecraft.getInstance().getModelManager()
                .getAtlas(TextureAtlas.LOCATION_BLOCKS)
                .getSprite(option.texture()));

        int tint = option.tintColor();
        int alpha = (tint >>> 24) & 0xFF;
        setColor(((tint >>> 16) & 0xFF) / 255.0F,
                ((tint >>> 8) & 0xFF) / 255.0F,
                (tint & 0xFF) / 255.0F);
        setAlpha(alpha == 0 ? 1.0F : alpha / 255.0F);

        lifetime = 10 + random.nextInt(6);
        quadSize = 0.06F + random.nextFloat() * 0.05F;
        gravity = 0.01F;
        friction = 0.92F;
        hasPhysics = true;
    }

    @Override
    public @NonNull ParticleRenderType getRenderType() {
        return ParticleRenderType.TERRAIN_SHEET;
    }

    public static Particle create(
            FluidParticleOption option,
            ClientLevel level,
            double x,
            double y,
            double z,
            double xd,
            double yd,
            double zd
    ) {
        return new FluidParticle(level, option, x, y, z, xd, yd, zd);
    }
}
