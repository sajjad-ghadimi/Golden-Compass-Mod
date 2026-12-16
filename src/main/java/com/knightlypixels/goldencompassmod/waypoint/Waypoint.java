package com.knightlypixels.goldencompassmod.waypoint;

import net.minecraft.core.GlobalPos;

public record Waypoint(
        String name,
        GlobalPos position
) {}
