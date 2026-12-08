package net.erzekawek.veyl.datagen;

import net.erzekawek.veyl.Veyl;
import net.erzekawek.veyl.blocks.types.ExtraWoodBlocks;
import net.erzekawek.veyl.blocks.types.SimpleMaterial;
import net.erzekawek.veyl.blocks.types.SimpleMetalBlock;
import net.erzekawek.veyl.blocks.types.SimpleWood;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.MultiVariant;
import net.minecraft.client.data.models.blockstates.MultiPartGenerator;
import net.minecraft.client.data.models.blockstates.MultiVariantGenerator;
import net.minecraft.client.data.models.blockstates.PropertyDispatch;
import net.minecraft.client.data.models.model.*;
import net.minecraft.client.renderer.special.ChestSpecialRenderer;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.ComposterBlock;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;

import java.util.Optional;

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

    public static void createBarrel(BlockModelGenerators gen, Block barrel) {
        TextureMapping closedTex = new TextureMapping()
                .put(TextureSlot.TOP, TextureMapping.getBlockTexture(barrel, "_top"))
                .put(TextureSlot.SIDE, TextureMapping.getBlockTexture(barrel, "_side"))
                .put(TextureSlot.BOTTOM, TextureMapping.getBlockTexture(barrel, "_bottom"));
        TextureMapping openTex = new TextureMapping()
                .put(TextureSlot.TOP, TextureMapping.getBlockTexture(barrel, "_top_open"))
                .put(TextureSlot.SIDE, TextureMapping.getBlockTexture(barrel, "_side"))
                .put(TextureSlot.BOTTOM, TextureMapping.getBlockTexture(barrel, "_bottom"));

        Identifier closed = ModelTemplates.CUBE_BOTTOM_TOP.create(barrel, closedTex, gen.modelOutput);
        Identifier open = ModelTemplates.CUBE_BOTTOM_TOP.createWithSuffix(barrel, "_open", openTex, gen.modelOutput);

        gen.blockStateOutput.accept(
                MultiVariantGenerator.dispatch(barrel)
                        .with(PropertyDispatch.initial(BlockStateProperties.FACING, BlockStateProperties.OPEN)
                                .generate((facing, isOpen) -> {
                                    MultiVariant v = BlockModelGenerators.plainVariant(isOpen ? open : closed);
                                    return switch (facing) {
                                        case DOWN -> v.with(BlockModelGenerators.X_ROT_180);
                                        case UP -> v;
                                        case NORTH -> v.with(BlockModelGenerators.X_ROT_90);
                                        case EAST -> v.with(BlockModelGenerators.X_ROT_90).with(BlockModelGenerators.Y_ROT_90);
                                        case SOUTH -> v.with(BlockModelGenerators.X_ROT_90).with(BlockModelGenerators.Y_ROT_180);
                                        case WEST -> v.with(BlockModelGenerators.X_ROT_90).with(BlockModelGenerators.Y_ROT_270);
                                    };
                                }))
        );
        gen.registerSimpleItemModel(barrel, closed);
    }

    public static void createComposter(BlockModelGenerators gen, Block composter) {
        ModelTemplate template = new ModelTemplate(
                Optional.of(Identifier.withDefaultNamespace("block/composter")),
                Optional.empty(),
                TextureSlot.PARTICLE, TextureSlot.BOTTOM, TextureSlot.SIDE, TextureSlot.TOP, TextureSlot.INSIDE);

        Identifier base = template.create(composter, new TextureMapping()
                        .put(TextureSlot.PARTICLE, TextureMapping.getBlockTexture(composter, "_side"))
                        .put(TextureSlot.BOTTOM, TextureMapping.getBlockTexture(composter, "_bottom"))
                        .put(TextureSlot.SIDE, TextureMapping.getBlockTexture(composter, "_side"))
                        .put(TextureSlot.TOP, TextureMapping.getBlockTexture(composter, "_top"))
                        .put(TextureSlot.INSIDE, TextureMapping.getBlockTexture(composter, "_inside")),
                gen.modelOutput);

        MultiPartGenerator gens = MultiPartGenerator.multiPart(composter)
                .with(BlockModelGenerators.plainVariant(base));
        for (int level = 1; level <= 7; level++) {
            gens.with(BlockModelGenerators.condition().term(ComposterBlock.LEVEL, level),
                    BlockModelGenerators.plainVariant(
                            Identifier.withDefaultNamespace("block/composter_contents" + level)));
        }
        gens.with(BlockModelGenerators.condition().term(ComposterBlock.LEVEL, 8),
                BlockModelGenerators.plainVariant(
                        Identifier.withDefaultNamespace("block/composter_contents_ready")));

        gen.blockStateOutput.accept(gens);
        gen.registerSimpleItemModel(composter, base);
    }

    public static void createChest(BlockModelGenerators gen, Block chest, Block particle, String modid, String baseName) {
        gen.createParticleOnlyBlock(chest, particle);

        Item item = chest.asItem();
        Identifier base = ModelTemplates.CHEST_INVENTORY.create(item, TextureMapping.particle(particle), gen.modelOutput);

        gen.itemModelOutput.accept(item, ItemModelUtils.specialModel(
                base,
                new ChestSpecialRenderer.Unbaked(Identifier.fromNamespaceAndPath(modid, baseName))));
    }

    public static void createLadder(BlockModelGenerators gen, Block ladder) {
        ModelTemplate template = new ModelTemplate(
                Optional.of(Veyl.id("block/bases/ladder_base")),
                Optional.empty(),
                TextureSlot.TEXTURE);

        Identifier model = template.create(ladder, TextureMapping.defaultTexture(ladder), gen.modelOutput);

        gen.blockStateOutput.accept(MultiVariantGenerator
                .dispatch(ladder, BlockModelGenerators.plainVariant(model))
                .with(BlockModelGenerators.ROTATION_HORIZONTAL_FACING));
    }

    public static void createBookshelf(BlockModelGenerators gen, Block bookshelf, Block planks) {
        TextureMapping textures = new TextureMapping()
                .put(TextureSlot.SIDE, new Material(ModelLocationUtils.getModelLocation(bookshelf)))
                .put(TextureSlot.END, new Material(ModelLocationUtils.getModelLocation(planks)));

        Identifier model = ModelTemplates.CUBE_COLUMN.create(bookshelf, textures, gen.modelOutput);

        gen.blockStateOutput.accept(BlockModelGenerators.createSimpleBlock(
                bookshelf, BlockModelGenerators.plainVariant(model)));
        gen.registerSimpleItemModel(bookshelf, model);
    }

    public static void createWoodModels(
            BlockModelGenerators gen,
            SimpleWood.SimpleWoodset wood
    ) {
        gen.woodProvider(wood.log).log(wood.log).wood(wood.wood);
        gen.woodProvider(wood.strippedLog).log(wood.strippedLog)
                .wood(wood.strippedWood);
        gen.family(wood.planks).stairs(wood.stairs)
                .slab(wood.slab).fence(wood.fence).fenceGate(wood.gate).button(wood.button)
                .pressurePlate(wood.pressurePlate);
        //blockModelGenerator.family(wood.strippedLog).sign(wood.sign).hangingSign(wood.hangingSign);
        gen.createDoor(wood.door);
        gen.createTrapdoor(wood.trapdoor);
        gen.createShelf(wood.shelf, wood.strippedLog);
    }

    public static void createExtraWoodModels(
            String modid,
            BlockModelGenerators gen,
            SimpleWood.SimpleWoodset wood,
            ExtraWoodBlocks.Extras extras
    ) {
        gen.createCraftingTableLike(extras.craftingTable, wood.planks, TextureMapping::craftingTable);
        DatagenHelpers.createBarrel(gen, extras.barrel);
        DatagenHelpers.createComposter(gen, extras.composter);
        DatagenHelpers.createChest(gen, extras.chest, wood.planks, modid, extras.baseName + "_chest");
        DatagenHelpers.createLadder(gen, extras.ladder);
        createBookshelf(gen, extras.bookshelf, wood.planks);
    }

    public static void createMetallicModels(
            BlockModelGenerators gen,
            SimpleMetalBlock metal
    ) {
        gen.createTrivialCube(metal.baseBlock);
        gen.createTrivialCube(metal.oreBlock);
        gen.createTrivialCube(metal.deepslateOreBlock);
    }

}
