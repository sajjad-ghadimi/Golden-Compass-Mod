package com.knightlypixels.goldencompassmod.client;

import net.minecraft.client.Minecraft;
import net.minecraft.world.item.ItemStack;

public class GoldenCompassScreenOpener {

    public static void open(ItemStack compassStack) {
        Minecraft.getInstance().setScreen(new GoldenCompassScreen(compassStack));
    }
}