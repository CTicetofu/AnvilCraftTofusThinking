package dev.anvilcraft.tofusthinking.api.state;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceLocation;

public final class StateInstance {
    public static final Codec<StateInstance> CODEC = RecordCodecBuilder.create(i -> i.group(
            ResourceLocation.CODEC.fieldOf("id").forGetter(StateInstance::getId),
            Codec.INT.fieldOf("amplifier").forGetter(StateInstance::getAmplifier),
            Codec.INT.fieldOf("duration").forGetter(StateInstance::getDuration),
            Codec.BOOL.optionalFieldOf("visible", true).forGetter(StateInstance::isVisible)
    ).apply(i, StateInstance::new));

    public static final StreamCodec<RegistryFriendlyByteBuf, StateInstance> STREAM_CODEC = StreamCodec.composite(
            ResourceLocation.STREAM_CODEC, StateInstance::getId,
            ByteBufCodecs.VAR_INT, StateInstance::getAmplifier,
            ByteBufCodecs.VAR_INT, StateInstance::getDuration,
            ByteBufCodecs.BOOL, StateInstance::isVisible,
            StateInstance::new
    );

    private final ResourceLocation id;
    private int amplifier;
    private int duration;
    private boolean visible;

    public StateInstance(StateType type, int amplifier, int duration, boolean visible){
        this.id = type.id();
        this.amplifier = Math.max(0, amplifier);
        this.duration = duration;
        this.visible = visible;
    }

    private StateInstance(ResourceLocation id, int amplifier, int duration) {
        this(id, amplifier, duration, true);
    }

    private StateInstance(ResourceLocation id, int amplifier, int duration, boolean visible) {
        this.id = id;
        this.amplifier = Math.max(0, amplifier);
        this.duration = duration;
        this.visible = visible;
    }

    public ResourceLocation getId() {
        return id;
    }

    public int getAmplifier() {
        return amplifier;
    }

    public void setAmplifier(int amplifier) {
        this.amplifier = amplifier;
    }

    public int getDuration() {
        return duration;
    }

    public boolean isVisible() {
        return visible;
    }

    public int getLevel() {
        return amplifier + 1;
    }

    public boolean isInfinite() {
        return duration < 0;
    }

    public boolean tick() {
        if (isInfinite()) return true;
        return --duration > 0;
    }

    public void set(StateInstance other) {
        this.amplifier = Math.max(0, other.amplifier);
        this.duration = other.duration;
        this.visible = other.visible;
    }

    public StateInstance copy() {
        return new StateInstance(id, amplifier, duration, visible);
    }
}
