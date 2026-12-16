package com.knightlypixels.goldencompassmod.item;

import com.knightlypixels.goldencompassmod.GoldenCompassMod;
import com.knightlypixels.goldencompassmod.item.custom.GoldenCompassItem;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {

    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(GoldenCompassMod.MODID);

    public static final DeferredItem<Item> GOLDEN_COMPASS = ITEMS.register("golden_compass",
            () -> new GoldenCompassItem(new Item.Properties()));

    public static void register(IEventBus eventBus){
        ITEMS.register(eventBus);
    }
}
