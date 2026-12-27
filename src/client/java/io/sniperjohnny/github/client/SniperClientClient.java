package io.sniperjohnny.github.client;

import io.sniperjohnny.github.client.clientsidedcmds.FpsOverlay;
import net.fabricmc.api.ClientModInitializer;

public class SniperClientClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		new FpsOverlay().initializeFpsOverlay();
	}
}