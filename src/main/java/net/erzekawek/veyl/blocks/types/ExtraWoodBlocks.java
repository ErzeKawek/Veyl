package net.erzekawek.veyl.blocks.types;

import net.erzekawek.veyl.blocks.vanillabases.Barrel;
import net.erzekawek.veyl.blocks.vanillabases.Chest;
import net.erzekawek.veyl.blocks.vanillabases.CraftingTable;
import net.erzekawek.veyl.utils.registry.UnifiedRegistry;
import net.fabricmc.fabric.api.registry.FlammableBlockRegistry;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.ComposterBlock;
import net.minecraft.world.level.block.LadderBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;

import java.util.Arrays;
import java.util.List;

public class ExtraWoodBlocks {
    
    public static class Extras {
        public final String baseName;
        public final Block ladder;
        public final Block chest;
        public final Block craftingTable;
        public final Block barrel;
        public final Block composter;
        public final Block bookshelf;
        // public final Block barStool;
        // public final Block taburet;
        // public final Block chair;
        public final List<Block> blocks;
        private final MapColor woodColor;

        public Extras(String modid, String baseName, MapColor woodColor) {
            this.baseName = baseName;
            this.woodColor = woodColor;

            ladder = UnifiedRegistry.registerSpecialBlockItem(
                    modid,
                    baseName + "_ladder",
                    settings -> new LadderBlock(
                            settings
                                    .strength(0.4F)
                                    .sound(SoundType.LADDER)
                                    .noOcclusion()
                                    .pushReaction(PushReaction.POPPED)
                    ),
                    (block, id) -> new BlockItem(
                            block,
                            new Item.Properties()
                                    .setId(id.item())
                                    .useBlockDescriptionPrefix()
                                    .requiredFeatures(block.requiredFeatures())
                                    .cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS)
                    )
            );

            chest = UnifiedRegistry.registerSpecialBlockItem(
                    modid,
                    baseName + "_chest",
                    settings -> new Chest(
                            settings.mapColor(woodColor)
                                    .instrument(NoteBlockInstrument.BASS)
                                    .strength(2.5F)
                                    .sound(SoundType.WOOD)
                                    .ignitedByLava()
                    ),
                    (block, id) -> new BlockItem(
                            block,
                            new Item.Properties()
                                    .setId(id.item())
                                    .useBlockDescriptionPrefix()
                                    .requiredFeatures(block.requiredFeatures())
                                    .cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS)
                    )
            );
            craftingTable = UnifiedRegistry.registerSpecialBlockItem(
                    modid,
                    baseName + "_crafting_table",
                    settings -> new CraftingTable(
                            settings.mapColor(woodColor)
                                    .instrument(NoteBlockInstrument.BASS)
                                    .strength(2.5F)
                                    .sound(SoundType.WOOD)
                                    .ignitedByLava()
                    ),
                    (block, id) -> new BlockItem(
                            block,
                            new Item.Properties()
                                    .setId(id.item())
                                    .useBlockDescriptionPrefix()
                                    .requiredFeatures(block.requiredFeatures())
                                    .cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS)
                    )
            );
            barrel = UnifiedRegistry.registerSpecialBlockItem(
                    modid,
                    baseName + "_barrel",
                    settings -> new Barrel(
                            settings.mapColor(woodColor)
                                    .instrument(NoteBlockInstrument.BASS)
                                    .strength(2.5F)
                                    .sound(SoundType.WOOD)
                                    .ignitedByLava()
                    ),
                    (block, id) -> new BlockItem(
                            block,
                            new Item.Properties()
                                    .setId(id.item())
                                    .useBlockDescriptionPrefix()
                                    .requiredFeatures(block.requiredFeatures())
                                    .cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS)
                    )
            );
            composter = UnifiedRegistry.registerSpecialBlockItem(
                    modid,
                    baseName + "_composter",
                    settings -> new ComposterBlock(
                            settings.mapColor(woodColor)
                                    .strength(0.6F)
                                    .sound(SoundType.WOOD)
                                    .ignitedByLava()
                    ),
                    (block, id) -> new BlockItem(
                            block,
                            new Item.Properties()
                                    .setId(id.item())
                                    .useBlockDescriptionPrefix()
                                    .requiredFeatures(block.requiredFeatures())
                                    .cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS)
                    )
            );

            bookshelf = UnifiedRegistry.registerSpecialBlockItem(
                    modid,
                    baseName + "_bookshelf",
                    settings -> new Block(
                            settings.mapColor(woodColor)
                                    .instrument(NoteBlockInstrument.BASS)
                                    .strength(1.5F)
                                    .sound(SoundType.WOOD)
                                    .ignitedByLava()
                    ),
                    (block, id) -> new BlockItem(
                            block,
                            new Item.Properties()
                                    .setId(id.item())
                                    .useBlockDescriptionPrefix()
                                    .requiredFeatures(block.requiredFeatures())
                                    .cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS)
                    )
            );

            FlammableBlockRegistry.getDefaultInstance().add(bookshelf, 30, 20);

            blocks = Arrays.asList(
                    ladder,
                    chest,
                    craftingTable,
                    barrel,
                    composter,
                    bookshelf
            );

        }
    }
}
