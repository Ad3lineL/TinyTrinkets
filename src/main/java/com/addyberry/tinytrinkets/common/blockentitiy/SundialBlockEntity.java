package com.addyberry.tinytrinkets.common.blockentitiy;

import com.addyberry.tinytrinkets.core.registry.TTBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

public class SundialBlockEntity extends BlockEntity {
    public boolean direction;
    public SundialBlockEntity(BlockPos pos, BlockState blockState) {
        super(TTBlockEntities.SUNDIAL.get(), pos, blockState);
        this.direction = false;
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.putBoolean("direction", direction);
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        direction = tag.getBoolean("direction");
    }
}
