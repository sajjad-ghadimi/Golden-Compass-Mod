package com.knightlypixels.goldencompassmod.client;

import com.knightlypixels.goldencompassmod.client.GoldenCompassScreen;
import net.minecraft.client.Minecraft;

public class GoldenCompassScreenOpener {

    public static void open() {
        Minecraft.getInstance().setScreen(new GoldenCompassScreen());
    }
}