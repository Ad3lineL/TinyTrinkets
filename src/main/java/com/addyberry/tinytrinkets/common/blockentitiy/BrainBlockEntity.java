package com.addyberry.tinytrinkets.common.blockentitiy;

import com.addyberry.tinytrinkets.core.registry.TTBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class BrainBlockEntity extends BlockEntity {
    public BrainBlockEntity(BlockPos pos, BlockState blockState) {
        super(TTBlockEntities.BRAIN_IN_A_JAR.get(), pos, blockState);
    }
}
