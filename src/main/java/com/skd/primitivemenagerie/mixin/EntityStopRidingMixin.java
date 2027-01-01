// Port of Primitive Mobs by Daveyx0 (CC BY-NC 3.0). The original work has been modified (ported to Fabric 1.21.1).
package com.skd.primitivemenagerie.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import com.skd.primitivemenagerie.entity.monster.Harpy;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;

/**
 * Fabric has no {@code EntityMountEvent}. The original used it to stop a sneaking player from
 * dismounting a harpy; cancelling {@code stopRiding} in that situation keeps that behaviour.
 */
@Mixin(Entity.class)
public abstract class EntityStopRidingMixin {

    @Inject(method = "stopRiding", at = @At("HEAD"), cancellable = true)
    private void primitiveMenagerie$preventHarpyDismount(CallbackInfo ci) {
        Entity self = (Entity) (Object) this;

        if (self instanceof Player && self.isShiftKeyDown() && self.getVehicle() instanceof Harpy) {
            ci.cancel();
        }
    }
}
