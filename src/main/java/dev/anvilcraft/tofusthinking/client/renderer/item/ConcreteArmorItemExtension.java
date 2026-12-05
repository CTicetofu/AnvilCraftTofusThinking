package dev.anvilcraft.tofusthinking.client.renderer.item;

import net.minecraft.util.FastColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.DyedItemColor;
import net.neoforged.neoforge.client.extensions.common.IClientItemExtensions;
import org.jspecify.annotations.NonNull;

public enum ConcreteArmorItemExtension implements IClientItemExtensions {
    INSTANCE;

    @Override
    public int getDefaultDyeColor(@NonNull ItemStack stack) {
        return FastColor.ARGB32.opaque(DyedItemColor.getOrDefault(stack, -6265536));
    }
}
