package net.erzekawek.veyl.utils.registry;

import net.erzekawek.veyl.Veyl;
import net.erzekawek.veyl.blocks.vanillabases.Barrel;
import net.erzekawek.veyl.blocks.vanillabases.Chest;
import net.erzekawek.veyl.blocks.vanillabases.Shelf;
import net.erzekawek.veyl.entity.ChairEntity;
import net.erzekawek.veyl.blocks.vanillabases.Signs.*;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.level.block.entity.BlockEntityType;

public class VeylBlockEntities {

    private VeylBlockEntities() {

    }

    public static final EntityType<ChairEntity> CHAIR = UnifiedRegistry.registerEntity(
            Veyl.id("chair"), EntityType.Builder
                    .of(ChairEntity::new, MobCategory.MISC)
                    .sized(0.5F, 0.8F)
                    .fireImmune()
                    .noSummon()
    );

    public static final BlockEntityType<VeylSignBlockEntity> SIGN = Registry.register(
            BuiltInRegistries.BLOCK_ENTITY_TYPE,
            Veyl.id("sign"),
            FabricBlockEntityTypeBuilder.create(
                    VeylSignBlockEntity::new
            ).build(null));

    public static final BlockEntityType<VeylHangingSignBlockEntity> HANGING_SIGN = Registry.register(
            BuiltInRegistries.BLOCK_ENTITY_TYPE,
            Veyl.id("hanging_sign"),
            FabricBlockEntityTypeBuilder.create(
                    VeylHangingSignBlockEntity::new
            ).build(null));

    public static final BlockEntityType<Shelf.Entity> SHELF = Registry.register(
            BuiltInRegistries.BLOCK_ENTITY_TYPE,
            Veyl.id("shelf"),
            FabricBlockEntityTypeBuilder.create(
                    Shelf.Entity::new
            ).build(null));

    public static final BlockEntityType<Chest.Entity> CHEST = Registry.register(
            BuiltInRegistries.BLOCK_ENTITY_TYPE,
            Veyl.id("chest"),
            FabricBlockEntityTypeBuilder.create(
                    Chest.Entity::new
            ).build(null)
    );

    public static final BlockEntityType<Barrel.Entity> BARREL = Registry.register(
            BuiltInRegistries.BLOCK_ENTITY_TYPE,
            Veyl.id("barrel"),
            FabricBlockEntityTypeBuilder.create(
                    Barrel.Entity::new
            ).build(null)
    );

    public static void init() {
    }
}
