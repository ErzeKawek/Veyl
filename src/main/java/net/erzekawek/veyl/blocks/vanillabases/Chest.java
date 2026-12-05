package net.erzekawek.veyl.blocks.vanillabases;

import net.erzekawek.veyl.utils.registry.VeylBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.block.ChestBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class Chest extends ChestBlock {

    public Chest(Properties settings) {
        super(() -> VeylBlockEntities.CHEST, SoundEvents.CHEST_OPEN, SoundEvents.CHEST_CLOSE, settings);
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new Entity(pos, state);
    }

    public static class Entity extends ChestBlockEntity {

        public Entity(BlockPos pos, BlockState state) {
            super(VeylBlockEntities.CHEST, pos, state);
        }

        @Override
        public BlockEntityType<?> getType() {
            return VeylBlockEntities.CHEST;
        }

        @Override
        public boolean isValidBlockState(BlockState blockState) {
            return this.getType().isValid(blockState);
        }
    }
}
