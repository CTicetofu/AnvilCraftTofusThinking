package dev.anvilcraft.tofusthinking.init;

import dev.anvilcraft.tofusthinking.AnvilCraftTofusThinking;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.syncher.EntityDataSerializer;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

public final class AddonDataSerializers {
    private static final DeferredRegister<EntityDataSerializer<?>> SERIALIZERS =
            DeferredRegister.create(NeoForgeRegistries.ENTITY_DATA_SERIALIZERS, AnvilCraftTofusThinking.MOD_ID);

    public static final EntityDataSerializer<FluidStack> FLUID_STACK = new EntityDataSerializer<>() {
        @Override
        public StreamCodec<? super RegistryFriendlyByteBuf, FluidStack> codec() {
            return FluidStack.STREAM_CODEC;
        }

        @Override
        public FluidStack copy(FluidStack stack) {
            return stack.copy();
        }
    };

    static {
        SERIALIZERS.register("fluid_stack", () -> FLUID_STACK);
    }

    private AddonDataSerializers() {
    }

    public static void register(IEventBus eventBus) {
        SERIALIZERS.register(eventBus);
    }
}
