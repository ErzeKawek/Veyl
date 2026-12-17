package net.erzekawek.veyl.utils.registry;

import net.erzekawek.veyl.blocks.CDoublePlantBlock;
import net.erzekawek.veyl.blocks.PositionalRiftBlock;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.phys.Vec3;

public class CBlock {

    public static Block makeRift(String modid, String name, int light, ResourceKey<Level> dim, int destX, int destY, int destZ, float yaw) {
        return UnifiedRegistry.registerBlock(modid, name, settings -> new PositionalRiftBlock(
                BlockBehaviour.Properties.of()
                        .noCollision()
                        .strength(-1f, 3600000)
                        .lightLevel(blockState -> light)
                        .noLootTable()
                        .noOcclusion()
                        .setId(settings.blockId()),
                dim,
                new Vec3(destX, destY, destZ), yaw));
    }

    public static Block makeDoublePlant(String modid, String name, TagKey<Block> placeableOn) {
        return UnifiedRegistry.registerBlock(modid, name, settings -> new CDoublePlantBlock(
                placeableOn,
                BlockBehaviour.Properties.of()
                        .noCollision()
                        .instabreak()
                        .sound(BlockSoundSets.GRASS)
                        .offsetType(BlockBehaviour.OffsetType.XZ)
                        .pushReaction(PushReaction.POPPED)
                        .setId(settings.blockId())));
    }

    public static Block makeLight(String modid, String name, int light) {
        return UnifiedRegistry.registerBlock(modid, name, settings -> new Block(BlockBehaviour.Properties.of()
                .strength(-1, 3600000)
                .sound(BlockSoundSets.STONE)
                .lightLevel(blockState -> light)
                .noLootTable()
                .noOcclusion()
                .setId(settings.blockId())));
    }

    public static Block makeUnbreakable(String modid, String name, int light) {
        return UnifiedRegistry.registerBlock(modid, name, settings -> new Block(BlockBehaviour.Properties.of()
                .strength(-1, 3600000)
                .sound(BlockSoundSets.STONE)
                .lightLevel(blockState -> light)
                .noLootTable()
                .noOcclusion()
                .setId(settings.blockId())));
    }

    public static void initialize() {

    }

}
