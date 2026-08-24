package com.addyberry.tinytrinkets.common.block;

import com.addyberry.tinytrinkets.common.blockentitiy.SundialBlockEntity;
import com.addyberry.tinytrinkets.core.registry.TTBlockEntities;
import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.SimpleWaterloggedBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

import javax.annotation.Nullable;

public class SundialBlock extends BaseEntityBlock implements SimpleWaterloggedBlock {
    public static final BooleanProperty WATERLOGGED = BlockStateProperties.WATERLOGGED;
    public static final IntegerProperty POWER = BlockStateProperties.POWER;

    protected static final VoxelShape BASE;
    protected static final VoxelShape DIAL_1;
    protected static final VoxelShape DIAL_2;
    protected static final VoxelShape DIAL_3;
    protected static final VoxelShape DIAL_4;
    protected static final VoxelShape CENTER_1;
    protected static final VoxelShape CENTER_2;
    protected static final VoxelShape CENTER_3;
    protected static final VoxelShape SUNDIAL;


    public SundialBlock(Properties properties) {
        super(properties);
        this.registerDefaultState(this.stateDefinition.any()
                .setValue(WATERLOGGED, false)
                .setValue(POWER, 0)
        );
    }

    @Override
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return simpleCodec(SundialBlock::new);
    }

    protected RenderShape getRenderShape(BlockState state) {
        return RenderShape.MODEL;
    }

    protected VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return getShape(state, level, pos, context);
    }

    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SUNDIAL;
    }

    @Override
    protected int getSignal(BlockState blockState, BlockGetter blockAccess, BlockPos pos, Direction side) {
        if (side.getAxis() == Direction.Axis.Z) {
            return 0;
        } else {
            return blockState.getValue(POWER);
        }
    }

    @Override
    protected boolean isSignalSource(BlockState state) {
        return true;
    }

    private static void updateSignalStrength(BlockState state, Level level, BlockPos pos) {
        /*
        int i = (level.getBrightness(LightLayer.SKY, pos) - level.getSkyDarken());
        float f = level.getSunAngle(1.0F);
            if (i > 0) {
            float f1 = f < (float) Math.PI ? 0.0F : (float) (Math.PI * 2);
            f += (f1 - f) * 0.2F;
            i = Math.round((float)i * Mth.cos(f));
        }
        i = 15 - i;
        i = Mth.clamp(i, 0, 15);
        if (i == 15) {i = 0;}
        */
        int i = 0;
        level.getGameTime()

        if (state.getValue(POWER) != i) {
            level.setBlock(pos, state.setValue(POWER, level.isRaining() ? 0 : i), 3);
        }
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new SundialBlockEntity(pos, state);
    }

    @Nullable
    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> blockEntityType) {
        return !level.isClientSide && level.dimensionType().hasSkyLight()
                ? createTickerHelper(blockEntityType, TTBlockEntities.SUNDIAL.get(), SundialBlock::tickEntity)
                : null;
    }

    private static void tickEntity(Level level, BlockPos pos, BlockState state, SundialBlockEntity blockEntity) {
        if (level.getGameTime() % 20L == 0L) {
            updateSignalStrength(state, level, pos);
        }
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(WATERLOGGED, POWER);
    }

    static {
        BASE = Block.box(0.0D, 0.0D, 0.0D, 16.0D, 8.0D, 16.0D);
        DIAL_1 = Block.box(6.0D, 8.0D, 6.0D, 10.0D, 10.0D, 10.0D);
        DIAL_2 = Block.box(6.0D, 14.0D, 6.0D, 10.0D, 16.0D, 10.0D);

        DIAL_3 = Block.box(6.0D, 8.0D, 10.0D, 10.0D, 16.0D, 12.0D);
        DIAL_4 = Block.box(6.0D, 8.0D, 4.0D, 10.0D, 16.0D, 6.0D);

        CENTER_1 = Shapes.or(DIAL_1, DIAL_2);
        CENTER_2 = Shapes.or(CENTER_1, DIAL_3);
        CENTER_3 = Shapes.or(CENTER_2, DIAL_4);
        SUNDIAL = Shapes.or(BASE, CENTER_3);
    }
}
