package com.knightlypixels.goldencompassmod.components;

import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModDataComponents {

    public static final DeferredRegister.DataComponents REGISTRAR = DeferredRegister.createDataComponents(Registries.DATA_COMPONENT_TYPE, "goldencompassmod");

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<GoldenCompassComponent>>
            GOLDEN_COMPASS_DATA = REGISTRAR.registerComponentType("golden_compass_data", builder -> builder.persistent(GoldenCompassComponent.CODEC));

    public static void register(IEventBus eventBus) {REGISTRAR.register(eventBus);}
}