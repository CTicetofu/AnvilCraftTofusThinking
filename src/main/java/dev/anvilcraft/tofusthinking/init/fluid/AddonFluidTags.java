package dev.anvilcraft.tofusthinking.init.fluid;

import dev.anvilcraft.tofusthinking.AnvilCraftTofusThinking;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.material.Fluid;

public class AddonFluidTags {
    public static final TagKey<Fluid> CRUDE_OIL = createC("crude_oil");
    public static final TagKey<Fluid> OIL_LIKE = create("oil_like");

    public static TagKey<Fluid> createC(String name) {
        return TagKey.create(Registries.FLUID, ResourceLocation.fromNamespaceAndPath("c",name));
    }

    public static TagKey<Fluid> create(String name) {
        return TagKey.create(Registries.FLUID, AnvilCraftTofusThinking.of(name));
    }
}
