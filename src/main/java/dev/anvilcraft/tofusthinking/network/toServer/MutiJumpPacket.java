package dev.anvilcraft.tofusthinking.network.toServer;

import dev.anvilcraft.tofusthinking.AnvilCraftTofusThinking;
import dev.anvilcraft.tofusthinking.attachment.magic.MutiJumpManager;
import dev.anvilcraft.tofusthinking.init.AddonAttachments;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import net.neoforged.neoforge.network.handling.IPayloadHandler;
import org.jetbrains.annotations.NotNull;

public class MutiJumpPacket implements CustomPacketPayload {
    private static final MutiJumpPacket INSTANCE = new MutiJumpPacket();
    public static final Type<MutiJumpPacket> TYPE = new Type<>(AnvilCraftTofusThinking.of("muti_jump"));
    public static final StreamCodec<RegistryFriendlyByteBuf, MutiJumpPacket> STREAM_CODEC = StreamCodec.unit(INSTANCE);
    public static final IPayloadHandler<MutiJumpPacket> HANDLER = MutiJumpPacket::handler;

    public static void handler(MutiJumpPacket packet, IPayloadContext context){
        context.enqueueWork(() -> {
            var player = context.player();
            if(player.onGround()){
                player.setData(AddonAttachments.MUTI_JUMP, MutiJumpManager.getMaxJumps(player));
            } else {
                int count = MutiJumpManager.getLeftCount(player);
                if(count > 0){
                    player.setData(AddonAttachments.MUTI_JUMP, count - 1);
                    MutiJumpManager.mutiJump(player);
                }
                if(!player.isSilent()){
                    player.level().playSound(player, player.blockPosition(), SoundEvents.WOOL_BREAK, SoundSource.BLOCKS, 1.0F, 1.0F);
                }
            }
        });
    }

    @Override
    public @NotNull Type<? extends CustomPacketPayload> type() {return TYPE;}

    public static void sendToServer() {
        PacketDistributor.sendToServer(INSTANCE);
    }
}
