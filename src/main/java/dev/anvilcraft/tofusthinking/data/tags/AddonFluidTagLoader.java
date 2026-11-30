package dev.anvilcraft.tofusthinking.data.tags;

import dev.anvilcraft.lib.v2.registrum.providers.RegistrumTagsProvider;
import dev.anvilcraft.tofusthinking.init.fluid.AddonFluidTags;
import dev.dubhe.anvilcraft.init.block.ModFluidTags;
import dev.dubhe.anvilcraft.init.block.ModFluids;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.neoforge.common.Tags;

public class AddonFluidTagLoader {
    public static void init(RegistrumTagsProvider<Fluid> provider) {
        provider.addTag(Tags.Fluids.POTION)
                .addOptional(ResourceLocation.fromNamespaceAndPath("create","potion"))
                .addOptional(ResourceLocation.fromNamespaceAndPath("irons_spellbooks","potion"))
                .addOptional(ResourceLocation.fromNamespaceAndPath("anvilcraft_pigeon_plus","potion"));

        provider.addTag(AddonFluidTags.OIL_LIKE)
                .addOptionalTag(ModFluidTags.OIL)
                .addOptionalTag(AddonFluidTags.CRUDE_OIL);

        provider.addTag(Tags.Fluids.HONEY)
                .addOptional(ModFluids.HONEY.getId());
    }
}
