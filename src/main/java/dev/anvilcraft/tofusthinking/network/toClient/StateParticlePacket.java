package dev.anvilcraft.tofusthinking.network.toClient;

import dev.anvilcraft.tofusthinking.AnvilCraftTofusThinking;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.particles.ColorParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import net.neoforged.neoforge.network.handling.IPayloadHandler;
import org.jetbrains.annotations.NotNull;

public record StateParticlePacket(int entityId, int color) implements CustomPacketPayload {
    public static final Type<StateParticlePacket> TYPE = new Type<>(AnvilCraftTofusThinking.of("state_particle"));

    public static final StreamCodec<RegistryFriendlyByteBuf, StateParticlePacket> STREAM_CODEC =
            StreamCodec.ofMember(StateParticlePacket::write, StateParticlePacket::new);

    public static final IPayloadHandler<StateParticlePacket> HANDLER = StateParticlePacket::handle;

    public StateParticlePacket(RegistryFriendlyByteBuf buf) {
        this(buf.readVarInt(), buf.readVarInt());
    }

    public void write(RegistryFriendlyByteBuf buf) {
        buf.writeVarInt(entityId);
        buf.writeVarInt(color);
    }

    @Override
    public @NotNull Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static void handle(StateParticlePacket packet, IPayloadContext ctx) {
        ctx.enqueueWork(() -> {
            Minecraft mc = Minecraft.getInstance();
            ClientLevel level = mc.level;
            if (level == null) return;
            Entity entity = level.getEntity(packet.entityId());
            if (!(entity instanceof LivingEntity living) || !living.isAlive()) return;
            level.addParticle(
                    ColorParticleOption.create(ParticleTypes.ENTITY_EFFECT, packet.color()),
                    living.getRandomX(0.5),
                    living.getRandomY(),
                    living.getRandomZ(0.5),
                    0, 0, 0
            );
        });
    }
}
