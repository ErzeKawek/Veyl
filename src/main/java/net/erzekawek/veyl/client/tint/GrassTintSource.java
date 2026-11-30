package net.erzekawek.veyl.client.tint;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.rendering.v1.BlockColorRegistry;
import net.minecraft.client.color.block.BlockTintSource;
import net.minecraft.client.renderer.BiomeColors;
import net.minecraft.client.renderer.block.BlockAndTintGetter;
import net.minecraft.core.BlockPos;
import net.minecraft.util.ARGB;
import net.minecraft.world.level.GrassColor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

import java.util.List;

@Environment(EnvType.CLIENT)
public class GrassTintSource implements BlockTintSource {
    public static final GrassTintSource INSTANCE = new GrassTintSource();

    private GrassTintSource() {

    }

    @Override
    public int colorInWorld(BlockState state, BlockAndTintGetter level, BlockPos pos) {
        return ARGB.opaque(BiomeColors.getAverageGrassColor(level, pos));
    }

    @Override
    public int color(BlockState state) {
        return ARGB.opaque(GrassColor.get(0.5D, 1.0D));
    }

    public static void registerGrassTinted(Block... blocks) {
        BlockColorRegistry.register(List.of(GrassTintSource.INSTANCE), blocks);
    }
}
