// Port of Primitive Mobs by Daveyx0 (CC BY-NC 3.0). The original work has been modified (ported to Fabric 26.1.2).
package com.skd.primitivemenagerie.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import com.skd.primitivemenagerie.entity.monster.RocketCreeper;

import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;

/**
 * Fabric has no {@code LivingFallEvent}. The original used it to give rocket creepers fall immunity;
 * cancelling {@code causeFallDamage} for them keeps that behaviour.
 */
@Mixin(LivingEntity.class)
public abstract class LivingEntityFallMixin {

    @Inject(method = "causeFallDamage(DFLnet/minecraft/world/damagesource/DamageSource;)Z", at = @At("HEAD"), cancellable = true)
    private void primitiveMenagerie$cancelRocketCreeperFall(double fallDistance, float multiplier, DamageSource source,
            CallbackInfoReturnable<Boolean> cir) {
        if ((Object) this instanceof RocketCreeper) {
            cir.setReturnValue(false);
        }
    }
}
