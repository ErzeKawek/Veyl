package net.erzekawek.veyl.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.erzekawek.veyl.blocks.vanillabases.Chest;
import net.erzekawek.veyl.client.renderer.CustomChestRenderState;
import net.minecraft.client.renderer.blockentity.ChestRenderer;
import net.minecraft.client.renderer.blockentity.state.ChestRenderState;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.resources.model.sprite.SpriteId;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.properties.ChestType;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ChestRenderer.class)
public class ChestRendererMixin {

    @Inject(method = "extractRenderState(Lnet/minecraft/world/level/block/entity/BlockEntity;"
                    + "Lnet/minecraft/client/renderer/blockentity/state/ChestRenderState;"
                    + "FLnet/minecraft/world/phys/Vec3;"
                    + "Lnet/minecraft/client/renderer/feature/ModelFeatureRenderer$CrumblingOverlay;)V",
            at = @At("TAIL")
    )
    private void edenring$markCustomChest(
            BlockEntity blockEntity,
            ChestRenderState state,
            float partialTicks,
            Vec3 cameraPosition,
            ModelFeatureRenderer.CrumblingOverlay breakProgress,
            CallbackInfo ci
    ) {
        CustomChestRenderState duck = (CustomChestRenderState) state;
        if (blockEntity instanceof Chest.Entity) {
            Identifier id = BuiltInRegistries.BLOCK.getKey(blockEntity.getBlockState().getBlock());
            duck.veyl$setTexture(Identifier.fromNamespaceAndPath(id.getNamespace(), "entity/chest/" + id.getPath()));
        } else {
            duck.veyl$setTexture(null);
        }
    }

    @WrapOperation(
            method = "submit(Lnet/minecraft/client/renderer/blockentity/state/ChestRenderState;"
                    + "Lcom/mojang/blaze3d/vertex/PoseStack;"
                    + "Lnet/minecraft/client/renderer/SubmitNodeCollector;"
                    + "Lnet/minecraft/client/renderer/state/level/CameraRenderState;)V",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/renderer/Sheets;chooseSprite("
                            + "Lnet/minecraft/client/renderer/blockentity/state/ChestRenderState$ChestMaterialType;"
                            + "Lnet/minecraft/world/level/block/state/properties/ChestType;)"
                            + "Lnet/minecraft/client/resources/model/sprite/SpriteId;"
            )
    )
    private SpriteId edenring$customSprite(
            ChestRenderState.ChestMaterialType material,
            ChestType type,
            Operation<SpriteId> original,
            @Local(argsOnly = true) ChestRenderState state
    ) {
        SpriteId vanilla = original.call(material, type);
        Identifier base = ((CustomChestRenderState) state).veyl$getTexture();
        if (base == null) {
            return vanilla;
        }
        String suffix = switch (type) {
            case SINGLE -> "";
            case LEFT -> "_left";
            case RIGHT -> "_right";
        };
        return new SpriteId(vanilla.atlasLocation(), base.withSuffix(suffix));
    }
}
