package dev.anvilcraft.tofusthinking.particle;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.fluids.FluidStack;
import org.jspecify.annotations.NonNull;

public record FluidParticleOption(
        ParticleType<FluidParticleOption> type,
        FluidStack fluid,
        ResourceLocation texture,
        int tintColor
) implements ParticleOptions {

    public static MapCodec<FluidParticleOption> codec(ParticleType<FluidParticleOption> type) {
        return RecordCodecBuilder.mapCodec(instance -> instance.group(
                FluidStack.CODEC.fieldOf("fluid").forGetter(FluidParticleOption::fluid),
                ResourceLocation.CODEC.fieldOf("texture").forGetter(FluidParticleOption::texture),
                Codec.INT.fieldOf("tint_color").forGetter(FluidParticleOption::tintColor)
        ).apply(instance, (fluid, texture, tintColor) -> new FluidParticleOption(type, fluid, texture, tintColor)));
    }

    public static StreamCodec<RegistryFriendlyByteBuf, FluidParticleOption> streamCodec(
            ParticleType<FluidParticleOption> type
    ) {
        return StreamCodec.composite(
                FluidStack.STREAM_CODEC, FluidParticleOption::fluid,
                ResourceLocation.STREAM_CODEC, FluidParticleOption::texture,
                ByteBufCodecs.INT, FluidParticleOption::tintColor,
                (fluid, texture, tintColor) -> new FluidParticleOption(type, fluid, texture, tintColor)
        );
    }

    @Override
    public @NonNull ParticleType<FluidParticleOption> getType() {
        return type;
    }
}
