package io.sniperjohnny.github.client;

import io.sniperjohnny.github.SniperClient;
import io.sniperjohnny.github.client.clientsidedcmds.FpsOverlaycmd;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.resources.Identifier;

public class SniperClientClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		new FpsOverlaycmd().registerFpsToggleCommand();
        FpsOverlay fpsOverlay = new FpsOverlay();
		PingOverlay pingOverlay = new PingOverlay();
		HudElementRegistry.addLast(Identifier.fromNamespaceAndPath(SniperClient.MOD_ID, "fps"), fpsOverlay.hudLayer());
		HudElementRegistry.addLast(Identifier.fromNamespaceAndPath(SniperClient.MOD_ID, "ping"), pingOverlay.hudLayer());
	}

}