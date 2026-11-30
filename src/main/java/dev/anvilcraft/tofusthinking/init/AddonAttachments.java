package dev.anvilcraft.tofusthinking.init;

import com.mojang.serialization.Codec;
import dev.anvilcraft.tofusthinking.AnvilCraftTofusThinking;
import dev.anvilcraft.tofusthinking.api.magicSpell.CooldownInstance;
import dev.anvilcraft.tofusthinking.api.state.StateInstance;
import dev.anvilcraft.tofusthinking.attachment.magic.DeeperEnderChest;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

public class AddonAttachments {
    public static final DeferredRegister<AttachmentType<?>> ATTACHMENTS =
            DeferredRegister.create(NeoForgeRegistries.ATTACHMENT_TYPES, AnvilCraftTofusThinking.MOD_ID);

    public static final Supplier<AttachmentType<Map<String, CooldownInstance>>> COOLDOWNS =
            ATTACHMENTS.register("cooldowns", () ->
                    AttachmentType.builder((Supplier<Map<String, CooldownInstance>>) HashMap::new)
                            .serialize(Codec.unboundedMap(Codec.STRING, CooldownInstance.CODEC).fieldOf("cooldowns").codec())
                            .copyOnDeath()
                            .build());

    public static final Supplier<AttachmentType<DeeperEnderChest>> DEEPER_ENDER_CHEST =
            ATTACHMENTS.register("deeper_ender_chest", () ->
                    AttachmentType.builder(DeeperEnderChest::new)
                            .serialize(DeeperEnderChest.CODEC)
                            .copyOnDeath()
                            .build());

    public static final Supplier<AttachmentType<Integer>> MUTI_JUMP =
            ATTACHMENTS.register("muti_jump", () ->
                    AttachmentType.builder(() -> 0)
                            .serialize(Codec.INT)
                            .sync((holder, player) -> holder == player, ByteBufCodecs.INT)
                            .build());

    public static final Supplier<AttachmentType<Map<ResourceLocation, StateInstance>>> STATES =
            ATTACHMENTS.register("states", () ->
                    AttachmentType.builder((Supplier<Map<ResourceLocation, StateInstance>>) HashMap::new)
                            .serialize(Codec.unboundedMap(ResourceLocation.CODEC, StateInstance.CODEC))
                            .sync((holder, to) -> holder instanceof ServerPlayer player && player == to,
                                    ByteBufCodecs.map(HashMap::new, ResourceLocation.STREAM_CODEC, StateInstance.STREAM_CODEC))
                            .build());

    public static void register(IEventBus eventBus) {
        ATTACHMENTS.register(eventBus);
    }
}
