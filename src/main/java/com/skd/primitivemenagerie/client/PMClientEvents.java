// Port of Primitive Mobs by Daveyx0 (CC BY-NC 3.0). The original work has been modified (ported to Fabric 26.2).
package com.skd.primitivemenagerie.client;

import com.skd.primitivemenagerie.entity.monster.BabySpider;
import com.skd.primitivemenagerie.network.PMNetwork;
import com.skd.primitivemenagerie.network.PrimitiveJumpingPayload;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.Minecraft;

/**
 * Client-only input handler, replacing the original {@code KeyInputEvent} handler. Pressing the jump
 * key while riding a Baby Spider sends the {@link PrimitiveJumpingPayload} to the server.
 *
 * @author Daveyx0
 */
public final class PMClientEvents {

    private static boolean jumpWasDown = false;

    private PMClientEvents() {}

    /** Registers the handler on the client tick event (client only). */
    public static void register() {
        ClientTickEvents.END_CLIENT_TICK.register(PMClientEvents::onClientTick);
    }

    private static void onClientTick(Minecraft minecraft) {
        boolean jumpDown = minecraft.options.keyJump.isDown();

        if (jumpDown && !jumpWasDown && minecraft.player != null && minecraft.gui.screen() == null
                && minecraft.player.getVehicle() instanceof BabySpider) {
            PMNetwork.sendToServer(new PrimitiveJumpingPayload(minecraft.player.getUUID()));
        }

        jumpWasDown = jumpDown;
    }
}
