package dev.zxcsoftina.glass;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.HudElementRegistry;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Identifier;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;

/** Standalone visual add-on. It does not modify the original client's menu or automate combat. */
public final class ZxcSoftinaGlassClient implements ClientModInitializer {
    private static final Identifier HUD_ID = Identifier.of("zxcsoftina_glass", "liquid_glass_hud");
    private static final int PANEL = 0xA91A2233;
    private static final int PANEL_INNER = 0x6BFFFFFF;
    private static final int BORDER = 0x70DDEBFF;
    private static final int WHITE = 0xFFF4F8FF;
    private static final int MUTED = 0xFFB8C6D9;

    @Override
    public void onInitializeClient() {
        HudElementRegistry.addLast(HUD_ID, (context, tickCounter) -> render(context));
    }

    private static void render(DrawContext ctx) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null || client.options.hudHidden) return;

        int x = 12, y = 12, w = 166, h = 54;
        glassPanel(ctx, x, y, w, h);
        ctx.drawText(client.textRenderer, "zxcSOFTINA  /  GLASS", x + 10, y + 8, WHITE, false);
        ctx.drawText(client.textRenderer, "XYZ  " + fmt(client.player.getX()) + "  " + fmt(client.player.getY()) + "  " + fmt(client.player.getZ()), x + 10, y + 24, MUTED, false);
        ctx.drawText(client.textRenderer, "FPS  " + client.getCurrentFps(), x + 10, y + 39, 0xFF9FE8D5, false);

        HitResult hit = client.crosshairTarget;
        if (hit instanceof EntityHitResult entityHit && entityHit.getEntity() instanceof LivingEntity target) {
            drawTarget(ctx, client, target);
        }
    }

    private static void drawTarget(DrawContext ctx, MinecraftClient client, LivingEntity target) {
        int w = 190, h = 66;
        int x = (client.getWindow().getScaledWidth() - w) / 2;
        int y = client.getWindow().getScaledHeight() - 94;
        glassPanel(ctx, x, y, w, h);
        String name = target.getName().getString();
        if (name.length() > 22) name = name.substring(0, 22) + "…";
        ctx.drawText(client.textRenderer, "TARGET  /  TRAINING INFO", x + 10, y + 8, WHITE, false);
        ctx.drawText(client.textRenderer, name, x + 10, y + 25, 0xFFB9D9FF, false);
        double distance = client.player == null ? 0 : client.player.distanceTo(target);
        ctx.drawText(client.textRenderer, String.format(java.util.Locale.ROOT, "HP %.1f / %.1f   DIST %.1fm", target.getHealth(), target.getMaxHealth(), distance), x + 10, y + 43, MUTED, false);
        int barX = x + 10, barY = y + 57, barW = w - 20;
        ctx.fill(barX, barY, barX + barW, barY + 3, 0x663B4A60);
        float ratio = target.getMaxHealth() <= 0 ? 0 : Math.max(0, Math.min(1, target.getHealth() / target.getMaxHealth()));
        ctx.fill(barX, barY, barX + Math.round(barW * ratio), barY + 3, 0xFF79D9B8);
    }

    private static void glassPanel(DrawContext ctx, int x, int y, int w, int h) {
        ctx.fill(x, y, x + w, y + h, PANEL);
        ctx.fill(x + 1, y + 1, x + w - 1, y + 2, PANEL_INNER);
        ctx.fill(x, y, x + w, y + 1, BORDER);
        ctx.fill(x, y + h - 1, x + w, y + h, 0x5597B7D8);
        ctx.fill(x, y, x + 1, y + h, 0x5597B7D8);
        ctx.fill(x + w - 1, y, x + w, y + h, 0x5597B7D8);
    }

    private static String fmt(double value) { return String.format(java.util.Locale.ROOT, "%.1f", value); }
}
