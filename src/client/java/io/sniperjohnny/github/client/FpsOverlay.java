package io.sniperjohnny.github.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElement;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.util.ARGB;
import net.minecraft.util.Mth;
import net.minecraft.util.Util;
import org.joml.Matrix3x2fStack;

import java.util.Locale;

public class FpsOverlay{
    public static boolean overlay_Wanted = true;
    public float totalTickProgress = 0f;
    public HudElement hudLayer() {
        return (graphics, deltaTracker) -> {
            // :::hudLayer

            if (!overlay_Wanted) {
                return;
            }

            // :::hudLayer
            // :::2
            Matrix3x2fStack matrices = graphics.pose();

            // Store the total tick delta in a field, so we can use it later.
            totalTickProgress += deltaTracker.getGameTimeDeltaPartialTick(true);

            // Push a new matrix onto the stack.
            matrices.pushMatrix();
            // :::2

            // :::2
            // Scale the matrix by 0.5 to make the triangle smaller and larger over time.
            float scaleAmount = Mth.sin(totalTickProgress / 10F) / 2F + 1.5F;

            // Apply the scaling amount to the matrix.
            // We don't need to scale the Z axis since it's on the HUD and 2D.
            matrices.scale(scaleAmount, scaleAmount);
            // :::2
            matrices.scale(1 / scaleAmount, 1 / scaleAmount);
            matrices.translate(60f, 60f);
            // :::3
            // Lerp between 0 and 360 degrees over time.
            /*
            float rotationAmount = totalTickProgress / 50F % 360;
            matrices.rotate(rotationAmount);
            // Shift entire square so that it rotates in its center.
            matrices.translate(-20f, -40f);

             */
            // :::3
            // :::hudLayer
            //graphics.fillGradient(5, 35, 35, 60, 0xFF414141, 0xFF000000);

            // :::hudLayer
            // :::2
            // We do not need to manually write to the buffer. GuiGraphics methods write to GUI buffer in `GuiRenderer` at the end of preparation.
            graphics.drawString(Minecraft.getInstance().font,
                    String.format(Locale.ROOT, "%d fps", Minecraft.getInstance().getFps()), 0, 0, 0xFFFFFFFF, true);
            // Pop our matrix from the stack.
            matrices.popMatrix();
            // :::2
        };
    }
    public static void toggleOverlay(){
        overlay_Wanted = !overlay_Wanted;
    }
}
