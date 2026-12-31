package dev.hades.client.module;

public final class ClientModule {
    private final String name;
    private boolean enabled;

    public ClientModule(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public void toggle() {
        enabled = !enabled;
    }
}
