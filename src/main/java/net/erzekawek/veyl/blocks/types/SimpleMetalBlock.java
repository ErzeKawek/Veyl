package net.erzekawek.veyl.blocks.types;

import net.erzekawek.veyl.utils.block.ReadyBehaviours;
import net.erzekawek.veyl.utils.registry.UnifiedRegistry;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;

import java.util.Arrays;
import java.util.List;
import java.util.function.Supplier;

public class SimpleMetalBlock {

    public final String metalName;
    public final Item metalItem;
    public final Block oreBlock;
    public final Block deepslateOreBlock;
    public final Block baseBlock;
    public final List<Block> blocks;
    private final MapColor mapColor;


    public SimpleMetalBlock(String modid, String name, Supplier<BlockBehaviour.Properties> props, MapColor mapColor) {
        this.metalName = name;
        this.mapColor = mapColor;

        metalItem = UnifiedRegistry.registerItem(modid, name + "_ingot");

        oreBlock = UnifiedRegistry.registerBlock(modid, name + "_ore",
                settings -> new Block(ReadyBehaviours.applyStoneSettings(settings).mapColor(mapColor)));
        deepslateOreBlock = UnifiedRegistry.registerBlock(modid, "deepslate_" + name + "_ore",
                settings -> new Block(ReadyBehaviours.applyDeepslateSettings(settings).mapColor(mapColor)));
        baseBlock = UnifiedRegistry.registerBlockWithSepProps(modid, name + "_block", props, Block::new);

        blocks = Arrays.asList(oreBlock, deepslateOreBlock, baseBlock);
    }
}
