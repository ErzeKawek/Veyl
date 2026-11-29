package net.erzekawek.veyl.datagen;

import net.erzekawek.veyl.types.SimpleMaterial;
import net.erzekawek.veyl.types.VeylWood.*;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.model.TexturedModel;
import net.minecraft.world.level.block.Block;

public class DatagenHelpers {

    public static void generateMaterialModels(
            BlockModelGenerators gen,
            SimpleMaterial material
    ) {
        gen.family(material.baseBlock).stairs(material.baseStairs).slab(material.baseSlab).wall(material.baseWall);

        gen.family(material.bricks).stairs(material.brickStairs).slab(material.brickSlab).wall(material.brickWall);

        gen.family(material.polished).stairs(material.polishedStairs).slab(material.polishedSlab).wall(material.polishedWall).button(material.button).pressurePlate(material.pressurePlate);

        gen.family(material.tiles).stairs(material.tileStairs).slab(material.tileSlab).wall(material.tileWall);

        gen.createAxisAlignedPillarBlock(material.pillar, TexturedModel.COLUMN);
    }

    public static void createPillar(
            BlockModelGenerators gen,
            Block block
    ) {
        gen.createAxisAlignedPillarBlock(block, TexturedModel.COLUMN);
    }

}
