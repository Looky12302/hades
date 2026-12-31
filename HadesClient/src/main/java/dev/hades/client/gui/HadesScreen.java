package dev.hades.client.gui;

import dev.hades.client.module.ModuleRegistry;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public final class HadesScreen extends Screen {
    public HadesScreen() {
        super(Component.literal("HADES CLIENT"));
    }

    @Override
    protected void init() {
        int panelWidth = 300;
        int left = (this.width - panelWidth) / 2;
        int top = (this.height - 230) / 2;

        int y = top + 65;
        for (var module : ModuleRegistry.MODULES) {
            addRenderableWidget(Button.builder(
                    Component.literal(module.getName() + ": " + (module.isEnabled() ? "ON" : "OFF")),
                    button -> {
                        module.toggle();
                        button.setMessage(Component.literal(
                                module.getName() + ": " + (module.isEnabled() ? "ON" : "OFF")
                        ));
                    }
            ).bounds(left + 25, y, panelWidth - 50, 20).build());
            y += 27;
        }

        addRenderableWidget(Button.builder(Component.literal("Close"), button -> onClose())
                .bounds(left + 25, top + 190, panelWidth - 50, 20).build());
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float delta) {
        this.renderBackground(graphics, mouseX, mouseY, delta);
        int panelWidth = 300;
        int panelHeight = 230;
        int left = (this.width - panelWidth) / 2;
        int top = (this.height - panelHeight) / 2;

        graphics.fill(left - 2, top - 2, left + panelWidth + 2, top + panelHeight + 2, 0xFF7657D6);
        graphics.fill(left, top, left + panelWidth, top + panelHeight, 0xF5101830);
        graphics.fill(left, top, left + panelWidth, top + 3, 0xFF38BDF8);
        graphics.drawCenteredString(this.font, Component.literal("H A D E S"),
                this.width / 2, top + 17, 0xFFB9A5FF);
        graphics.drawCenteredString(this.font, Component.literal("CLIENT  •  0.1.0"),
                this.width / 2, top + 35, 0xFF9CCBFF);

        super.render(graphics, mouseX, mouseY, delta);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
