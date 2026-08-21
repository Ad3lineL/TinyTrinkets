package com.addyberry.tinytrinkets.core.registry;

import com.addyberry.tinytrinkets.TinyTrinkets;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class TTItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(TinyTrinkets.MODID);





    public static <T extends Item> DeferredItem<T> registerItem(String name, final Supplier<T> supplier) {
        DeferredItem<T> item = ITEMS.register(name, supplier);
        return item;
    }

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
