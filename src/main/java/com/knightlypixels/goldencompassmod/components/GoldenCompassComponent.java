package com.knightlypixels.goldencompassmod.components;

import com.knightlypixels.goldencompassmod.waypoint.Waypoint;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import java.util.List;

public record GoldenCompassComponent(List<Waypoint> overworldWaypoints, List<Waypoint> netherWaypoints, List<Waypoint> endWaypoints) {

    public static final GoldenCompassComponent EMPTY =
            new GoldenCompassComponent(List.of(), List.of(), List.of());

    public static final Codec<GoldenCompassComponent> CODEC =
            RecordCodecBuilder.create(instance -> instance.group(

                    Waypoint.CODEC.listOf()
                            .fieldOf("overworld_waypoints")
                            .forGetter(GoldenCompassComponent::overworldWaypoints),

                    Waypoint.CODEC.listOf()
                            .fieldOf("nether_waypoints")
                            .forGetter(GoldenCompassComponent::netherWaypoints),

                    Waypoint.CODEC.listOf()
                            .fieldOf("end_waypoints")
                            .forGetter(GoldenCompassComponent::endWaypoints)

            ).apply(instance, GoldenCompassComponent::new));

    public GoldenCompassComponent {
        overworldWaypoints = List.copyOf(overworldWaypoints);
        netherWaypoints = List.copyOf(netherWaypoints);
        endWaypoints = List.copyOf(endWaypoints);
    }

    public List<Waypoint> getOverworldList(){
        return overworldWaypoints;
    }

    public List<Waypoint> getNetherList(){
        return netherWaypoints;
    }

    public List<Waypoint> getEndList(){
        return endWaypoints;
    }

    public void addToOverworldList(Waypoint waypoint){
        overworldWaypoints.add(waypoint);
    }

    public void addToNetherList(Waypoint waypoint){
        netherWaypoints.add(waypoint);
    }

    public void addToEndList(Waypoint waypoint){
        endWaypoints.add(waypoint);
    }
}