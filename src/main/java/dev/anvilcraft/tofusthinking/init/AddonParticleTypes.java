package dev.anvilcraft.tofusthinking.init;

import com.mojang.serialization.MapCodec;
import dev.anvilcraft.tofusthinking.AnvilCraftTofusThinking;
import dev.anvilcraft.tofusthinking.particle.FluidParticleOption;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.jspecify.annotations.NonNull;

public final class AddonParticleTypes {
    private static final DeferredRegister<ParticleType<?>> PARTICLE_TYPES =
            DeferredRegister.create(Registries.PARTICLE_TYPE, AnvilCraftTofusThinking.MOD_ID);

    public static final DeferredHolder<ParticleType<?>, ParticleType<FluidParticleOption>> FLUID =
            PARTICLE_TYPES.register("fluid", () -> new ParticleType<FluidParticleOption>(false) {
                @Override
                public @NonNull MapCodec<FluidParticleOption> codec() {
                    return FluidParticleOption.codec(this);
                }

                @Override
                public @NonNull StreamCodec<? super RegistryFriendlyByteBuf, FluidParticleOption> streamCodec() {
                    return FluidParticleOption.streamCodec(this);
                }
            });

    private AddonParticleTypes() {
    }

    public static void register(IEventBus eventBus) {
        PARTICLE_TYPES.register(eventBus);
    }
}
