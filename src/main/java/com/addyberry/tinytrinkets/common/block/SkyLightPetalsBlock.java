package com.addyberry.tinytrinkets.common.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.BushBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.level.block.state.properties.EnumProperty;

public class SkyLightPetalsBlock extends BushBlock {
    public static final MapCodec<SkyLightPetalsBlock> CODEC = simpleCodec(SkyLightPetalsBlock::new);
    public static final DirectionProperty FACING = BlockStateProperties.HORIZONTAL_FACING;
    public static final EnumProperty<PetalType>
            NORTHEAST = EnumProperty.create("northeast", PetalType.class),
            SOUTHEAST = EnumProperty.create("southeast", PetalType.class),
            SOUTHWEST = EnumProperty.create("southwest", PetalType.class),
            NORTHWEST = EnumProperty.create("northwest", PetalType.class);

    protected SkyLightPetalsBlock(Properties properties) {
        super(properties);
    }



    @Override
    public boolean canBeReplaced(BlockState state, BlockPlaceContext context) {
        return (!context.isSecondaryUseActive() && context.getItemInHand().is(this.asItem()) && partCount(state) > 4);
    }

    private static int partCount(BlockState state) {
        int count = 0;
        if (state.getValue(NORTHEAST) == PetalType.NONE) {count++;}
        if (state.getValue(SOUTHEAST) == PetalType.NONE) {count++;}
        if (state.getValue(SOUTHWEST) == PetalType.NONE) {count++;}
        if (state.getValue(NORTHWEST) == PetalType.NONE) {count++;}

        return count;
    }




    @Override
    protected MapCodec<? extends BushBlock> codec() {
        return CODEC;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING, NORTHEAST, SOUTHEAST, SOUTHWEST, NORTHWEST);
    }
}
