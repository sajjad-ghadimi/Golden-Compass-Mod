package com.knightlypixels.goldencompassmod.items;

import com.knightlypixels.goldencompassmod.GoldenCompassMod;
import com.knightlypixels.goldencompassmod.components.GoldenCompassComponent;
import com.knightlypixels.goldencompassmod.components.ModDataComponents;
import com.knightlypixels.goldencompassmod.items.custom.GoldenCompassItem;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {

    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(GoldenCompassMod.MODID);

    public static final DeferredItem<Item> GOLDEN_COMPASS = ITEMS.register("golden_compass",
            () -> new GoldenCompassItem(new Item.Properties().component(
                    ModDataComponents.GOLDEN_COMPASS_DATA.get(),
                    GoldenCompassComponent.EMPTY
            ).stacksTo(1)));

    public static void register(IEventBus eventBus){
        ITEMS.register(eventBus);
    }
}
