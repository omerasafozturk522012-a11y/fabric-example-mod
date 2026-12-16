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
    private static final int PANEL_X = 40;
    private static final int PANEL_Y = 40;
    private static final int PANEL_W = 190;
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

        guiGraphics.fill(PANEL_X, PANEL_Y - 20, PANEL_X + PANEL_W, PANEL_Y, 0xFF1E2229);
        guiGraphics.drawString(this.font, "Moduller", PANEL_X + 8, PANEL_Y - 14, 0xFFFFFFFF, false);

        List<Module> modules = getModules();
        for (int i = 0; i < modules.size(); i++) {
            Module module = modules.get(i);
            int y = PANEL_Y + (i * ITEM_H);
            int bgColor = module.isEnabled() ? 0xCC2E7D32 : 0xCC2B303A;

            guiGraphics.fill(PANEL_X, y, PANEL_X + PANEL_W, y + ITEM_H - 2, bgColor);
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
            if (mouseX >= PANEL_X && mouseX <= PANEL_X + PANEL_W && mouseY >= y && mouseY <= y + ITEM_H - 2) {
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
