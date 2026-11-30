package dev.anvilcraft.tofusthinking.compat.jade.provider;

import dev.anvilcraft.tofusthinking.AnvilCraftTofusThinking;
import dev.anvilcraft.tofusthinking.api.state.StateCategory;
import dev.anvilcraft.tofusthinking.api.state.StateInstance;
import dev.anvilcraft.tofusthinking.api.state.StateType;
import dev.anvilcraft.tofusthinking.api.state.StateTypes;
import dev.anvilcraft.tofusthinking.attachment.state.StateManager;
import net.minecraft.client.resources.language.I18n;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.StringUtil;
import net.minecraft.world.entity.LivingEntity;
import snownee.jade.api.EntityAccessor;
import snownee.jade.api.IEntityComponentProvider;
import snownee.jade.api.ITooltip;
import snownee.jade.api.StreamServerDataProvider;
import snownee.jade.api.config.IPluginConfig;
import snownee.jade.api.ui.BoxStyle;
import snownee.jade.api.ui.IElementHelper;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public enum StateEntityProvider implements IEntityComponentProvider, StreamServerDataProvider<EntityAccessor, List<StateInstance>> {
    INSTANCE;

    public static final ResourceLocation UID = AnvilCraftTofusThinking.of("states");
    private static final StreamCodec<RegistryFriendlyByteBuf, List<StateInstance>> STREAM_CODEC =
            StateInstance.STREAM_CODEC.apply(ByteBufCodecs.list());

    @Override
    public void appendTooltip(ITooltip tooltip, EntityAccessor accessor, IPluginConfig config) {
        Optional<List<StateInstance>> data = decodeFromData(accessor);
        if (data.isEmpty()) return;
        List<StateInstance> states = data.get();
        if (states.isEmpty()) return;

        IElementHelper helper = IElementHelper.get();
        ITooltip box = helper.tooltip();
        states.stream()
                .sorted(Comparator.comparing((StateInstance s) -> categoryOrder(s.getId()))
                        .thenComparing(s -> s.getId().toString()))
                .forEach(state -> box.add(format(state, accessor)));
        tooltip.add(helper.box(box, BoxStyle.getNestedBox()));
    }

    @Override
    public List<StateInstance> streamData(EntityAccessor accessor) {
        if (!(accessor.getEntity() instanceof LivingEntity living)) return List.of();
        return StateManager.getStates(living).values().stream()
                .map(StateInstance::copy)
                .toList();
    }

    @Override
    public StreamCodec<RegistryFriendlyByteBuf, List<StateInstance>> streamCodec() {
        return STREAM_CODEC;
    }

    @Override
    public boolean shouldRequestData(EntityAccessor accessor) {
        return accessor.getEntity() instanceof LivingEntity;
    }

    @Override
    public ResourceLocation getUid() {
        return UID;
    }

    @Override
    public int getDefaultPriority() {
        return 0;
    }

    private static int categoryOrder(ResourceLocation id) {
        StateType type = StateTypes.get(id);
        StateCategory category = type != null ? type.category() : StateCategory.NEUTRAL;
        return switch (category) {
            case HARMFUL -> 0;
            case NEUTRAL -> 1;
            case BENEFICIAL -> 2;
        };
    }

    private static Component format(StateInstance state, EntityAccessor accessor) {
        StateType type = StateTypes.get(state.getId());
        StateCategory category = type != null ? type.category() : StateCategory.NEUTRAL;

        MutableComponent name = Component.translatable("mob_state." + state.getId().getNamespace() + "." + state.getId().getPath());
        if (state.getAmplifier() > 0) {
            name.append(" ").append(Component.translatable("enchantment.level." + state.getLevel()));
        }
        name = Component.literal(categorySymbol(category) + " ").append(name);

        String duration = state.isInfinite()
                ? I18n.get("effect.duration.infinite")
                : StringUtil.formatTickDuration(state.getDuration(), accessor.tickRate());
        MutableComponent line = Component.translatable("jade.potion", name, duration);
        return line.withStyle(category.formatting());
    }

    private static String categorySymbol(StateCategory category) {
        return switch (category) {
            case BENEFICIAL -> "+";
            case HARMFUL -> "-";
            case NEUTRAL -> "~";
        };
    }
}
