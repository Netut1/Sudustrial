package com.netut.sudustrial.decorative.standart.variant;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;
import org.jspecify.annotations.NonNull;

public class DecorVerticalStairsBlock extends Block {
    public static final EnumProperty<DecorVerticalStairsCorner> CORNER =
            EnumProperty.create("corner", DecorVerticalStairsCorner.class);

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
        registerDefaultState(stateDefinition.any().setValue(CORNER, DecorVerticalStairsCorner.NORTH_EAST));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.@NonNull Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(CORNER);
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
        return defaultBlockState().setValue(CORNER, cornerFor(context));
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
