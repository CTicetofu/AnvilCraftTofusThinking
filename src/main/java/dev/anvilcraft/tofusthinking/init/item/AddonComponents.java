package dev.anvilcraft.tofusthinking.init.item;

import com.mojang.serialization.Codec;
import dev.anvilcraft.tofusthinking.AnvilCraftTofusThinking;
import dev.anvilcraft.tofusthinking.item.property.component.ProjectileInfo;
import dev.dubhe.anvilcraft.item.property.component.StoredItem;
import net.minecraft.core.UUIDUtil;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.util.Unit;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.UUID;
import java.util.function.Consumer;

@SuppressWarnings("unused")
public class AddonComponents {
    public static final DeferredRegister<DataComponentType<?>> DR = DeferredRegister.create(
            Registries.DATA_COMPONENT_TYPE, AnvilCraftTofusThinking.MOD_ID
    );
    public static final DataComponentType<Unit> MAIN_AMMO = register(
            "main",
            it -> it.persistent(Unit.CODEC)
    );
    public static final DataComponentType<Integer> NUTRITION_VALUE = register(
            "nutrition_lvalue",
            it -> it.persistent(Codec.INT).networkSynchronized(ByteBufCodecs.INT)
    );
    public static final DataComponentType<Integer> PROGRESS = register(
            "progress",
            it -> it.persistent(Codec.INT).networkSynchronized(ByteBufCodecs.INT)
    );
    public static final DataComponentType<Integer> MAX_JUMP = register(
            "max_jump",
            it -> it.persistent(Codec.INT).networkSynchronized(ByteBufCodecs.INT)
    );
    public static final DataComponentType<Integer> EFFECT_TICK = register(
            "effect_tick",
            it -> it.persistent(Codec.INT).networkSynchronized(ByteBufCodecs.INT)
    );
    public static final DataComponentType<Boolean> AUTO_HUNT = register(
            "auto_hunt",
            it -> it.persistent(Codec.BOOL).networkSynchronized(ByteBufCodecs.BOOL)
    );
    public static final DataComponentType<Boolean> IS_INFINITY = register(
            "is_infinity",
            it -> it.persistent(Codec.BOOL).networkSynchronized(ByteBufCodecs.BOOL)
    );
    public static final DataComponentType<Boolean> IS_ACTIVE = register(
            "is_active",
            it -> it.persistent(Codec.BOOL).networkSynchronized(ByteBufCodecs.BOOL)
    );
    public static final DataComponentType<Boolean> DESTROY_ITEM = register(
            "destroy_item",
            it -> it.persistent(Codec.BOOL).networkSynchronized(ByteBufCodecs.BOOL)
    );
    public static final DataComponentType<Unit> OVER_HEAVY = register(
            "over_heavy",
            it -> it.persistent(Unit.CODEC)
    );
    public static final DataComponentType<Unit> DENSE = register(
            "dense",
            it -> it.persistent(Unit.CODEC)
    );
    public static final DataComponentType<Unit> ANTIDOTE = register(
            "antidote",
            it -> it.persistent(Unit.CODEC)
    );
    public static final DataComponentType<Unit> HEAVY_HIT = register(
            "heavy_hit",
            it -> it.persistent(Unit.CODEC)
    );
    public static final DataComponentType<Unit> IMMORTAL = register(
            "immortal",
            it -> it.persistent(Unit.CODEC)
    );
    public static final DataComponentType<Unit> MAGNETIC_ATTRACTION = register(
            "magnetic_attraction",
            it -> it.persistent(Unit.CODEC)
    );
    public static final DataComponentType<Byte> TYPE_NUMBER = register(
            "type_number",
            it -> it.persistent(Codec.BYTE).networkSynchronized(ByteBufCodecs.BYTE)
    );
    public static final DataComponentType<String> HEAD_TYPE = register(
            "head_type",
            it -> it.persistent(Codec.STRING).networkSynchronized(ByteBufCodecs.STRING_UTF8)
    );
    public static final DataComponentType<String> GRIP_TYPE = register(
            "grip_type",
            it -> it.persistent(Codec.STRING).networkSynchronized(ByteBufCodecs.STRING_UTF8)
    );
    public static final DataComponentType<StoredItem> DISPLAY_ANOTHER_ITEM = register(
            "display_another_item",
            b -> b.persistent(StoredItem.CODEC).networkSynchronized(StoredItem.STREAM_CODEC)
    );
    public static final DataComponentType<StoredItem> INSIDE_ITEM = register(
            "inside_item",
            b -> b.persistent(StoredItem.CODEC).networkSynchronized(StoredItem.STREAM_CODEC)
    );
    public static final DataComponentType<Integer> LEFT_COUNT = register(
            "left_count",
            (builder) -> builder.persistent(Codec.INT).networkSynchronized(ByteBufCodecs.INT)
    );
    public static final DataComponentType<ProjectileInfo> PROJECTILE_INFO = register(
            "projectile_info",
            it -> it.persistent(ProjectileInfo.CODEC).networkSynchronized(ProjectileInfo.STREAM_CODEC)
    );
    public static final DataComponentType<Float> MASS = register(
            "mass",
            (builder) -> builder.persistent(Codec.FLOAT).networkSynchronized(ByteBufCodecs.FLOAT)
    );
    public static final DataComponentType<Integer> STORED_ENERGY = register(
            "stored_energy",
            (builder) -> builder.persistent(Codec.INT).networkSynchronized(ByteBufCodecs.INT)
    );
    public static final DataComponentType<Integer> MAX_ENERGY = register(
            "max_energy",
            (builder) -> builder.persistent(Codec.INT).networkSynchronized(ByteBufCodecs.INT)
    );
    public static final DataComponentType<Long> LONG_STORED_ENERGY = register(
            "long_stored_energy",
            (builder) -> builder.persistent(Codec.LONG).networkSynchronized(ByteBufCodecs.VAR_LONG)
    );
    public static final DataComponentType<Long> LONG_MAX_ENERGY = register(
            "long_max_energy",
            (builder) -> builder.persistent(Codec.LONG).networkSynchronized(ByteBufCodecs.VAR_LONG)
    );
    public static final DataComponentType<UUID> UUID = register(
            "uuid",
            (builder) -> builder.persistent(UUIDUtil.CODEC).networkSynchronized(UUIDUtil.STREAM_CODEC)
    );
    private static <T> DataComponentType<T> register(String name, Consumer<DataComponentType.Builder<T>> customizer) {
        var builder = DataComponentType.<T>builder();
        customizer.accept(builder);
        var componentType = builder.build();
        DR.register(name, () -> componentType);
        return componentType;
    }

    public static void register(IEventBus bus) {
        DR.register(bus);
    }
}
