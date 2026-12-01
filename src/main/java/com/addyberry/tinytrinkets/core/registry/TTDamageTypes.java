package com.addyberry.tinytrinkets.core.registry;

import com.addyberry.tinytrinkets.TinyTrinkets;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageType;

public class TTDamageTypes {

    public static final ResourceKey<DamageType> ROCK_HIT = registerDamageType("rock_hit");

    public static DamageSource getSimpleDamageSource(net.minecraft.world.level.Level level, ResourceKey<DamageType> type) {
        return new DamageSource(level.registryAccess().registry(Registries.DAMAGE_TYPE).orElseThrow().getHolderOrThrow(type));
    }

    private static ResourceKey<DamageType> registerDamageType(String name) {
        return ResourceKey.create(Registries.DAMAGE_TYPE, TinyTrinkets.location(name));
    }
}
