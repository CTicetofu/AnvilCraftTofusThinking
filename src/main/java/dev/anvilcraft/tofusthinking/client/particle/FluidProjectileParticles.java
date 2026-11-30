package dev.anvilcraft.tofusthinking.client.particle;

import dev.anvilcraft.tofusthinking.entity.projectile.FluidProjectile;
import dev.anvilcraft.tofusthinking.init.AddonParticleTypes;
import dev.anvilcraft.tofusthinking.particle.FluidParticleOption;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.Vec3;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import net.neoforged.neoforge.client.extensions.common.IClientFluidTypeExtensions;
import net.neoforged.neoforge.fluids.FluidStack;

@OnlyIn(Dist.CLIENT)
public final class FluidProjectileParticles {
    private FluidProjectileParticles() {
    }

    public static void spawn(FluidProjectile projectile, FluidStack fluid) {
        ParticleOptions options = createOptions(fluid);
        if (options == null) {
            return;
        }

        Vec3 motion = projectile.getDeltaMovement();
        for (int i = 0; i < 2; i++) {
            double x = projectile.getX() + (projectile.getRandom().nextDouble() - 0.5) * 0.12;
            double y = projectile.getY() + (projectile.getRandom().nextDouble() - 0.5) * 0.12;
            double z = projectile.getZ() + (projectile.getRandom().nextDouble() - 0.5) * 0.12;
            projectile.level().addParticle(
                    options,
                    x, y, z,
                    -motion.x * 0.08,
                    -motion.y * 0.08,
                    -motion.z * 0.08
            );
        }
    }

    private static ParticleOptions createOptions(FluidStack fluid) {
        if (fluid.isEmpty()) {
            return null;
        }

        FluidState state = fluid.getFluid().defaultFluidState();
        ParticleOptions drip = state.getDripParticle();
        if (drip != null) {
            return drip;
        }

        BlockState block = state.createLegacyBlock();
        if (!block.isAir()) {
            return new BlockParticleOption(ParticleTypes.BLOCK, block);
        }

        IClientFluidTypeExtensions renderProperties = IClientFluidTypeExtensions.of(fluid.getFluid());
        if (renderProperties != IClientFluidTypeExtensions.DEFAULT) {
            ResourceLocation texture = renderProperties.getStillTexture(fluid);
            return new FluidParticleOption(
                    AddonParticleTypes.FLUID.get(),
                    fluid.copy(),
                    texture,
                    renderProperties.getTintColor(fluid)
            );
        }

        return new FluidParticleOption(
                AddonParticleTypes.FLUID.get(),
                fluid.copy(),
                ResourceLocation.fromNamespaceAndPath("minecraft", "block/water_still"),
                0xFFFFFFFF
        );
    }
}
