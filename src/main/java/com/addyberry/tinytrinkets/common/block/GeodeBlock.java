package com.addyberry.tinytrinkets.common.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SimpleWaterloggedBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.*;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

import javax.annotation.Nullable;

public class GeodeBlock extends Block implements SimpleWaterloggedBlock {
    public static final BooleanProperty WATERLOGGED = BlockStateProperties.WATERLOGGED;
    public static final EnumProperty<GeodeShape> SHAPE = EnumProperty.create("shape", GeodeShape.class);

    protected static final VoxelShape AABB_UP = Block.box(0.0D, 8.0D, 0.0D, 16.0D, 16.0D, 16.0D);
    protected static final VoxelShape AABB_DOWN = Block.box(0.0D, 0.0D, 0.0D, 16.0D, 8.0D, 16.0D);
    protected static final VoxelShape AABB_NORTH = Block.box(0.0D, 0.0D, 0.0D, 16.0D, 16.0D, 8.0D);
    protected static final VoxelShape AABB_EAST = Block.box(8.0D, 0.0D, 0.0D, 16.0D, 16.0D, 16.0D);
    protected static final VoxelShape AABB_SOUTH = Block.box(0.0D, 0.0D, 8.0D, 16.0D, 16.0D, 16.0D);
    protected static final VoxelShape AABB_WEST = Block.box(0.0D, 0.0D, 0.0D, 8.0D, 16.0D, 16.0D);

    public GeodeBlock(Properties properties) {
        super(properties);
        this.registerDefaultState(this.stateDefinition.any()
                .setValue(WATERLOGGED, false)
                .setValue(SHAPE, GeodeShape.FULL)
        );
    }

    @Override
    protected MapCodec<? extends Block> codec() {
        return simpleCodec(GeodeBlock::new);
    }

