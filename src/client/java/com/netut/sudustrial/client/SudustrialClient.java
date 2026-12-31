package com.netut.sudustrial.client;

import com.netut.sudustrial.client.entity.FoxGirlMesh;
import com.netut.sudustrial.client.entity.FoxGirlRenderer;
import com.netut.sudustrial.register.entity.block.tnt.RegisterTntEntity;
import com.netut.sudustrial.register.entity.fox_girl.RegisterFoxGirlEntity;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.client.renderer.entity.TntRenderer;

public class SudustrialClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		// This entrypoint is suitable for setting up client-specific logic, such as rendering.
		EntityRenderers.register(RegisterTntEntity.CUSTOM_TNT, TntRenderer::new);
		ModelLayerRegistry.registerModelLayer(FoxGirlRenderer.LAYER, FoxGirlMesh::createBodyLayer);
		EntityRenderers.register(RegisterFoxGirlEntity.FOX_GIRL, FoxGirlRenderer::new);
	}
}
