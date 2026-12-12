package net.erzekawek.veyl.blocks.types;


import net.erzekawek.veyl.utils.block.ReadyBehaviours;
import net.erzekawek.veyl.utils.registry.UnifiedRegistry;
import net.fabricmc.fabric.api.object.builder.v1.block.type.BlockSetTypeBuilder;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.material.MapColor;

import java.util.Arrays;
import java.util.List;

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

    public CopperlikeMetal(String modid, String name, BlockBehaviour.Properties props, MapColor mapColor) {
        this.metalName = name;
        this.mapColor = mapColor;

        metalItem = UnifiedRegistry.registerItem(modid, name + "_ingot");

        oreBlock = UnifiedRegistry.registerBlock(modid, name + "_ore", settings -> new Block(ReadyBehaviours.applyStoneSettings(settings).mapColor(mapColor)));
        deepslateOreBlock = UnifiedRegistry.registerBlock(modid, "deepslate_" + name + "_ore", settings -> new Block(ReadyBehaviours.applyDeepslateSettings(settings).mapColor(mapColor)));
        baseBlock = UnifiedRegistry.registerBlock(modid, name + "_block", settings -> new Block(props));
        cutBlock = UnifiedRegistry.registerBlock(modid, "cut_" + name + "_block", settings -> new Block(props));
        cutStairs = UnifiedRegistry.registerBlock(modid, "cut_" + name + "_stairs", settings -> new StairBlock(cutBlock.defaultBlockState(), props));
        cutSlab = UnifiedRegistry.registerBlock(modid, "cut_" + name + "_slab", settings -> new SlabBlock(props));

        chiseledBlock = UnifiedRegistry.registerBlock(modid, "chiseled_" + name, settings -> new Block(props));
        bars = UnifiedRegistry.registerBlock(modid, name + "_bars", settings -> new IronBarsBlock(props));

        door = UnifiedRegistry.registerBlock(modid, name + "_door", settings -> new DoorBlock(BlockSetType.IRON, props));
        trapdoor = UnifiedRegistry.registerBlock(modid, name + "_trapdoor", settings -> new TrapDoorBlock(BlockSetType.IRON, props));

        grateBlock = UnifiedRegistry.registerBlock(modid, name + "_grate", settings -> new WaterloggedTransparentBlock(props));

        chains = UnifiedRegistry.registerBlock(modid, name + "_chains", settings -> new ChainBlock(props));

        bulb = UnifiedRegistry.registerBlock(modid, name + "_bulb", settings -> new CopperBulbBlock(props));

        blocks = Arrays.asList(
                oreBlock,
                deepslateOreBlock,
                baseBlock,
                cutBlock,
                cutSlab,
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
