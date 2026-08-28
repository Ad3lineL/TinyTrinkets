package com.addyberry.tinytrinkets.core.registry;

import com.addyberry.tinytrinkets.TinyTrinkets;
import net.minecraft.Util;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.EnumMap;
import java.util.List;
import java.util.function.Supplier;

public class TTArmorMaterials {
    public static final DeferredRegister<ArmorMaterial> ARMOR_MATERIALS = DeferredRegister.create(Registries.ARMOR_MATERIAL, TinyTrinkets.MODID);

    /*
    public static final Holder<ArmorMaterial> STRAW_HAT = register(
            "straw_hat",
            ArmorItem.Type.HELMET,
            () -> 0,
            0,
            SoundEvents.ARMOR_EQUIP_LEATHER,
            () -> Ingredient.EMPTY,
            "straw_hat",
            () -> 0F,
            () -> 0F
    );
     */

    public static Holder<ArmorMaterial> register(String name, ArmorItem.Type armorType, Supplier<Integer> armorValue, int enchantmentValue, Holder<SoundEvent> soundEvent, Supplier<Ingredient> repairIngredient, String armorLayer, Supplier<Float> toughness, Supplier<Float> knockbackResistance) {
        return register(name, () -> new ArmorMaterial(
                Util.make(new EnumMap<>(ArmorItem.Type.class), map -> map.put(armorType, armorValue.get())), enchantmentValue, soundEvent, repairIngredient,
                List.of(
                        new ArmorMaterial.Layer(TinyTrinkets.location(armorLayer)),
                        new ArmorMaterial.Layer(TinyTrinkets.location(armorLayer), "_overlay", false)
                ), toughness.get(), knockbackResistance.get()
        ));
    }

    public static Holder<ArmorMaterial> register(String name, Supplier<ArmorMaterial> armorMaterial) {
        return ARMOR_MATERIALS.register(name, armorMaterial);
    }

    public static void register(IEventBus eventBus) {
        ARMOR_MATERIALS.register(eventBus);
    }
}
