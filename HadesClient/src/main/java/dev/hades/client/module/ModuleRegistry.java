package dev.hades.client.module;

import java.util.List;

public final class ModuleRegistry {
    private ModuleRegistry() {}

    // Starter toggles: these are UI placeholders until each feature is implemented.
    public static final List<ClientModule> MODULES = List.of(
            new ClientModule("FPS HUD"),
            new ClientModule("Keystrokes"),
            new ClientModule("CPS Counter"),
            new ClientModule("Armor HUD")
    );
}
