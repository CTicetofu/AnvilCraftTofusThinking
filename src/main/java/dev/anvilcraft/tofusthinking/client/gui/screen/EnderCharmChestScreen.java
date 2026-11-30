package dev.anvilcraft.tofusthinking.client.gui.screen;

import dev.anvilcraft.tofusthinking.network.toServer.OpenEnderCharmPacket;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.ContainerScreen;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.HoverEvent;
import net.minecraft.network.chat.Style;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.ChestMenu;
import org.jspecify.annotations.NonNull;

public class EnderCharmChestScreen extends ContainerScreen {
    private static final String SWITCH_CLICK_VALUE = "anvilcraft_tofus_thinking:switch_ender_chest";

    private final Component switchComponent;

    public EnderCharmChestScreen(ChestMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
        this.switchComponent = title.plainCopy().withStyle(Style.EMPTY
                .withClickEvent(new ClickEvent(ClickEvent.Action.RUN_COMMAND, SWITCH_CLICK_VALUE))
                .withHoverEvent(new HoverEvent(
                        HoverEvent.Action.SHOW_TEXT,
                        Component.translatable("container.anvilcraft_tofus_thinking.ender_charm.switch.hover")
                )));
    }

    @Override
    public void render(@NonNull GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        super.render(guiGraphics, mouseX, mouseY, partialTick);
        Style style = getSwitchStyleAt(mouseX, mouseY);
        if (style != null) {
            guiGraphics.renderComponentHoverEffect(this.font, style, mouseX, mouseY);
        }
    }

    @Override
    protected void renderLabels(GuiGraphics guiGraphics, int mouseX, int mouseY) {
        guiGraphics.drawString(
                this.font,
                this.switchComponent,
                this.titleLabelX,
                this.titleLabelY,
                4210752,
                false
        );
        guiGraphics.drawString(
                this.font,
                this.playerInventoryTitle,
                this.inventoryLabelX,
                this.inventoryLabelY,
                4210752,
                false
        );
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button == 0) {
            Style style = getSwitchStyleAt(mouseX, mouseY);
            if (style != null
                    && style.getClickEvent() != null
                    && SWITCH_CLICK_VALUE.equals(style.getClickEvent().getValue())) {
                OpenEnderCharmPacket.sendToServer();
                return true;
            }
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    private Style getSwitchStyleAt(double mouseX, double mouseY) {
        int x = (int) mouseX - this.leftPos - this.titleLabelX;
        int y = (int) mouseY - this.topPos - this.titleLabelY;
        if (x >= 0 && y >= 0 && x < this.font.width(this.switchComponent) && y < this.font.lineHeight) {
            return this.switchComponent.getStyle();
        }
        return null;
    }
}
