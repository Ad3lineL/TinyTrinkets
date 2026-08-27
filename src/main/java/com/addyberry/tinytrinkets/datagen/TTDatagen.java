package com.addyberry.tinytrinkets.datagen;

import com.addyberry.tinytrinkets.TinyTrinkets;
import com.addyberry.tinytrinkets.datagen.providers.TTBlockStateProvider;
import com.addyberry.tinytrinkets.datagen.providers.TTBlockTagProvider;
import com.addyberry.tinytrinkets.datagen.providers.TTItemModelProvider;
import com.addyberry.tinytrinkets.datagen.providers.TTLootTableProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import java.util.Collections;
import java.util.List;
import java.util.concurrent.CompletableFuture;

@EventBusSubscriber(modid = TinyTrinkets.MODID)
public class TTDatagen {
    @SubscribeEvent
    public static void gatherData(GatherDataEvent event) {
        DataGenerator generator = event.getGenerator();
        PackOutput output = generator.getPackOutput();
        ExistingFileHelper existingFileHelper = event.getExistingFileHelper();
        CompletableFuture<HolderLookup.Provider> lookupProvider = event.getLookupProvider();

        generator.addProvider(event.includeServer(), new LootTableProvider(output, Collections.emptySet(),
                List.of(new LootTableProvider.SubProviderEntry(TTLootTableProvider::new, LootContextParamSets.BLOCK)), lookupProvider));
        TTBlockTagProvider blockTags = new TTBlockTagProvider(output, lookupProvider, existingFileHelper);
        generator.addProvider(true, blockTags);

        generator.addProvider(event.includeClient(), new TTBlockStateProvider(output, existingFileHelper));
        generator.addProvider(event.includeClient(), new TTItemModelProvider(output, existingFileHelper));

    }
}
