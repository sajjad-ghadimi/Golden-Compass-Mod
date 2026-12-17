package com.knightlypixels.goldencompassmod.waypoint;

import net.minecraft.world.level.Level;

import java.util.ArrayList;
import java.util.List;

public class WaypointManager {

    private final List<Waypoint> overworldWaypoints = new ArrayList<>();
    private final List<Waypoint> netherWaypoints = new ArrayList<>();
    private final List<Waypoint> endWaypoints = new ArrayList<>();

    public void addWaypoint(Waypoint waypoint) {

        if (waypoint.position().dimension() == Level.OVERWORLD) {

            overworldWaypoints.add(waypoint);

        } else if (waypoint.position().dimension() == Level.NETHER) {

            netherWaypoints.add(waypoint);

        } else if (waypoint.position().dimension() == Level.END) {

            endWaypoints.add(waypoint);

        }
    }

}
