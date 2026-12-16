package com.example.gui;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;

import java.util.ArrayList;
import java.util.List;

public class ClickGuiScreen extends Screen {
    private static final List<String> MODULE_NAMES = List.of("KillAura", "FpsBooster");
    private final List<Boolean> moduleStates = new ArrayList<>();

    public ClickGuiScreen() {
        super(Component.literal("ClickGUI"));
        for (int i = 0; i < MODULE_NAMES.size(); i++) {
            moduleStates.add(false);
        }
    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        guiGraphics.fill(0, 0, this.width, this.height, 0x88000000);

        int panelX = 40;
        int panelY = 40;
        int panelW = 180;
        int itemH = 22;

        guiGraphics.fill(panelX, panelY - 20, panelX + panelW, panelY, 0xFF1E2229);
        guiGraphics.drawString(this.font, "Moduller", panelX + 8, panelY - 14, 0xFFFFFFFF, false);

        for (int i = 0; i < MODULE_NAMES.size(); i++) {
            int y = panelY + (i * itemH);
            boolean active = moduleStates.get(i);
            int bgColor = active ? 0xCC2E7D32 : 0xCC2B303A;

            guiGraphics.fill(panelX, y, panelX + panelW, y + itemH - 2, bgColor);
            guiGraphics.drawString(this.font, MODULE_NAMES.get(i), panelX + 8, y + 6, 0xFFFFFFFF, false);
        }

        super.render(guiGraphics, mouseX, mouseY, partialTick);
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
        int panelX = 40;
        int panelY = 40;
        int panelW = 180;
        int itemH = 22;

        double mouseX = event.x();
        double mouseY = event.y();

        for (int i = 0; i < MODULE_NAMES.size(); i++) {
            int y = panelY + (i * itemH);
            if (mouseX >= panelX && mouseX <= panelX + panelW && mouseY >= y && mouseY <= y + itemH - 2) {
                moduleStates.set(i, !moduleStates.get(i));
                return true;
            }
        }

        return super.mouseClicked(event, doubleClick);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
