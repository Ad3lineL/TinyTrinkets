package com.addyberry.tinytrinkets.datagen.providers;

import com.addyberry.tinytrinkets.TinyTrinkets;
import com.addyberry.tinytrinkets.core.registry.TTBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredHolder;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class TTBlockTagProvider extends BlockTagsProvider {
    public TTBlockTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, TinyTrinkets.MODID, existingFileHelper);
    }


    @Override
    protected void addTags(HolderLookup.Provider provider) {
        IntrinsicTagAppender<Block> pickaxeMinable = this.tag(BlockTags.MINEABLE_WITH_PICKAXE).replace(false);
        IntrinsicTagAppender<Block> axeMinable = this.tag(BlockTags.MINEABLE_WITH_AXE).replace(false);
        IntrinsicTagAppender<Block> shovelMinable = this.tag(BlockTags.MINEABLE_WITH_SHOVEL).replace(false);
        /*IntrinsicTagAppender<Block> hoeMinable = this.tag(BlockTags.MINEABLE_WITH_HOE).replace(false);
        IntrinsicTagAppender<Block> swordMinable = this.tag(BlockTags.SWORD_EFFICIENT).replace(false);*/

        for (DeferredHolder<Block, ? extends Block> block : TTBlocks.BLOCKS.getEntries()) {
            String name = block.getRegisteredName().toLowerCase();
            if (name.contains("dial") ||
                name.contains("fossilized") ||
                name.contains("geode")) {
                pickaxeMinable.add(block.get());
            }
        }
    }
}
