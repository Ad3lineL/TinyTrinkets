package com.addyberry.tinytrinkets.datagen.providers;

import com.addyberry.tinytrinkets.TinyTrinkets;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.client.model.generators.ModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

import static com.addyberry.tinytrinkets.core.registry.TTBlocks.*;

public class TTBlockStateProvider extends BlockStateProvider {
    public TTBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, TinyTrinkets.MODID, exFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        this.simpleBlockItem(AMETHYST_GEODE.get(), this.models().getExistingFile(this.modLoc(ModelProvider.BLOCK_FOLDER + "/amethyst_geode_north")));
        this.simpleBlockWithItem(SUNDIAL.get(), this.models().getExistingFile(this.modLoc(ModelProvider.BLOCK_FOLDER + "/sundial")));
        this.flatBlockItem(UNUSUAL_CAKE.get());
        this.flatBlockItem(UNUSUAL_CHERRY.get());
        this.flatBlockItem(BRAIN_IN_A_JAR.get());
        this.simpleBlock(FOSSILIZED_EGG.get(), this.models().getExistingFile(this.modLoc(ModelProvider.BLOCK_FOLDER + "/fossilized_egg")));
        this.simpleBlock(CURSED_CHALICE.get(), this.models().getExistingFile(this.modLoc(ModelProvider.BLOCK_FOLDER + "/cursed_chalice")));
        this.flatBlockItem(DEPLETER.get());
    }

    public void flatBlockItem(Block block) {
        this.flatBlockItem(block, this.modLoc( "item/" + name(block)));
    }

    public void flatBlockItem(Block block, ResourceLocation texture) {
        this.itemModels().getBuilder(key(block).getPath())
                .parent(new ModelFile.UncheckedModelFile("item/generated"))
                .texture("layer0", texture);
    }

    private String name(Block block) {
        return key(block).getPath();
    }

    private ResourceLocation key(Block block) {
        return BuiltInRegistries.BLOCK.getKey(block);
    }
}
