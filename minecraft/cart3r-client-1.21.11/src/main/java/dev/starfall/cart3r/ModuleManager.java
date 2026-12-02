package dev.starfall.cart3r;

import java.util.ArrayList;
import java.util.List;

public final class ModuleManager {
    private static final List<ClientModule> MODULES = new ArrayList<>();

    private ModuleManager() {}

    public static void initialize() {
        if (!MODULES.isEmpty()) return;

        register("FPS Counter", "Show the current frame rate", ModuleCategory.VISUALS);
        register("Coordinates", "Show your current position", ModuleCategory.VISUALS);
        register("Armor HUD", "Show equipped armor status", ModuleCategory.VISUALS);
        register("Keystrokes", "Show pressed movement keys", ModuleCategory.VISUALS);
        register("Sprint Toggle", "Sprint accessibility preference", ModuleCategory.MOVEMENT);
        register("Toggle Sneak", "Sneak accessibility preference", ModuleCategory.MOVEMENT);
        register("Player Information", "Show local player information", ModuleCategory.PLAYER);
        register("Notifications", "Show client-side notifications", ModuleCategory.UTILITY);
        register("Profiles", "Manage local interface profiles", ModuleCategory.SETTINGS);
        register("Mirror Layout", "Mirror the menu panel layout", ModuleCategory.SETTINGS);
    }

    private static void register(String name, String description, ModuleCategory category) {
        MODULES.add(new ClientModule(name, description, category));
    }

    public static List<ClientModule> all() {
        return List.copyOf(MODULES);
    }

    public static List<ClientModule> byCategory(ModuleCategory category) {
        return MODULES.stream().filter(module -> module.category() == category).toList();
    }
}
