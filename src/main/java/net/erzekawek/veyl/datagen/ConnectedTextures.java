package net.erzekawek.veyl.datagen;

import net.erzekawek.veyl.Veyl;
import net.erzekawek.veyl.blocks.CustomCTBlock;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.blockstates.MultiPartGenerator;
import net.minecraft.client.data.models.model.ModelLocationUtils;
import net.minecraft.client.data.models.model.ModelTemplate;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.data.models.model.TextureMapping;
import net.minecraft.client.data.models.model.TextureSlot;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.core.Direction;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;

import java.util.EnumSet;
import java.util.Optional;
import java.util.Set;

/**
 * Datagen helper for CustomCTBlock.
 *
 * Textures it expects (assets/<modid>/textures/block/):
 *   <block>.png, <block>_edge_0.png (top), _edge_1.png (right), _edge_2.png (bottom), _edge_3.png (left)
 *
 */
public final class ConnectedTextures {
    public static final Set<Direction> SIDES = EnumSet.of(Direction.NORTH, Direction.EAST, Direction.SOUTH, Direction.WEST);
    public static final Set<Direction> TOP = EnumSet.of(Direction.UP);
    public static final Set<Direction> BOTTOM = EnumSet.of(Direction.DOWN);
    public static final Set<Direction> ALL = EnumSet.allOf(Direction.class);

    /** Combine groups, e.g. union(SIDES, TOP). */
    @SafeVarargs
    public static Set<Direction> union(Set<Direction>... sets) {
        EnumSet<Direction> result = EnumSet.noneOf(Direction.class);
        for (Set<Direction> set : sets) result.addAll(set);
        return result;
    }

    private static final TextureSlot EDGE = TextureSlot.create("edge");

    /** For a face: the neighbour directions next to its top, right, bottom, left edge (seen from outside). */
    private static Direction[] edgeOrder(Direction face) {
        return switch (face) {
            case UP -> new Direction[] {
                    Direction.NORTH,
                    Direction.EAST,
                    Direction.SOUTH,
                    Direction.WEST
            };
            case DOWN -> new Direction[] {
                    Direction.SOUTH,
                    Direction.EAST,
                    Direction.NORTH,
                    Direction.WEST
            };
            case NORTH -> new Direction[] {
                    Direction.UP,
                    Direction.WEST,
                    Direction.DOWN,
                    Direction.EAST
            };
            case SOUTH -> new Direction[] {
                    Direction.UP,
                    Direction.EAST,
                    Direction.DOWN,
                    Direction.WEST
            };
            case EAST -> new Direction[] {
                    Direction.UP,
                    Direction.NORTH,
                    Direction.DOWN,
                    Direction.SOUTH
            };
            case WEST -> new Direction[] {
                    Direction.UP,
                    Direction.SOUTH,
                    Direction.DOWN,
                    Direction.NORTH}
            ;
        };
    }

    public static void create(BlockModelGenerators generator, Block block, Set<Direction> connectedFaces) {
        // base cube
        Identifier baseModel = ModelTemplates.CUBE_ALL.create(block, TextureMapping.cube(block), generator.modelOutput);

        MultiPartGenerator blockState = MultiPartGenerator.multiPart(block)
                .with(BlockModelGenerators.plainVariant(baseModel));

        for (Direction face : connectedFaces) {
            Direction[] neighbours = edgeOrder(face);
            for (int edgeIndex = 0; edgeIndex < 4; edgeIndex++) {
                Direction neighbour = neighbours[edgeIndex];
                String suffix = "_edge_" + face.getName() + "_" + neighbour.getName();

                ModelTemplate template = new ModelTemplate(
                        Optional.of(Veyl.id(
                                "block/ct/edge_" + face.getName() + "_" + neighbour.getName())),
                        Optional.empty(),
                        EDGE);

                TextureMapping textures = new TextureMapping()
                        .put(EDGE, new Material(ModelLocationUtils.getModelLocation(block, "_edge_" + edgeIndex)));

                Identifier edgeModel = template.create(
                        ModelLocationUtils.getModelLocation(block, suffix), textures, generator.modelOutput);

                blockState.with(
                        BlockModelGenerators.condition().term(CustomCTBlock.PROPERTY_BY_DIRECTION.get(neighbour), false),
                        BlockModelGenerators.plainVariant(edgeModel));
            }
        }

        generator.blockStateOutput.accept(blockState);
        generator.registerSimpleItemModel(block, baseModel);
    }

    private ConnectedTextures() {

    }
}
