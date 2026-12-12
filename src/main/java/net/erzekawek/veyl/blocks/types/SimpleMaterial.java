package net.erzekawek.veyl.blocks.types;

import net.erzekawek.veyl.utils.registry.UnifiedRegistry;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;

import java.util.Arrays;
import java.util.List;
import java.util.function.Supplier;

public class SimpleMaterial {
    public final String materialName;
    public final Block baseBlock;
    public final Block baseStairs;
    public final Block baseSlab;
    public final Block baseWall;
    public final Block bricks;
    public final Block brickStairs;
    public final Block brickSlab;
    public final Block brickWall;
    public final Block polished;
    public final Block polishedStairs;
    public final Block polishedSlab;
    public final Block polishedWall;
    public final Block tiles;
    public final Block tileStairs;
    public final Block tileSlab;
    public final Block tileWall;
    public final Block pillar;
    public final Block button;
    public final Block pressurePlate;
    public final List<Block> blocks;


    public SimpleMaterial(String modid, String name, MapColor mapColor, Supplier<BlockBehaviour.Properties> props) {
        this.materialName = name;

        this.baseBlock = UnifiedRegistry.registerBlockWithSepProps(modid, name, props, Block::new);
        this.baseStairs = UnifiedRegistry.registerBlockWithSepProps(modid, name + "_stairs", props, settings -> new StairBlock(this.baseBlock.defaultBlockState(), settings));
        this.baseSlab = UnifiedRegistry.registerBlockWithSepProps(modid, name + "_slab", props, SlabBlock::new);
        this.baseWall = UnifiedRegistry.registerBlockWithSepProps(modid, name + "_wall", props, WallBlock::new);

        this.bricks = UnifiedRegistry.registerBlockWithSepProps(modid, name + "_bricks", props, Block::new);
        this.brickStairs = UnifiedRegistry.registerBlockWithSepProps(modid, name + "_brick_stairs", props, settings -> new StairBlock(this.bricks.defaultBlockState(), settings));
        this.brickSlab = UnifiedRegistry.registerBlockWithSepProps(modid, name + "_brick_slab", props, SlabBlock::new);
        this.brickWall = UnifiedRegistry.registerBlockWithSepProps(modid, name + "_brick_wall", props, WallBlock::new);

        this.polished = UnifiedRegistry.registerBlockWithSepProps(modid, name + "_polished", props, Block::new);
        this.polishedStairs = UnifiedRegistry.registerBlockWithSepProps(modid, name + "_polished_stairs", props, settings -> new StairBlock(this.polished.defaultBlockState(), settings));
        this.polishedSlab = UnifiedRegistry.registerBlockWithSepProps(modid, name + "_polished_slab", props, SlabBlock::new);
        this.polishedWall = UnifiedRegistry.registerBlockWithSepProps(modid, name + "_polished_wall", props, WallBlock::new);

        this.tiles = UnifiedRegistry.registerBlockWithSepProps(modid, name + "_tiles", props, Block::new);
        this.tileStairs = UnifiedRegistry.registerBlockWithSepProps(modid, name + "_tile_stairs", props, settings -> new StairBlock(this.tiles.defaultBlockState(), settings));
        this.tileSlab = UnifiedRegistry.registerBlockWithSepProps(modid, name + "_tile_slab", props, SlabBlock::new);
        this.tileWall = UnifiedRegistry.registerBlockWithSepProps(modid, name + "_tile_wall", props, WallBlock::new);

        this.pillar = UnifiedRegistry.registerBlockWithSepProps(modid, name + "_pillar", props, RotatedPillarBlock::new);

        this.button = UnifiedRegistry.registerBlock(modid, name + "_button",
                settings -> new ButtonBlock(BlockSetType.POLISHED_BLACKSTONE, 30, settings),
                props.get().noCollision().strength(0.5F).pushReaction(PushReaction.POPPED));

        this.pressurePlate = UnifiedRegistry.registerBlock(modid, name + "_pressure_plate",
                settings -> new PressurePlateBlock(BlockSetType.POLISHED_BLACKSTONE, settings),
                props.get().mapColor(mapColor).forceSolidOn().instrument(NoteBlockInstrument.BASEDRUM)
                        .noCollision().strength(0.5F).pushReaction(PushReaction.POPPED));

        this.blocks = Arrays.asList(
                baseBlock,
                baseStairs,
                baseSlab,
                baseWall,
                bricks,
                brickStairs,
                brickSlab,
                brickWall,
                polished,
                polishedStairs,
                polishedSlab,
                polishedWall,
                tiles,
                tileStairs,
                tileSlab,
                tileWall,
                pillar,
                button,
                pressurePlate
        );
    }
    
}
