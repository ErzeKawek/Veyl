package net.erzekawek.veyl.blocks;

import net.erzekawek.veyl.entity.ChairEntity;
import net.erzekawek.veyl.utils.registry.VeylBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Optional;

public class BlockThatBehavesLikeAChair extends Block {
    public static final EnumProperty<Direction> FACING = HorizontalDirectionalBlock.FACING;
    public final Block baseMaterial;
    protected final float height;

    public static BlockBehaviour.Properties defaultFurnitureProperties(Block block) {
        return BlockBehaviour.Properties.ofFullCopy(block).noOcclusion();
    }

    public BlockThatBehavesLikeAChair(Block baseMaterial, int height) {
        super(defaultFurnitureProperties(baseMaterial));
        this.height = (height - 3F) / 16F;
        this.baseMaterial = baseMaterial;
    }

    public BlockThatBehavesLikeAChair(Block baseMaterial, BlockBehaviour.Properties settings, int height) {
        super(settings.noOcclusion());
        this.height = (height - 3F) / 16F;
        this.baseMaterial = baseMaterial;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> stateManager) {
        stateManager.add(FACING);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext ctx) {
        return this.defaultBlockState().setValue(FACING, ctx.getHorizontalDirection().getOpposite());
    }

    @Override
    protected InteractionResult useWithoutItem(
            BlockState state,
            Level world,
            BlockPos pos,
            Player player,
            BlockHitResult hit
    ) {
        if (world.isClientSide()) {
            return InteractionResult.FAIL;
        } else {
            if (player.isPassenger() || player.isSpectator())
                return InteractionResult.FAIL;


            Optional<ChairEntity> active = getEntity(world, pos);
            ChairEntity entity;

            if (active.isEmpty()) {
                entity = createEntity(state, world, pos);
            } else {
                entity = active.get();
                if (entity.isVehicle())
                    return InteractionResult.FAIL;
            }

            if (entity != null) {
                float yaw = state.getValue(FACING).getOpposite().toYRot();
                player.startRiding(entity, true, true);
                player.setYBodyRot(yaw);
                player.setYHeadRot(yaw);
                return InteractionResult.SUCCESS;
            }

            return InteractionResult.FAIL;
        }
    }

    @Nullable
    private ChairEntity createEntity(BlockState state, Level world, BlockPos pos) {
        ChairEntity entity;
        double px = pos.getX() + 0.5;
        double py = pos.getY() + height;
        double pz = pos.getZ() + 0.5;
        float yaw = state.getValue(FACING).getOpposite().toYRot();

        entity = VeylBlockEntities.CHAIR.create(world, EntitySpawnReason.SPAWN_ITEM_USE);
        entity.snapTo(px, py, pz, yaw, 0);
        entity.setNoGravity(true);
        entity.setSilent(true);
        entity.setInvisible(true);
        entity.setYHeadRot(yaw);
        entity.setYBodyRot(yaw);
        if (!world.addFreshEntity(entity)) {
            entity = null;
        }
        return entity;
    }

    private Optional<ChairEntity> getEntity(Level level, BlockPos pos) {
        List<ChairEntity> list = level.getEntitiesOfClass(
                ChairEntity.class,
                new AABB(pos),
                entity -> true
        );
        if (list.isEmpty()) return Optional.empty();
        return Optional.of(list.get(0));
    }

    @Override
    public @NotNull BlockState rotate(BlockState state, Rotation rotation) {
        return state.setValue(FACING, rotation.rotate(state.getValue(FACING)));
    }

    @Override
    public @NotNull BlockState mirror(BlockState state, Mirror mirror) {
        return state.rotate(mirror.getRotation(state.getValue(FACING)));
    }
}
