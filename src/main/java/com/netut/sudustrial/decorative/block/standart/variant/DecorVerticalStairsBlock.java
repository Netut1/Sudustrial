package com.netut.sudustrial.decorative.block.standart.variant;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ScheduledTickAccess;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.SimpleWaterloggedBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.level.pathfinder.PathComputationType;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;
import org.jspecify.annotations.NonNull;

public class DecorVerticalStairsBlock extends Block implements SimpleWaterloggedBlock {
    public static final EnumProperty<DecorVerticalStairsCorner> CORNER =
            EnumProperty.create("corner", DecorVerticalStairsCorner.class);
    public static final BooleanProperty WATERLOGGED = BlockStateProperties.WATERLOGGED;

    private static final VoxelShape NW = Block.box(0.0, 0.0, 0.0, 8.0, 16.0, 8.0);
    private static final VoxelShape NE = Block.box(8.0, 0.0, 0.0, 16.0, 16.0, 8.0);
    private static final VoxelShape SW = Block.box(0.0, 0.0, 8.0, 8.0, 16.0, 16.0);
    private static final VoxelShape SE = Block.box(8.0, 0.0, 8.0, 16.0, 16.0, 16.0);

    private static final VoxelShape CUT_NORTH_EAST = Shapes.or(NW, SW, SE);
    private static final VoxelShape CUT_SOUTH_EAST = Shapes.or(NW, NE, SW);
    private static final VoxelShape CUT_SOUTH_WEST = Shapes.or(NW, NE, SE);
    private static final VoxelShape CUT_NORTH_WEST = Shapes.or(NE, SW, SE);

    public DecorVerticalStairsBlock(Properties properties) {
        super(properties);
        registerDefaultState(stateDefinition.any()
                .setValue(CORNER, DecorVerticalStairsCorner.NORTH_EAST)
                .setValue(WATERLOGGED, false));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.@NonNull Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(CORNER, WATERLOGGED);
    }

    @Override
    protected boolean useShapeForLightOcclusion(@NonNull BlockState state) {
        return true;
    }

    @Override
    protected @NonNull VoxelShape getShape(@NonNull BlockState state, @NonNull BlockGetter level,
                                           @NonNull BlockPos pos, @NonNull CollisionContext context) {
        return switch (state.getValue(CORNER)) {
            case NORTH_EAST -> CUT_NORTH_EAST;
            case SOUTH_EAST -> CUT_SOUTH_EAST;
            case SOUTH_WEST -> CUT_SOUTH_WEST;
            case NORTH_WEST -> CUT_NORTH_WEST;
        };
    }

    @Override
    public @Nullable BlockState getStateForPlacement(@NonNull BlockPlaceContext context) {
        return defaultBlockState()
                .setValue(CORNER, cornerFor(context))
                .setValue(WATERLOGGED, context.getLevel().getFluidState(context.getClickedPos()).getType() == Fluids.WATER);
    }

    @Override
    protected @NonNull FluidState getFluidState(@NonNull BlockState state) {
        return state.getValue(WATERLOGGED) ? Fluids.WATER.getSource(false) : super.getFluidState(state);
    }

    @Override
    protected @NonNull BlockState updateShape(@NonNull BlockState state, @NonNull LevelReader level,
                                              @NonNull ScheduledTickAccess ticks, @NonNull BlockPos pos,
                                              @NonNull Direction directionToNeighbour, @NonNull BlockPos neighbourPos,
                                              @NonNull BlockState neighbourState, @NonNull RandomSource random) {
        if (state.getValue(WATERLOGGED)) {
            ticks.scheduleTick(pos, Fluids.WATER, Fluids.WATER.getTickDelay(level));
        }
        return super.updateShape(state, level, ticks, pos, directionToNeighbour, neighbourPos, neighbourState, random);
    }

    @Override
    protected boolean isPathfindable(@NonNull BlockState state, @NonNull PathComputationType type) {
        return false;
    }

    // Поворот и отражение структур
    @Override
    protected @NonNull BlockState rotate(@NonNull BlockState state, @NonNull Rotation rotation) {
        return state.setValue(CORNER, state.getValue(CORNER).rotate(rotation));
    }

    @Override
    protected @NonNull BlockState mirror(@NonNull BlockState state, @NonNull Mirror mirror) {
        return state.setValue(CORNER, state.getValue(CORNER).mirror(mirror));
    }

    private static DecorVerticalStairsCorner cornerFor(BlockPlaceContext context) {
        Direction face = context.getClickedFace();
        Direction lean = face.getAxis().isHorizontal() ? face : context.getHorizontalDirection().getOpposite();

        BlockPos pos = context.getClickedPos();
        Vec3 hit = context.getClickLocation();
        double dx = hit.x - pos.getX() - 0.5;
        double dz = hit.z - pos.getZ() - 0.5;

        Direction lateral = lean.getAxis() == Direction.Axis.Z
                ? (dx > 0 ? Direction.EAST : Direction.WEST)
                : (dz > 0 ? Direction.SOUTH : Direction.NORTH);
        return DecorVerticalStairsCorner.of(lean, lateral);
    }
}
