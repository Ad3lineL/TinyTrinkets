package com.addyberry.tinytrinkets.core.registry;

import com.addyberry.tinytrinkets.TinyTrinkets;
import com.addyberry.tinytrinkets.client.renderer.StrawHatRenderer;
import com.addyberry.tinytrinkets.common.item.CursedChaliceItem;
import com.addyberry.tinytrinkets.common.item.FossilizedEggItem;
import com.addyberry.tinytrinkets.common.item.StrawHatItem;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.*;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.component.Unbreakable;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

@EventBusSubscriber(modid = TinyTrinkets.MODID, value = Dist.CLIENT)
public class TTItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(TinyTrinkets.MODID);


    public static final DeferredItem<Item> FOSSILIZED_EGG = registerItem("fossilized_egg", () ->  new FossilizedEggItem(TTBlocks.FOSSILIZED_EGG.get(), new Item.Properties().stacksTo(16)));
    public static final DeferredItem<Item> CURSED_CHALICE = registerItem("cursed_chalice", () ->  new CursedChaliceItem(TTBlocks.CURSED_CHALICE.get(), new Item.Properties().stacksTo(1)));


    public static final DeferredItem<Item> STRAW_HAT = registerItem("straw_hat",
            () -> new StrawHatItem(TTArmorMaterials.STRAW_HAT, ArmorItem.Type.HELMET, new Item.Properties()
            .durability(ArmorItem.Type.HELMET.getDurability(10))
            .rarity(Rarity.UNCOMMON)
            .component(DataComponents.UNBREAKABLE, new Unbreakable(false)
            )));

    public static <T extends Item> DeferredItem<T> registerItem(String name, final Supplier<T> supplier) {
        DeferredItem<T> item = ITEMS.register(name, supplier);
        return item;
    }

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }

    @SubscribeEvent
    public static void registerClientItemExtensions(RegisterClientExtensionsEvent event) {
        event.registerItem(new StrawHatRenderer(), STRAW_HAT);
    }
}
