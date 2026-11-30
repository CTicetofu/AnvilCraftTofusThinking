package dev.anvilcraft.tofusthinking.setup;

import dev.anvilcraft.tofusthinking.AnvilCraftTofusThinking;
import dev.anvilcraft.tofusthinking.entity.livingEntity.StrangeWither;
import dev.anvilcraft.tofusthinking.init.AddonDispenserBehavior;
import dev.anvilcraft.tofusthinking.init.entity.AddonEntities;
import dev.anvilcraft.tofusthinking.init.state.AddonStates;
import dev.anvilcraft.tofusthinking.item.weapon.OriginalConduitStaff;
import dev.anvilcraft.tofusthinking.item.weapon.ammo.FluidEffects;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.fml.event.lifecycle.FMLLoadCompleteEvent;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;

@EventBusSubscriber(modid = AnvilCraftTofusThinking.MOD_ID)
public class CommonSetup {
    private static boolean finished = false;
    public static boolean isFinished(){return finished;}
    @SubscribeEvent
    public static void onAttributeCreate(EntityAttributeCreationEvent event) {
        event.put(AddonEntities.STRANGE_WITHER.get(), StrangeWither.createAttributes().build());
    }

    @SubscribeEvent
    public static void onFMLCommonSetup(FMLCommonSetupEvent event){
        event.enqueueWork(OriginalConduitStaff::initAbility);
        event.enqueueWork(AddonStates::init);
    }

    @SubscribeEvent
    public static void onFMLLoadCompleteEvent(FMLLoadCompleteEvent event){
        event.enqueueWork(() -> {
            AddonDispenserBehavior.register();
            FluidEffects.init();
        });
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void onLowFMLLoadCompleteEvent(FMLLoadCompleteEvent event){
        event.enqueueWork(FluidEffects::finish);
        finished = true;
    }
}
