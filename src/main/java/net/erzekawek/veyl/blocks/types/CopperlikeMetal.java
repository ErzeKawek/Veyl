package net.erzekawek.veyl.blocks.types;


import net.erzekawek.veyl.utils.block.ReadyBehaviours;
import net.erzekawek.veyl.utils.registry.UnifiedRegistry;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.material.MapColor;

import java.util.Arrays;
import java.util.List;
import java.util.function.Supplier;

public class CopperlikeMetal {

    public final String metalName;
    public final Item metalItem;
    public final Block oreBlock;
    public final Block deepslateOreBlock;
    public final Block baseBlock;
    public final Block cutBlock;
    public final Block cutStairs;
    public final Block cutSlab;
    public final Block chiseledBlock;
    public final Block bars;
    public final Block door;
    public final Block trapdoor;
    public final Block grateBlock;
    public final Block chains;
    public final Block bulb;
    public final List<Block> blocks;
    private final MapColor mapColor;

    public CopperlikeMetal(String modid, String name, Supplier<BlockBehaviour.Properties> props, MapColor mapColor) {
        this.metalName = name;
        this.mapColor = mapColor;

        metalItem = UnifiedRegistry.registerItem(modid, name + "_ingot");

        oreBlock = UnifiedRegistry.registerBlock(modid, name + "_ore", settings -> new Block(ReadyBehaviours.applyStoneSettings(settings).mapColor(mapColor)));
        deepslateOreBlock = UnifiedRegistry.registerBlock(modid, "deepslate_" + name + "_ore", settings -> new Block(ReadyBehaviours.applyDeepslateSettings(settings).mapColor(mapColor)));

        baseBlock = UnifiedRegistry.registerBlockWithSepProps(modid, name + "_block", props, Block::new);
        cutBlock = UnifiedRegistry.registerBlockWithSepProps(modid, "cut_" + name + "_block", props, Block::new);
        cutStairs = UnifiedRegistry.registerBlockWithSepProps(modid, "cut_" + name + "_stairs", props, settings -> new StairBlock(cutBlock.defaultBlockState(), settings));
        cutSlab = UnifiedRegistry.registerBlockWithSepProps(modid, "cut_" + name + "_slab", props, SlabBlock::new);
        chiseledBlock = UnifiedRegistry.registerBlockWithSepProps(modid, "chiseled_" + name, props, Block::new);
        bars = UnifiedRegistry.registerBlockWithSepProps(modid, name + "_bars", props, IronBarsBlock::new);
        door = UnifiedRegistry.registerBlockWithSepProps(modid, name + "_door", props, settings -> new DoorBlock(BlockSetType.IRON, settings));
        trapdoor = UnifiedRegistry.registerBlockWithSepProps(modid, name + "_trapdoor", props, settings -> new TrapDoorBlock(BlockSetType.IRON, settings));
        grateBlock = UnifiedRegistry.registerBlockWithSepProps(modid, name + "_grate", props, WaterloggedTransparentBlock::new);
        chains = UnifiedRegistry.registerBlockWithSepProps(modid, name + "_chains", props, ChainBlock::new);
        bulb = UnifiedRegistry.registerBlockWithSepProps(modid, name + "_bulb", props, CopperBulbBlock::new);

        blocks = Arrays.asList(
                oreBlock,
                deepslateOreBlock,
                baseBlock,
                cutBlock,
                cutStairs,
                cutSlab,
                chiseledBlock,
                bars,
                door,
                trapdoor,
                grateBlock,
                chains,
                bulb
        );
    }

}
