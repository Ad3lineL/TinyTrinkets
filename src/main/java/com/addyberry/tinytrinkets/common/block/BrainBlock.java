package com.addyberry.tinytrinkets.common.block;

import com.addyberry.tinytrinkets.common.blockentitiy.BrainBlockEntity;
import com.addyberry.tinytrinkets.common.blockentitiy.SundialBlockEntity;
import com.addyberry.tinytrinkets.core.registry.TTBlockEntities;
import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.ticks.TickPriority;

import javax.annotation.Nullable;

public class BrainBlock extends BaseEntityBlock {
    protected static final VoxelShape JAR = Block.box(4.0D, 0.0D, 4.0D, 12.0D, 12.0D, 12.0D);
    public static final BooleanProperty POWERED = BlockStateProperties.POWERED;
    public static final DirectionProperty FACING = BlockStateProperties.HORIZONTAL_FACING;


    public BrainBlock(Properties properties) {
        super(properties);
        this.registerDefaultState(this.stateDefinition.any()
                .setValue(POWERED, false)
                .setValue(FACING, Direction.NORTH)
        );
    }

    @Override
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return simpleCodec(BrainBlock::new);
    }

    protected RenderShape getRenderShape(BlockState state) {
        return RenderShape.MODEL;
    }

    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return JAR;
    }

    @Override
    protected int getSignal(BlockState blockState, BlockGetter blockAccess, BlockPos pos, Direction side) {
        if (blockState.getValue(FACING) == side || Direction.DOWN == side) {
            return blockState.getValue(POWERED) ? 15 : 0;
        }
        return 0;
    }

    @Override
    protected boolean isSignalSource(BlockState state) {
        return true;
    }

    private static void conjureSignal(BlockState state, Level level, BlockPos pos) {

        state = (level.random.nextInt(2) == 0 ? state.setValue(POWERED, false): state.cycle(POWERED));
        if (state.getValue(POWERED)) {
            Direction direction = switch (level.random.nextInt(3)) {
                case 0 -> Direction.NORTH;
                case 1 -> Direction.EAST;
                case 2 -> Direction.WEST;
                default -> Direction.SOUTH;
            };
            state = state.setValue(FACING, direction);
        }
        level.setBlock(pos, state, 3);
    }

        @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new BrainBlockEntity(pos, state);
    }

    @Nullable
    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> blockEntityType) {
        return !level.isClientSide && level.dimensionType().hasSkyLight()
                ? createTickerHelper(blockEntityType, TTBlockEntities.BRAIN_IN_A_JAR.get(), BrainBlock::tickEntity)
                : null;
    }

    private static void tickEntity(Level level, BlockPos pos, BlockState state, BrainBlockEntity blockEntity) {
        if (level.getRandom().nextInt(30+(90-(level.getRawBrightness(pos, 0)*6))) == 0 ) {
            conjureSignal(state, level, pos);
        }
    }

    @Override
    protected BlockState rotate(BlockState state, Rotation rot) {
        return state.setValue(FACING, rot.rotate(state.getValue(FACING)));
    }

    @Override
    protected BlockState mirror(BlockState state, Mirror mirror) {
        return state.rotate(mirror.getRotation(state.getValue(FACING)));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING, POWERED);
    }
}
