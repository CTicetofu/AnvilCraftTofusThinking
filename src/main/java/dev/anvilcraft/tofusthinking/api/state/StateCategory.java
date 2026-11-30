package dev.anvilcraft.tofusthinking.api.state;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;

public enum StateCategory {
    BENEFICIAL(ChatFormatting.GREEN),
    NEUTRAL(ChatFormatting.YELLOW),
    HARMFUL(ChatFormatting.RED);

    private final ChatFormatting formatting;

    StateCategory(ChatFormatting formatting) {
        this.formatting = formatting;
    }

    public ChatFormatting formatting() {
        return formatting;
    }

    public int color() {
        return formatting.getColor() == null ? 0xFFFFFF : formatting.getColor();
    }

    public MutableComponent displayName() {
        return Component.translatable("state.category.anvilcraft_tofus_thinking." + name().toLowerCase());
    }
}
