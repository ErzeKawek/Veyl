package net.erzekawek.veyl.blocks.vanillabases;

import net.erzekawek.veyl.utils.registry.VeylBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.BarrelBlock;
import net.minecraft.world.level.block.entity.BarrelBlockEntity;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

public class Barrel extends BarrelBlock {
    public Barrel(Properties settings) {
        super(settings);
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new Entity(pos, state);
    }

    public static class Entity extends BarrelBlockEntity {

        public Entity(BlockPos pos, BlockState state) {
            super(pos, state);
        }

        @Override
        public BlockEntityType<?> getType() {
            return VeylBlockEntities.BARREL;
        }

        @Override
        public boolean isValidBlockState(BlockState blockState) {
            return this.getType().isValid(blockState);
        }
    }
}
