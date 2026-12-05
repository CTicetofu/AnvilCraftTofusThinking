package dev.anvilcraft.tofusthinking.client.event;

import dev.anvilcraft.tofusthinking.AnvilCraftTofusThinking;
import dev.anvilcraft.tofusthinking.client.particle.FluidParticle;
import dev.anvilcraft.tofusthinking.client.renderer.blockentity.MushroomCowInJarRenderer;
import dev.anvilcraft.tofusthinking.client.renderer.item.*;
import dev.anvilcraft.tofusthinking.client.renderer.model.GemMissileModel;
import dev.anvilcraft.tofusthinking.client.gui.item.EnergyBarRenderer;
import dev.anvilcraft.tofusthinking.client.hud.ToolProgressHud;
import dev.anvilcraft.tofusthinking.client.init.AddonModelLayers;
import dev.anvilcraft.tofusthinking.client.renderer.blockentity.OriginalConduitRenderer;
import dev.anvilcraft.tofusthinking.client.renderer.blockentity.OverloadGeneratorRenderer;
import dev.anvilcraft.tofusthinking.init.AddonParticleTypes;
import dev.anvilcraft.tofusthinking.init.block.AddonBlockEntities;
import dev.anvilcraft.tofusthinking.init.block.AddonBlocks;
import dev.anvilcraft.tofusthinking.init.item.AddonItems;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;
import net.neoforged.neoforge.client.event.RegisterGuiLayersEvent;
import net.neoforged.neoforge.client.event.RegisterItemDecorationsEvent;
import net.neoforged.neoforge.client.event.RegisterParticleProvidersEvent;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;

@EventBusSubscriber(value = Dist.CLIENT)
public class ClientRegisterHandler {
    @SubscribeEvent
    public static void registerLayers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(AddonModelLayers.CONDUIT_EYE, OriginalConduitRenderer::createEyeLayer);
        event.registerLayerDefinition(AddonModelLayers.CONDUIT_WIND, OriginalConduitRenderer::createWindLayer);
        event.registerLayerDefinition(AddonModelLayers.CONDUIT_SHELL, OriginalConduitRenderer::createShellLayer);
        event.registerLayerDefinition(AddonModelLayers.CONDUIT_CAGE, OriginalConduitRenderer::createCageLayer);
        event.registerLayerDefinition(AddonModelLayers.GEM_MISSILE, GemMissileModel::createBodyLayer);
    }

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerBlockEntityRenderer(AddonBlockEntities.ORIGINAL_CONDUIT.get(), OriginalConduitRenderer::new);
        event.registerBlockEntityRenderer(AddonBlockEntities.OVERLOAD_GENERATOR.get(), OverloadGeneratorRenderer::new);
        event.registerBlockEntityRenderer(AddonBlockEntities.MUSHROOM_COW_IN_JAR.get(), MushroomCowInJarRenderer::new);
    }

    @SubscribeEvent
    public static void registerClientExtensions(RegisterClientExtensionsEvent event){
        event.registerItem(OriginalConduitItemRenderer.ORIGINAL_CONDUIT_EXTENSION, AddonBlocks.ORIGINAL_CONDUIT.asItem());
        event.registerItem(ConduitStaffRenderer.CONDUIT_STAFF_EXTENSION, AddonItems.CONDUIT_STAFF.get());
        event.registerItem(OriginalConduitStaffRenderer.ORIGINAL_CONDUIT_STAFF_EXTENSION, AddonItems.ORIGINAL_CONDUIT_STAFF.get());
        event.registerItem(GemStaffRenderer.GEM_STAFF_EXTENSION, AddonItems.GEM_STAFF.get());
        event.registerItem(ElectromagneticCrossbowRenderer.ELECTROMAGNETIC_CROSSBOW_EXTENSION, AddonItems.ELECTROMAGNETIC_CROSSBOW.get());
        event.registerItem(MushroomCowInJarItemRenderer.MUSHROOM_COW_IN_JAR_EXTENSION, AddonBlocks.MUSHROOM_COW_IN_JAR.asItem());
        event.registerItem(PotionJarItemRenderer.POTION_JAR_EXTENSION, AddonItems.POTION_JAR);
        event.registerItem(SprayGunRenderer.SPRAY_GUN_EXTENSION, AddonItems.SPRAY_GUN);
        event.registerItem(ConcreteArmorItemExtension.INSTANCE, AddonItems.CONCRETE_HELMET);
        event.registerItem(ConcreteArmorItemExtension.INSTANCE, AddonItems.CONCRETE_CHESTPLATE);
        event.registerItem(ConcreteArmorItemExtension.INSTANCE, AddonItems.CONCRETE_LEGGINGS);
        event.registerItem(ConcreteArmorItemExtension.INSTANCE, AddonItems.CONCRETE_BOOTS);
    }

    @SubscribeEvent
    public static void registerItemColors(RegisterColorHandlersEvent.Item event){
        event.register(
                (stack, tintIndex) -> tintIndex == 0 ? ConcreteArmorItemExtension.INSTANCE.getDefaultDyeColor(stack) : -1,
                AddonItems.CONCRETE_HELMET.get(),
                AddonItems.CONCRETE_CHESTPLATE.get(),
                AddonItems.CONCRETE_LEGGINGS.get(),
                AddonItems.CONCRETE_BOOTS.get()
        );
    }

    @SubscribeEvent
    public static void registerParticleProviders(RegisterParticleProvidersEvent event){
        event.registerSpecial(AddonParticleTypes.FLUID.get(), FluidParticle::create);
    }

    @SubscribeEvent
    public static void onRegisterItemDecorations(RegisterItemDecorationsEvent event){
        event.register(AddonItems.SONIC_BOOM_STAFF.get(), EnergyBarRenderer.DEFAULT);
        event.register(AddonItems.GEM_STAFF.get(), EnergyBarRenderer.DEFAULT);
        event.register(AddonItems.ELECTROMAGNETIC_CROSSBOW.get(), EnergyBarRenderer.DEFAULT);
        event.register(AddonItems.CONDUIT_STAFF.get(), EnergyBarRenderer.DEFAULT);
        event.register(AddonItems.ORIGINAL_CONDUIT_STAFF.get(), EnergyBarRenderer.DEFAULT);
        event.register(AddonItems.BOOK_OF_ENCHANTMENT.get(), EnergyBarRenderer.DEFAULT);
        event.register(AddonItems.BOUNCE_BOOTS.get(), EnergyBarRenderer.DEFAULT);
        event.register(AddonItems.SPRAY_GUN.get(), EnergyBarRenderer.DEFAULT);
    }

    @SubscribeEvent
    public static void onRegisterGuiLayers(RegisterGuiLayersEvent event){
        event.registerAboveAll(AnvilCraftTofusThinking.of("tool_progress_hud"), ToolProgressHud::render);
    }
}
