package dev.anvilcraft.tofusthinking.data.tags;

import dev.anvilcraft.lib.v2.registrum.providers.RegistrumTagsProvider;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.material.Fluid;

public class AddonTagsHandler {
    public static void initDamageType(RegistrumTagsProvider<DamageType> provider) {
        AddonDamageTypeTagLoader.init(provider);
    }

    public static void initEntityType(RegistrumTagsProvider<EntityType<?>> provider) {
        AddonEntityTypeTagLoader.init(provider);
    }

    public static void initItem(RegistrumTagsProvider<Item> provider){
        AddonItemTagLoader.init(provider);
    }

    public static void initFluid(RegistrumTagsProvider<Fluid> provider){
        AddonFluidTagLoader.init(provider);
    }

}
