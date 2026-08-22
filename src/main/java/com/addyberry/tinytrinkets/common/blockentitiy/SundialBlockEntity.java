package com.addyberry.tinytrinkets.common.blockentitiy;

import com.addyberry.tinytrinkets.core.registry.TTBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

public class SundialBlockEntity extends BlockEntity {
    public SundialBlockEntity(BlockPos pos, BlockState blockState) {
        super(TTBlockEntities.SUNDIAL.get(), pos, blockState);
    }
}
