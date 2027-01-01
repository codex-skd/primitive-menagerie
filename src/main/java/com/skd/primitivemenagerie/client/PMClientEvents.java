// Port of Primitive Mobs by Daveyx0 (CC BY-NC 3.0). The original work has been modified (ported to Minecraft Forge 26.2).
package com.skd.primitivemenagerie.client;

import com.skd.primitivemenagerie.entity.monster.BabySpider;
import com.skd.primitivemenagerie.network.PrimitiveJumpingPayload;

import net.minecraft.client.Minecraft;
import net.minecraftforge.client.event.InputEvent;
import com.skd.primitivemenagerie.network.PMNetwork;

/**
 * Client-only input handler, replacing the original {@code KeyInputEvent} handler. Pressing the jump
 * key while riding a Baby Spider sends the {@link PrimitiveJumpingPayload} to the server.
 *
 * @author Daveyx0
 */
public final class PMClientEvents {

    private PMClientEvents() {}

    /** Registers the handler on the game event bus (client only). */
    public static void register() {
        InputEvent.Key.BUS.addListener(PMClientEvents::onKeyInput);
    }

    private static void onKeyInput(InputEvent.Key event) {
        Minecraft minecraft = Minecraft.getInstance();

        if (minecraft.player == null || minecraft.gui.screen() != null) {
            return;
        }

        if (event.getAction() == 1 /* GLFW_PRESS */ && minecraft.options.keyJump.isDown()
                && minecraft.player.getVehicle() instanceof BabySpider) {
            PMNetwork.sendToServer(new PrimitiveJumpingPayload(minecraft.player.getUUID()));
        }
    }
}
