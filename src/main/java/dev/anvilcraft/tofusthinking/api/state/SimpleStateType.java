package dev.anvilcraft.tofusthinking.api.state;

import net.minecraft.resources.ResourceLocation;

public class SimpleStateType extends StateType {
    public SimpleStateType(ResourceLocation id, StateCategory category, int color, boolean tickable) {
        super(id, category, color, tickable);
    }

    public static SimpleStateType create(String path, StateCategory category, int color) {
        return new SimpleStateType(StateType.id(path), category, color, false);
    }

    public static SimpleStateType tickable(String path, StateCategory category, int color) {
        return new SimpleStateType(StateType.id(path), category, color, true);
    }
}
