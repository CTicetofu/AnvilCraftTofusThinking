package dev.anvilcraft.tofusthinking.attachment.magic;

import com.mojang.serialization.Codec;
import dev.anvilcraft.tofusthinking.init.AddonAttachments;
import dev.anvilcraft.tofusthinking.init.AddonMenuTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.item.ItemStack;

import java.util.ArrayList;
import java.util.List;

public class DeeperEnderChest extends SimpleContainer {
    public static final int SIZE = 54;
    public static final Component TITLE = Component.translatable("container.anvilcraft_tofus_thinking.deeper_ender_chest");
    public static final Codec<DeeperEnderChest> CODEC = ItemStack.OPTIONAL_CODEC.listOf()
            .xmap(DeeperEnderChest::fromItems, DeeperEnderChest::snapshot);

    public DeeperEnderChest() {
        super(SIZE);
    }

    public static DeeperEnderChest get(Player player) {
        return player.getData(AddonAttachments.DEEPER_ENDER_CHEST);
    }

    public static void open(ServerPlayer player) {
        DeeperEnderChest chest = get(player);
        if (player.containerMenu instanceof ChestMenu menu && menu.getContainer() == chest) return;
        AddonMenuTypes.ENDER_CHARM_DEEPER_CHEST.open(player, TITLE);
    }

    private static DeeperEnderChest fromItems(List<ItemStack> items) {
        DeeperEnderChest chest = new DeeperEnderChest();
        int count = Math.min(SIZE, items.size());
        for (int i = 0; i < count; i++) {
            ItemStack stack = items.get(i);
            if (!stack.isEmpty()) {
                chest.setItem(i, stack.copy());
            }
        }
        return chest;
    }

    private static List<ItemStack> snapshot(DeeperEnderChest chest) {
        List<ItemStack> items = new ArrayList<>(SIZE);
        for (int i = 0; i < SIZE; i++) {
            items.add(chest.getItem(i).copy());
        }
        return items;
    }
}
