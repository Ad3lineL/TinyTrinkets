package com.addyberry.tinytrinkets.core.registry;

import com.addyberry.tinytrinkets.TinyTrinkets;
import com.addyberry.tinytrinkets.common.block.*;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CakeBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.EnumMap;
import java.util.Map;
import java.util.function.Supplier;

public class TTBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(TinyTrinkets.MODID);
    public static final DeferredRegister.Items BLOCK_ITEMS = DeferredRegister.createItems(TinyTrinkets.MODID);

    public static final DeferredBlock<Block> AMETHYST_GEODE = registerBlock("amethyst_geode", () -> new GeodeBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SMOOTH_BASALT).noOcclusion()));
    public static final DeferredBlock<Block> SUNDIAL = registerBlock("sundial", () -> new SundialBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STONECUTTER).noOcclusion()));
    public static final DeferredBlock<Block> UNUSUAL_CAKE = registerBlock("unusual_cake", () -> new UnusualCakeBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CAKE)));
    public static final DeferredBlock<Block> UNUSUAL_CHERRY = registerBlock("unusual_cherry", () -> new UnusualCherryBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CAKE)));
    public static final DeferredBlock<Block> BRAIN_IN_A_JAR = registerBlock("brain_in_a_jar", () -> new BrainBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS)));
    public static final DeferredBlock<Block> FOSSILIZED_EGG = registerBlockNoItem("fossilized_egg", () -> new FossilizedEggBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).noOcclusion()));
    public static final DeferredBlock<Block> CURSED_CHALICE = registerBlockNoItem("cursed_chalice", () -> new CursedChaliceBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).noOcclusion().lightLevel(state -> 3)));
    public static final DeferredBlock<Block> DEPLETER = registerBlock("depleter", () -> new DepleterBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.REPEATER)));

    public static <T extends Block> DeferredBlock<T> registerBlock(String name, final Supplier<T> supplier) {
        DeferredBlock<T> block = BLOCKS.register(name, supplier);
        TTBlocks.BLOCK_ITEMS.registerSimpleBlockItem(name, block);
        return block;
    }

    public static <T extends Block> DeferredBlock<T> registerBlockNoItem(String name, final Supplier<T> supplier) {
        return BLOCKS.register(name, supplier);
    }

    public static void register(IEventBus eventBus) {

        BLOCKS.register(eventBus);
        BLOCK_ITEMS.register(eventBus);
    }
}
