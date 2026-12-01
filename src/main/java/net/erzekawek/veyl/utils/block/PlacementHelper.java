package net.erzekawek.veyl.utils.block;

import net.erzekawek.veyl.utils.feature.VeylPositionUtils;
import net.erzekawek.veyl.utils.misc.Flags;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;

public class PlacementHelper {

    public static void setWithoutUpdate(LevelAccessor level, BlockPos pos, BlockState state) {
        synchronized (level) {
            level.setBlock(pos, state, Flags.SILENT);
        }
    }

    public static void repBlock(LevelAccessor level, BlockPos pos, BlockState state) {
        synchronized (level) {
            level.setBlock(pos, state, Flags.CL_KNOWN_SHAPE);
        }
    }

    public static int downRay(LevelAccessor world, BlockPos pos, int maxDist) {
        pos = VeylPositionUtils.clamp(world, pos);
        int length = 0;
        for (int j = 1; j < maxDist && (world.isEmptyBlock(pos.below(j))); j++) {
            length++;
        }
        return length;
    }

}
