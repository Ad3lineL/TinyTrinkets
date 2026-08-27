package com.addyberry.tinytrinkets.core.registry;

import com.addyberry.tinytrinkets.TinyTrinkets;
import com.addyberry.tinytrinkets.common.blockentitiy.BrainBlockEntity;
import com.addyberry.tinytrinkets.common.blockentitiy.SundialBlockEntity;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class TTBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES = DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, TinyTrinkets.MODID);

    public static final Supplier<BlockEntityType<SundialBlockEntity>> SUNDIAL =
            BLOCK_ENTITIES.register("sundial", () ->
                    BlockEntityType.Builder.of(SundialBlockEntity::new, TTBlocks.SUNDIAL.get()).build(null));

    public static final Supplier<BlockEntityType<BrainBlockEntity>> BRAIN_IN_A_JAR =
            BLOCK_ENTITIES.register("brain_in_a_jar", () ->
                    BlockEntityType.Builder.of(BrainBlockEntity::new, TTBlocks.BRAIN_IN_A_JAR.get()).build(null));

    public static void register(IEventBus eventBus) {
        BLOCK_ENTITIES.register(eventBus);
    }
}
