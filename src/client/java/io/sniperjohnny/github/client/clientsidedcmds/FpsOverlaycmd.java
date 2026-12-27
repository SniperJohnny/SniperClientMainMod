package io.sniperjohnny.github.client.clientsidedcmds;

import io.sniperjohnny.github.client.FpsOverlay;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandManager;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.minecraft.network.chat.Component;

public class FpsOverlaycmd {
    public static void registerFpsToggleCommand(){
        ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) -> {
            dispatcher.register(ClientCommandManager.literal("fps").executes(context -> {
                context.getSource().sendFeedback(Component.literal("Toggled Fps overlay"));
                FpsOverlay.toggleOverlay();
                return 1;
            }));
        });
    }
}
