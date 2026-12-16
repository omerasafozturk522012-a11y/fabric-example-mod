package com.example.gui;

import com.example.ModClientEntrypoint;
import com.example.module.Module;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

import java.util.List;

public class ClickGuiScreen extends Screen {
    public ClickGuiScreen() {
        super(Component.literal("ClickGUI"));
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

        if (ModClientEntrypoint.getModuleManager() != null) {
            List<Module> modules = ModClientEntrypoint.getModuleManager().getModules();
            for (int i = 0; i < modules.size(); i++) {
                Module module = modules.get(i);
                int y = panelY + (i * itemH);
                int bgColor = module.isEnabled() ? 0xCC2E7D32 : 0xCC2B303A;

                guiGraphics.fill(panelX, y, panelX + panelW, y + itemH - 2, bgColor);
                guiGraphics.drawString(this.font, module.getName(), panelX + 8, y + 6, 0xFFFFFFFF, false);
            }
        }

        super.render(guiGraphics, mouseX, mouseY, partialTick);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        int panelX = 40;
        int panelY = 40;
        int panelW = 180;
        int itemH = 22;

        if (ModClientEntrypoint.getModuleManager() != null) {
            List<Module> modules = ModClientEntrypoint.getModuleManager().getModules();
            for (int i = 0; i < modules.size(); i++) {
                int y = panelY + (i * itemH);
                if (mouseX >= panelX && mouseX <= panelX + panelW && mouseY >= y && mouseY <= y + itemH - 2) {
                    modules.get(i).toggle();
                    return true;
                }
            }
        }

        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
