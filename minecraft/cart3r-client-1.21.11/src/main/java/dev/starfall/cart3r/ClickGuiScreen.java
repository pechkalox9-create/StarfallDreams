package dev.starfall.cart3r;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;

import java.util.List;

public final class ClickGuiScreen extends Screen {
    private static final int PANEL_WIDTH = 470;
    private static final int PANEL_HEIGHT = 292;
    private static final int BLACK = 0xFF080808;
    private static final int PANEL = 0xFF121212;
    private static final int PANEL_ALT = 0xFF191316;
    private static final int RED = 0xFFE32636;
    private static final int WHITE = 0xFFF4F4F4;
    private static final int MUTED = 0xFF999196;

    private ModuleCategory selected = ModuleCategory.VISUALS;

    public ClickGuiScreen() {
        super(Component.literal("CART3R CLIENT"));
    }

    private int left() {
        return (this.width - PANEL_WIDTH) / 2;
    }

    private int top() {
        return (this.height - PANEL_HEIGHT) / 2;
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        graphics.fill(0, 0, this.width, this.height, 0xB8000000);

        int x = left();
        int y = top();

        graphics.fill(x, y, x + PANEL_WIDTH, y + PANEL_HEIGHT, BLACK);
        graphics.fill(x, y, x + PANEL_WIDTH, y + 3, RED);
        graphics.fill(x, y + 3, x + PANEL_WIDTH, y + 42, PANEL);

        graphics.drawString(this.font, Component.literal("CART3R CLIENT"), x + 15, y + 15, RED);
        graphics.drawString(this.font, Component.literal("1.21.11  /  FABRIC"), x + PANEL_WIDTH - 122, y + 15, MUTED);

        graphics.fill(x + 10, y + 52, x + 133, y + PANEL_HEIGHT - 12, PANEL);

        int categoryY = y + 65;
        for (ModuleCategory category : ModuleCategory.values()) {
            boolean active = category == selected;
            if (active) {
                graphics.fill(x + 10, categoryY - 7, x + 133, categoryY + 19, PANEL_ALT);
                graphics.fill(x + 10, categoryY - 7, x + 13, categoryY + 19, RED);
            }
            graphics.drawString(this.font, Component.literal(category.name()), x + 21, categoryY, active ? RED : MUTED);
            categoryY += 38;
        }

        List<ClientModule> modules = ModuleManager.byCategory(selected);
        int rowY = y + 54;
        for (ClientModule module : modules) {
            int rowX = x + 145;
            int rowRight = x + PANEL_WIDTH - 12;
            graphics.fill(rowX, rowY, rowRight, rowY + 43, PANEL);

            graphics.drawString(this.font, Component.literal(module.name()), rowX + 11, rowY + 8, WHITE);
            graphics.drawString(this.font, Component.literal(module.description()), rowX + 11, rowY + 24, MUTED);

            int toggleColor = module.enabled() ? RED : 0xFF555055;
            graphics.fill(rowRight - 43, rowY + 14, rowRight - 13, rowY + 29, toggleColor);
            graphics.drawString(this.font, Component.literal(module.enabled() ? "ON" : "OFF"),
                    rowRight - 38, rowY + 17, WHITE);
            rowY += 49;
        }

        graphics.drawString(this.font, Component.literal("RIGHT SHIFT  •  CLOSE MENU"),
                x + 15, y + PANEL_HEIGHT - 22, MUTED);

        super.render(graphics, mouseX, mouseY, partialTick);
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
        double mouseX = event.x();
        double mouseY = event.y();

        if (event.button() != 0) {
            return super.mouseClicked(event, doubleClick);
        }

        int x = left();
        int y = top();

        int categoryY = y + 58;
        for (ModuleCategory category : ModuleCategory.values()) {
            if (inside(mouseX, mouseY, x + 10, categoryY, x + 133, categoryY + 26)) {
                selected = category;
                return true;
            }
            categoryY += 38;
        }

        int rowY = y + 54;
        for (ClientModule module : ModuleManager.byCategory(selected)) {
            if (inside(mouseX, mouseY, x + 145, rowY, x + PANEL_WIDTH - 12, rowY + 43)) {
                module.toggle();
                return true;
            }
            rowY += 49;
        }

        return true;
    }

    private boolean inside(double mouseX, double mouseY, int left, int top, int right, int bottom) {
        return mouseX >= left && mouseX <= right && mouseY >= top && mouseY <= bottom;
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
