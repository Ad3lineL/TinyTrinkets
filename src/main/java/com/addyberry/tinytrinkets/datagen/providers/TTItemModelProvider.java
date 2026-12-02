package com.addyberry.tinytrinkets.datagen.providers;

import com.addyberry.tinytrinkets.TinyTrinkets;
import com.addyberry.tinytrinkets.core.registry.TTItems;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.client.model.generators.ItemModelBuilder;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredItem;

public class TTItemModelProvider extends ItemModelProvider {
    public TTItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, TinyTrinkets.MODID, existingFileHelper);
    }
    @Override
    protected void registerModels() {

        this.basicItem(TTItems.FOSSILIZED_EGG);
        this.basicItem(TTItems.CURSED_CHALICE);
        this.basicItem(TTItems.STRAW_HAT);

    }


    public ItemModelBuilder basicItem(DeferredItem<? extends Item> item) {
        return super.basicItem(item.get());
    }
}
