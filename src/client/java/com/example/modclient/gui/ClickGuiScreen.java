package com.example.modclient.gui;

import com.example.modclient.ModClientEntrypoint;
import com.example.modclient.module.Module;
import com.example.modclient.module.ModuleManager;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;

import java.util.Collections;
import java.util.List;

public class ClickGuiScreen extends Screen {
    private static final int PANEL_X = 36;
    private static final int PANEL_Y = 36;
    private static final int PANEL_W = 180;
    private static final int ITEM_H = 22;

    public ClickGuiScreen() {
        super(Component.literal("ClickGUI"));
    }

    private List<Module> getModules() {
        ModuleManager manager = ModClientEntrypoint.getModuleManager();
        if (manager == null) {
            return Collections.emptyList();
        }
        return manager.getModules();
    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        guiGraphics.fill(0, 0, this.width, this.height, 0x88000000);
        guiGraphics.fill(PANEL_X, PANEL_Y - 20, PANEL_X + PANEL_W, PANEL_Y, 0xFF1A1D24);
        guiGraphics.drawString(this.font, "Modules", PANEL_X + 8, PANEL_Y - 14, 0xFFFFFFFF, false);

        List<Module> modules = getModules();
        for (int i = 0; i < modules.size(); i++) {
            Module module = modules.get(i);
            int y = PANEL_Y + (i * ITEM_H);
            boolean hovered = mouseX >= PANEL_X && mouseX <= PANEL_X + PANEL_W
                    && mouseY >= y && mouseY <= y + ITEM_H - 2;

            int color = module.isEnabled()
                    ? (hovered ? 0xDD388E3C : 0xCC2E7D32)
                    : (hovered ? 0xDD3A404D : 0xCC262A34);

            guiGraphics.fill(PANEL_X, y, PANEL_X + PANEL_W, y + ITEM_H - 2, color);
            guiGraphics.drawString(this.font, module.getName(), PANEL_X + 8, y + 6, 0xFFFFFFFF, false);
        }

        super.render(guiGraphics, mouseX, mouseY, partialTick);
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
        double mouseX = event.x();
        double mouseY = event.y();
        List<Module> modules = getModules();

        for (int i = 0; i < modules.size(); i++) {
            int y = PANEL_Y + (i * ITEM_H);
            if (mouseX >= PANEL_X && mouseX <= PANEL_X + PANEL_W
                    && mouseY >= y && mouseY <= y + ITEM_H - 2) {
                modules.get(i).toggle();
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
