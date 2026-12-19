package com.knightlypixels.goldencompassmod.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.network.chat.Component;
import com.knightlypixels.goldencompassmod.waypoint.Waypoint;

public class WaypointButton extends Button {

    private final String waypointCoordinates;
    private final String waypointName;
    private final String distance;




    public WaypointButton(int x, int y, int z, int height, String waypointName, Waypoint coordinates, String distance, OnPress onPress) {
        super(x, y, z, height, Component.empty(), onPress, DEFAULT_NARRATION);
        this.waypointCoordinates = coordinates.position().pos().toShortString();

        this.waypointName = waypointName;
        this.distance = distance;
    }


    @Override
    public void renderWidget(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        Minecraft minecraft = Minecraft.getInstance();

        super.renderWidget(guiGraphics, mouseX, mouseY, partialTick);

        int centerX = this.getX() + this.getWidth() / 2;

        guiGraphics.drawCenteredString(minecraft.font, waypointName, centerX, this.getY() + 2, 0xFFFFFF);

        String details = waypointCoordinates + " | " + distance + " blocks";

        guiGraphics.drawCenteredString(minecraft.font, Component.literal(details), centerX, this.getY() + 12, 0xAAAAAA);
    }

}