package com.addyberry.tinytrinkets.datagen.providers;

import com.addyberry.tinytrinkets.common.block.GeodeBlock;
import com.addyberry.tinytrinkets.common.block.GeodeShape;
import com.addyberry.tinytrinkets.common.block.UnusualCakeBlock;
import com.addyberry.tinytrinkets.core.registry.TTBlocks;
import net.minecraft.advancements.critereon.StatePropertiesPredicate;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.state.properties.SlabType;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.entries.LootPoolEntryContainer;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.predicates.LootItemBlockStatePropertyCondition;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;


import java.util.Set;

public class TTLootTableProvider extends BlockLootSubProvider {
    public TTLootTableProvider(HolderLookup.Provider registries) {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags(), registries);
    }

    @Override
    protected Iterable<Block> getKnownBlocks() {
        return TTBlocks.BLOCKS.getEntries().stream().map(Holder::value)::iterator;
    }

    @Override
    protected void generate() {
        for (Block block : this.getKnownBlocks()) {
            /*if (block instanceof GeodeBlock) {
                add(block, createGeodeItemTable(block));
            } else */if (block instanceof UnusualCakeBlock){
                dropSelf(block);
            } else {
                dropSelf(block);
            }
        }
    }

    /*
    protected LootTable.Builder createGeodeItemTable(Block block) {
        return LootTable.lootTable()
                .withPool(
                        LootPool.lootPool()
                                .setRolls(ConstantValue.exactly(1.0F))
                                .add(
                                        (LootPoolEntryContainer.Builder<?>)this.applyExplosionDecay(
                                                block,
                                                LootItem.lootTableItem(block)
                                                        .apply(
                                                                SetItemCountFunction.setCount(ConstantValue.exactly(2.0F))
                                                                        .when(
                                                                                LootItemBlockStatePropertyCondition.hasBlockStateProperties(block)
                                                                                        .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(GeodeBlock.SHAPE, GeodeShape.FULL))
                                                                        )
                                                        )
                                        )
                                )
                );
    }
    */
}
