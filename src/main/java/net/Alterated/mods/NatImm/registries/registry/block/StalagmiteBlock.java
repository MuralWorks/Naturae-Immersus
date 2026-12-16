package net.Alterated.mods.NatImm.registries.registry.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DripstoneThickness;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import org.jetbrains.annotations.Nullable;

public class StalagmiteBlock extends Block {

    public static final EnumProperty<DripstoneThickness> THICKNESS = BlockStateProperties.DRIPSTONE_THICKNESS;
    public static final EnumProperty<Direction> TIP_DIRECTION = BlockStateProperties.VERTICAL_DIRECTION;

    public StalagmiteBlock(Properties properties) {
        super(properties);
        this.registerDefaultState(this.stateDefinition.any()
                .setValue(THICKNESS, DripstoneThickness.TIP)
                .setValue(TIP_DIRECTION, Direction.UP));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(THICKNESS, TIP_DIRECTION);
    }

    @Nullable
    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        LevelReader level = context.getLevel();
        BlockPos pos = context.getClickedPos();
        Direction clickedFace = context.getClickedFace();

        Direction tipDirection = (clickedFace == Direction.DOWN) ? Direction.DOWN : Direction.UP;

        BlockState state = this.defaultBlockState().setValue(TIP_DIRECTION, tipDirection);
        BlockState calculatedState = calculateStalagmiteState(level, pos, tipDirection);

        return calculatedState.canSurvive(level, pos) ? calculatedState : null;
    }

    @Override
    protected boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        Direction direction = state.getValue(TIP_DIRECTION);
        BlockPos supportPos = pos.relative(direction.getOpposite());
        BlockState supportState = level.getBlockState(supportPos);
        return supportState.is(this) || supportState.isFaceSturdy(level, supportPos, direction);
    }

    @Override
    protected BlockState updateShape(BlockState state, Direction dir, BlockState neighborState, LevelAccessor level, BlockPos pos, BlockPos neighborPos) {
        Direction tipDirection = state.getValue(TIP_DIRECTION);

        // If the support broke, break the block
        if (dir == tipDirection.getOpposite() && !this.canSurvive(state, level, pos)) {
            return Blocks.AIR.defaultBlockState();
        }

        // Recalculate thickness when neighbors in the column change
        if (dir == tipDirection || dir == tipDirection.getOpposite()) {
            return calculateStalagmiteState(level, pos, tipDirection);
        }

        return super.updateShape(state, dir, neighborState, level, pos, neighborPos);
    }

    private BlockState calculateStalagmiteState(LevelReader level, BlockPos pos, Direction tipDirection) {
        BlockPos tipSide = pos.relative(tipDirection);
        BlockPos baseSide = pos.relative(tipDirection.getOpposite());

        BlockState tipNeighbor = level.getBlockState(tipSide);
        BlockState baseNeighbor = level.getBlockState(baseSide);

        // Check for tip merging if touching an opposing tip
        if (tipNeighbor.is(this) && tipNeighbor.getValue(TIP_DIRECTION) != tipDirection) {
            return this.defaultBlockState()
                    .setValue(TIP_DIRECTION, tipDirection)
                    .setValue(THICKNESS, DripstoneThickness.TIP_MERGE);
        }

        boolean hasTipNeighbor = tipNeighbor.is(this) && tipNeighbor.getValue(TIP_DIRECTION) == tipDirection;
        boolean hasBaseNeighbor = baseNeighbor.is(this) && baseNeighbor.getValue(TIP_DIRECTION) == tipDirection;

        DripstoneThickness thickness;

        if (!hasTipNeighbor && !hasBaseNeighbor) {
            thickness = DripstoneThickness.TIP;
        } else if (!hasTipNeighbor && hasBaseNeighbor) {
            thickness = DripstoneThickness.TIP;
        } else if (hasTipNeighbor && !hasBaseNeighbor) {
            thickness = DripstoneThickness.BASE;
        } else {
            DripstoneThickness tipThick = tipNeighbor.getValue(THICKNESS);
            DripstoneThickness baseThick = baseNeighbor.getValue(THICKNESS);

            boolean tipIsFrustumOrMiddle = (tipThick == DripstoneThickness.FRUSTUM || tipThick == DripstoneThickness.MIDDLE);
            boolean baseIsBaseOrMiddle = (baseThick == DripstoneThickness.BASE || baseThick == DripstoneThickness.MIDDLE);
            boolean touchesTip = (tipThick == DripstoneThickness.TIP || baseThick == DripstoneThickness.TIP);
            boolean touchesTipMerge = (tipThick == DripstoneThickness.TIP_MERGE || baseThick == DripstoneThickness.TIP_MERGE);

            if (touchesTip || touchesTipMerge) {
                thickness = DripstoneThickness.FRUSTUM;
            } else if (tipIsFrustumOrMiddle && baseIsBaseOrMiddle) {
                thickness = DripstoneThickness.MIDDLE;
            } else {
                thickness = DripstoneThickness.FRUSTUM;
            }
        }

        return this.defaultBlockState()
                .setValue(TIP_DIRECTION, tipDirection)
                .setValue(THICKNESS, thickness);
    }


}