    protected VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return getShape(state, level, pos, context);
    }

    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return switch (state.getValue(SHAPE)) {
            case UP -> AABB_UP;
            case DOWN -> AABB_DOWN;
            case NORTH -> AABB_NORTH;
            case SOUTH -> AABB_SOUTH;
            case EAST -> AABB_EAST;
            case WEST -> AABB_WEST;
            default -> Shapes.block();
        };
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        BlockPos blockpos = context.getClickedPos();
        BlockState blockstate = context.getLevel().getBlockState(blockpos);
        BlockState state = this.defaultBlockState();

        Direction direction = context.getClickedFace().getOpposite();
        if (blockstate.is(this)) {
            return this.defaultBlockState();
        } else {
            return switch (direction) {
                case DOWN -> state.setValue(SHAPE, GeodeShape.DOWN);
                case UP -> state.setValue(SHAPE, GeodeShape.UP);
                case NORTH -> state.setValue(SHAPE, GeodeShape.NORTH);
                case SOUTH -> state.setValue(SHAPE, GeodeShape.SOUTH);
                case WEST -> state.setValue(SHAPE, GeodeShape.WEST);
                case EAST -> state.setValue(SHAPE, GeodeShape.EAST);
            };

        }
    }

    @Override
    protected boolean canBeReplaced(BlockState state, BlockPlaceContext useContext) {
        ItemStack itemstack = useContext.getItemInHand();
        GeodeShape shape = state.getValue(SHAPE);

        if (shape == GeodeShape.FULL || !itemstack.is(this.asItem())) {
            return false;
        } else if (useContext.replacingClickedOnBlock()) {
            boolean flagX = useContext.getClickLocation().x - (double)useContext.getClickedPos().getX() > 0.5;
            boolean flagY = useContext.getClickLocation().y - (double)useContext.getClickedPos().getY() > 0.5;
            boolean flagZ = useContext.getClickLocation().z - (double)useContext.getClickedPos().getZ() > 0.5;

            Direction direction = useContext.getClickedFace();
            if (shape == GeodeShape.EAST || shape == GeodeShape.WEST) {
                return shape == GeodeShape.WEST
                        ? direction == Direction.EAST || flagX && direction.getAxis() != Direction.Axis.X
                        : direction == Direction.WEST || !flagX && direction.getAxis() != Direction.Axis.X;

            } else if (shape == GeodeShape.UP || shape == GeodeShape.DOWN) {
                return shape == GeodeShape.DOWN
                        ? direction == Direction.UP || flagY && direction.getAxis() != Direction.Axis.Y
                        : direction == Direction.DOWN || !flagY && direction.getAxis() != Direction.Axis.Y;

            } else if (shape == GeodeShape.NORTH || shape == GeodeShape.SOUTH) {
                return shape == GeodeShape.SOUTH
                        ? direction == Direction.NORTH || !flagZ && direction.getAxis() != Direction.Axis.Z
                        : direction == Direction.SOUTH || flagZ && direction.getAxis() != Direction.Axis.Z;
            } else {
                return true;
            }
        } else {
            return true;
        }
    }

    @Override
    public BlockState playerWillDestroy(Level level, BlockPos pos, BlockState state, Player player) {
        super.playerWillDestroy(level, pos, state, player);
        Direction direction = player.getNearestViewDirection();
        if (!player.isCreative() && state.getValue(SHAPE) == GeodeShape.FULL) {
            switch (direction) {
                case UP -> state = state.setValue(SHAPE, GeodeShape.UP);
                case EAST -> state = state.setValue(SHAPE, GeodeShape.EAST);
                case WEST -> state = state.setValue(SHAPE, GeodeShape.WEST);
                case NORTH -> state = state.setValue(SHAPE, GeodeShape.NORTH);
                case SOUTH -> state = state.setValue(SHAPE, GeodeShape.SOUTH);
                case DOWN -> state = state.setValue(SHAPE, GeodeShape.DOWN);
            }
        } else {
            state = state.setValue(SHAPE, GeodeShape.FULL);
        }
        return state;
    }


    @Override
    public void destroy(LevelAccessor level, BlockPos pos, BlockState state) {
        if (!state.is(this)) return;
        if (state.getValue(SHAPE) != GeodeShape.FULL) {
            level.setBlock(pos, state, 3);
        }
    }

    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        super.animateTick(state, level, pos, random);
        if (random.nextInt(20) == 0) {
            if (state.getValue(SHAPE) != GeodeShape.FULL) {
                level.playLocalSound(
                        (double)pos.getX() + 0.5,
                        (double)pos.getY() + 0.5,
                        (double)pos.getZ() + 0.5,
                        SoundEvents.AMETHYST_BLOCK_CHIME,
                        SoundSource.BLOCKS,
                        random.nextFloat() + 0.5F,
                        random.nextFloat() * 0.4F + 0.7F,
                        true
                );
            }
        }
    }

    //all the waterlogging stuff
    protected FluidState getFluidState(BlockState state) {
        return state.getValue(WATERLOGGED) ? Fluids.WATER.getSource(false) : super.getFluidState(state);
    }
    @Override
    public boolean placeLiquid(LevelAccessor level, BlockPos pos, BlockState state, FluidState fluidState) {
        return state.getValue(SHAPE) != GeodeShape.FULL && SimpleWaterloggedBlock.super.placeLiquid(level, pos, state, fluidState);
    }
    @Override
    public boolean canPlaceLiquid(@Nullable Player player, BlockGetter level, BlockPos pos, BlockState state, Fluid fluid) {
        return state.getValue(SHAPE) != GeodeShape.FULL && SimpleWaterloggedBlock.super.canPlaceLiquid(player, level, pos, state, fluid);
    }
    @Override
    protected BlockState updateShape(BlockState state, Direction facing, BlockState facingState, LevelAccessor level, BlockPos currentPos, BlockPos facingPos) {
        if (state.getValue(WATERLOGGED)) {
            level.scheduleTick(currentPos, Fluids.WATER, Fluids.WATER.getTickDelay(level));
        }

        return super.updateShape(state, facing, facingState, level, currentPos, facingPos);
    }

    @Override
    protected boolean useShapeForLightOcclusion(BlockState state) {
        return state.getValue(SHAPE) != GeodeShape.FULL;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(WATERLOGGED, SHAPE);
    }
}
