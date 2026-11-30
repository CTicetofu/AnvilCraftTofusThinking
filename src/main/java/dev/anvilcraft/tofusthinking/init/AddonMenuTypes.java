package dev.anvilcraft.tofusthinking.init;

import dev.anvilcraft.lib.v2.registrum.util.entry.MenuEntry;
import dev.anvilcraft.tofusthinking.attachment.magic.DeeperEnderChest;
import dev.anvilcraft.tofusthinking.client.gui.screen.EnderCharmChestScreen;
import dev.anvilcraft.tofusthinking.client.gui.screen.SimpleNumberConfigScreen;
import dev.anvilcraft.tofusthinking.inventory.SimpleNumberConfigMenu;
import dev.anvilcraft.tofusthinking.inventory.TofuAnvilMenu;
import net.minecraft.client.gui.screens.inventory.AnvilScreen;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.inventory.AnvilMenu;
import net.minecraft.world.inventory.ChestMenu;

import static dev.anvilcraft.tofusthinking.AnvilCraftTofusThinking.REGISTRUM;

public class AddonMenuTypes {
    public static void register() {
    }
    public static final MenuEntry<SimpleNumberConfigMenu> SIMPLE_NUMBER_CONFIG = REGISTRUM
            .menu(
                    "simple_number_config",
                    (menuType, containerId, inventory) -> new SimpleNumberConfigMenu(menuType, containerId),
                    () -> SimpleNumberConfigScreen::new
            ).register();
    public static final MenuEntry<AnvilMenu> TOFU_ANVIL = REGISTRUM
            .menu(
                    "tofu_anvil",
                    (menuType, containerId, inventory) -> new TofuAnvilMenu(containerId,inventory),
                    () -> AnvilScreen::new
            ).register();
    public static final MenuEntry<ChestMenu> ENDER_CHARM_ENDER_CHEST = REGISTRUM
            .menu(
                    "ender_charm_ender_chest",
                    (menuType, containerId, inventory) -> new ChestMenu(
                            menuType,
                            containerId,
                            inventory,
                            inventory.player instanceof ServerPlayer serverPlayer
                                    ? serverPlayer.getEnderChestInventory()
                                    : new SimpleContainer(27),
                            3
                    ),
                    () -> EnderCharmChestScreen::new
            ).register();
    public static final MenuEntry<ChestMenu> ENDER_CHARM_DEEPER_CHEST = REGISTRUM
            .menu(
                    "ender_charm_deeper_chest",
                    (menuType, containerId, inventory) -> new ChestMenu(
                            menuType,
                            containerId,
                            inventory,
                            inventory.player instanceof ServerPlayer serverPlayer
                                    ? DeeperEnderChest.get(serverPlayer)
                                    : new SimpleContainer(DeeperEnderChest.SIZE),
                            6
                    ),
                    () -> EnderCharmChestScreen::new
            ).register();
}
