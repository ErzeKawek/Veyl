package net.erzekawek.veyl.utils.feature;

import net.erzekawek.veyl.utils.block.PlacementHelper;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.levelgen.Heightmap;

public class VeylFeatureUtils {

    public static int getYOnSurface(WorldGenLevel world, int x, int z) {
        return VeylPositionUtils.getHeight(world, Heightmap.Types.WORLD_SURFACE, x, z);
    }

    public static int getYOnSurfaceWG(WorldGenLevel world, int x, int z) {
        return VeylPositionUtils.getHeight(world, Heightmap.Types.WORLD_SURFACE_WG, x, z);
    }

    public static BlockPos getPosOnSurface(WorldGenLevel world, BlockPos pos) {
        return new BlockPos(pos.getX(), getYOnSurface(world, pos.getX(), pos.getZ()), pos.getZ());
    }

    public static BlockPos getPosOnSurfaceWG(WorldGenLevel world, BlockPos pos) {
        return new BlockPos(pos.getX(), getYOnSurfaceWG(world, pos.getX(), pos.getZ()), pos.getZ());
    }

    public static BlockPos getPosOnSurfaceRaycast(WorldGenLevel world, BlockPos pos) {
        return getPosOnSurfaceRaycast(world, pos, 256);
    }

    public static BlockPos getPosOnSurfaceRaycast(WorldGenLevel world, BlockPos pos, int dist) {
        int h = PlacementHelper.downRay(world, pos, dist);
        return pos.below(h);
    }
}
