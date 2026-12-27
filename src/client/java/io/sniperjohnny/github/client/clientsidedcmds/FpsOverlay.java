package io.sniperjohnny.github.client.clientsidedcmds;

import net.fabricmc.fabric.api.client.command.v2.ClientCommandManager;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;

import java.util.Locale;

public class FpsOverlay {
    public void fpsOverlayLogic(){

    }

    public void initializeFpsOverlay(){
        ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) -> {
            dispatcher.register(ClientCommandManager.literal("fps").executes(context -> {
                context.getSource().sendFeedback(Component.literal("Called /clienttater with no arguments."));
                context.getSource().sendFeedback(Component.literal(String.format(Locale.ROOT, "%d fps", Minecraft.getInstance().getFps())));
                return 1;
            }));
        });
    }
}
