package com.knightlypixels.goldencompassmod.client;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class GoldenCompassScreen extends Screen {

    private int selectedTab = 0;

    public GoldenCompassScreen() {
        super(Component.literal("Golden Compass"));
    }

    @Override
    protected void init() {
        int centerX = this.width / 2;

        this.addRenderableWidget(
                Button.builder(Component.literal("Overworld"), button -> {
                    selectedTab = 0;
                    refreshContent();
                }).bounds(centerX - 150, 40, 100, 20).build()
        );

        this.addRenderableWidget(
                Button.builder(Component.literal("Nether"), button -> {
                    selectedTab = 1;
                    refreshContent();
                }).bounds(centerX - 50, 40, 100, 20).build()
        );

        this.addRenderableWidget(
                Button.builder(Component.literal("End"), button -> {
                    selectedTab = 2;
                    refreshContent();
                }).bounds(centerX + 50, 40, 100, 20).build()
        );

        addContentButtons();
    }

    private void refreshContent() {
        clearWidgets();
        init();
    }

    private void addContentButtons() {

        int centerX = this.width / 2;

        switch (selectedTab) {

            case 0 -> {
                this.addRenderableWidget(
                        Button.builder(Component.literal("Add Waypoint"), button -> {
                            // Add Overworld Waypoint
                        }).bounds(centerX - 50, 100, 100, 20).build()
                );
            }

            case 1 -> {
                this.addRenderableWidget(
                        Button.builder(Component.literal("Add Waypoint"), button -> {
                            // Add Nether Waypoint
                        }).bounds(centerX - 50, 100, 100, 20).build()
                );
            }

            case 2 -> {
                this.addRenderableWidget(
                        Button.builder(Component.literal("Add Waypoint"), button -> {
                            // Add End Waypoint
                        }).bounds(centerX - 50, 100, 100, 20).build()
                );
            }
        }
    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {

        renderBackground(guiGraphics, mouseX, mouseY, partialTick);

        super.render(guiGraphics, mouseX, mouseY, partialTick);

        guiGraphics.drawCenteredString(
                this.font,
                "Golden Compass",
                this.width / 2,
                15,
                0xFFFFFF
        );
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
