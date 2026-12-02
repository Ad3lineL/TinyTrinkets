package com.addyberry.tinytrinkets.core.registry;

import com.addyberry.tinytrinkets.TinyTrinkets;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

@EventBusSubscriber(modid = TinyTrinkets.MODID)
public class TTCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, TinyTrinkets.MODID);
    @SubscribeEvent
    public static void addCreative(BuildCreativeModeTabContentsEvent event) {
        /*
        if(event.getTabKey() == CreativeModeTabs.NATURAL_BLOCKS) {
            event.accept(TTBlocks.AMETHYST_GEODE);
        } else if (event.getTabKey() == CreativeModeTabs.REDSTONE_BLOCKS) {
            event.accept(TTBlocks.SUNDIAL);
            event.accept(TTBlocks.BRAIN_IN_A_JAR);
        }
        */
    }

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> TINY_TRINKETS = CREATIVE_MODE_TABS.register("tiny_trinkets", () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.tinytrinkets"))
            .withTabsBefore(CreativeModeTabs.COMBAT)
            .icon(() -> TTBlocks.BRAIN_IN_A_JAR.asItem().getDefaultInstance())
            .displayItems((parameters, output) -> {
                output.accept(TTBlocks.AMETHYST_GEODE.get());
                output.accept(TTBlocks.SUNDIAL.get());
                output.accept(TTBlocks.UNUSUAL_CAKE.get());
                output.accept(TTBlocks.UNUSUAL_CHERRY.get());
                output.accept(TTBlocks.BRAIN_IN_A_JAR.get());
                output.accept(TTItems.FOSSILIZED_EGG.get());
                output.accept(TTItems.STRAW_HAT.get());
                output.accept(TTItems.CURSED_CHALICE.get());
                output.accept(TTBlocks.DEPLETER.get());
            }).build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
