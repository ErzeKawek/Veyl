package net.erzekawek.veyl.mixin;

import net.erzekawek.veyl.client.renderer.CustomChestRenderState;
import net.minecraft.client.renderer.blockentity.state.ChestRenderState;
import net.minecraft.resources.Identifier;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(ChestRenderState.class)
public class ChestRenderStateMixin implements CustomChestRenderState {
    @Unique
    private Identifier veyl$texture;

    @Override
    public @Nullable Identifier veyl$getTexture() {
        return this.veyl$texture;
    }

    @Override
    public void veyl$setTexture(@Nullable Identifier texture) {
        this.veyl$texture = texture;
    }
}
