package dev.starfall.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.Entity;
import net.minecraft.text.Text;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

import java.util.Locale;

public final class StarfallDreamsClient implements ClientModInitializer {
    private static final int WHITE = 0xFFFFFF;
    private static final int MUTED = 0xA8B5C7;
    private static final int ACCENT = 0x75D6C8;

    private KeyBinding toggleHudKey;
    private KeyBinding togglePracticeKey;
    private KeyBinding resetStatsKey;

    private boolean hudEnabled = true;
    private boolean practiceEnabled = true;
    private boolean attackWasDown;
    private long clickWindowStarted = System.currentTimeMillis();
    private int clicksInWindow;
    private int clicksPerSecond;
    private long totalClicks;

    @Override
    public void onInitializeClient() {
        toggleHudKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.starfalldreams.toggle_hud",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_F8,
                "category.starfalldreams"
        ));
        togglePracticeKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.starfalldreams.toggle_practice",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_F7,
                "category.starfalldreams"
        ));
        resetStatsKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.starfalldreams.reset_stats",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_F6,
                "category.starfalldreams"
        ));

        ClientTickEvents.END_CLIENT_TICK.register(this::onEndTick);
        HudRenderCallback.EVENT.register((drawContext, tickCounter) -> renderHud(drawContext));
    }

    private void onEndTick(MinecraftClient client) {
        while (toggleHudKey.wasPressed()) {
            hudEnabled = !hudEnabled;
        }
        while (togglePracticeKey.wasPressed()) {
            practiceEnabled = !practiceEnabled;
        }
        while (resetStatsKey.wasPressed()) {
            totalClicks = 0;
            clicksInWindow = 0;
            clicksPerSecond = 0;
            clickWindowStarted = System.currentTimeMillis();
        }

        if (client.player == null || client.world == null) {
            attackWasDown = false;
            return;
        }

        boolean attackDown = client.options.attackKey.isPressed();
        if (attackDown && !attackWasDown) {
            clicksInWindow++;
            totalClicks++;
        }
        attackWasDown = attackDown;

        long now = System.currentTimeMillis();
        if (now - clickWindowStarted >= 1_000L) {
            clicksPerSecond = clicksInWindow;
            clicksInWindow = 0;
            clickWindowStarted = now;
        }
    }

    private void renderHud(net.minecraft.client.gui.DrawContext context) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (!hudEnabled || client.player == null || client.world == null) {
            return;
        }

        int y = 8;
        context.drawTextWithShadow(client.textRenderer,
                Text.literal("StarfallDreams  |  1.21.1"), 8, y, ACCENT);
        y += 12;

        context.drawTextWithShadow(client.textRenderer,
                Text.literal("XYZ  " + String.format(Locale.ROOT, "%.1f  %.1f  %.1f",
                        client.player.getX(), client.player.getY(), client.player.getZ())),
                8, y, WHITE);
        y += 12;

        context.drawTextWithShadow(client.textRenderer,
                Text.literal("CPS  " + clicksPerSecond + "    Total clicks  " + totalClicks),
                8, y, MUTED);

        if (practiceEnabled && client.isInSingleplayer()) {
            renderPracticeInfo(context, client);
        }
    }

    private void renderPracticeInfo(net.minecraft.client.gui.DrawContext context, MinecraftClient client) {
        int x = 8;
        int y = 48;
        context.drawTextWithShadow(client.textRenderer,
                Text.literal("SINGLEPLAYER PRACTICE"), x, y, ACCENT);
        y += 12;

        context.drawTextWithShadow(client.textRenderer,
                Text.literal("Click rhythm: " + clicksPerSecond + " CPS"), x, y, WHITE);
        y += 12;

        HitResult hit = client.crosshairTarget;
        if (hit instanceof EntityHitResult entityHit && hit.getType() == HitResult.Type.ENTITY) {
            Entity target = entityHit.getEntity();
            if (target instanceof LivingEntity living) {
                String health = String.format(Locale.ROOT, "%.1f / %.1f",
                        living.getHealth(), living.getMaxHealth());
                String distance = String.format(Locale.ROOT, "%.1f blocks",
                        client.player.distanceTo(living));

                context.drawTextWithShadow(client.textRenderer,
                        Text.literal("Target: " + living.getName().getString()), x, y, WHITE);
                y += 12;
                context.drawTextWithShadow(client.textRenderer,
                        Text.literal("Health: " + health), x, y, WHITE);
                y += 12;
                context.drawTextWithShadow(client.textRenderer,
                        Text.literal("Distance: " + distance), x, y, WHITE);
            }
        } else {
            context.drawTextWithShadow(client.textRenderer,
                    Text.literal("Target: aim at a living entity"), x, y, MUTED);
        }
    }
}
