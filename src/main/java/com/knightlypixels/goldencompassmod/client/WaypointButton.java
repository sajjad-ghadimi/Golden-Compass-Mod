package com.knightlypixels.goldencompassmod.client;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.network.chat.Component;
import com.knightlypixels.goldencompassmod.waypoint.Waypoint;

public class WaypointButton extends Button {

    private final String waypointName;
    private final String distance;


    public WaypointButton(int x, int y, int z, int height, String waypointName, Waypoint coordinates, String distance, OnPress onPress) {
        super(x, y, z, height,
                Component.empty(),
                onPress,
                DEFAULT_NARRATION
        );

        this.waypointName = waypointName;
        this.distance = distance;
    }


    @Override
    public void renderWidget(
            GuiGraphics guiGraphics,
            int mouseX,
            int mouseY,
            float partialTick
    ) {


    }

}