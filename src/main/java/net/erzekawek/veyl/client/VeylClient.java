package net.erzekawek.veyl.client;

import net.erzekawek.veyl.utils.registry.VeylBlockEntities;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import net.minecraft.client.renderer.blockentity.ChestRenderer;

public class VeylClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        BlockEntityRenderers.register(VeylBlockEntities.CHEST, ChestRenderer::new);
    }
}
