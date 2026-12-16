package com.knightlypixels.goldencompassmod.waypoint;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.GlobalPos;

public record Waypoint(String name, GlobalPos position) {

    public static final Codec<Waypoint> CODEC =
            RecordCodecBuilder.create(instance -> instance.group(
                    Codec.STRING.fieldOf("name").forGetter(Waypoint::name),
                    GlobalPos.CODEC.fieldOf("position").forGetter(Waypoint::position)
            ).apply(instance, Waypoint::new));

}