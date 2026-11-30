package dev.anvilcraft.tofusthinking.api.state;

import net.minecraft.resources.ResourceLocation;

import javax.annotation.Nullable;
import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class StateTypes {
    private static final Map<ResourceLocation, StateType> TYPES = new ConcurrentHashMap<>();

    public static <T extends StateType> T register(T type) {
        StateType old = TYPES.putIfAbsent(type.id(), type);
        if (old != null && old != type) {
            throw new IllegalStateException("Duplicate state type: " + type.id());
        }
        return type;
    }

    @Nullable
    public static StateType get(ResourceLocation id) {
        return TYPES.get(id);
    }

    public static Collection<StateType> all() {
        return TYPES.values();
    }
}
