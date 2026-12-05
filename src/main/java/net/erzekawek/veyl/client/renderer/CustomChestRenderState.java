package net.erzekawek.veyl.client.renderer;

import net.minecraft.resources.Identifier;
import org.jspecify.annotations.Nullable;

public interface CustomChestRenderState {
    @Nullable Identifier veyl$getTexture();

    void veyl$setTexture(@Nullable Identifier texture);
}
