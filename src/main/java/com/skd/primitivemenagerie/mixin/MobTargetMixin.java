// Port of Primitive Mobs by Daveyx0 (CC BY-NC 3.0). The original work has been modified (ported to Fabric 1.21.1).
package com.skd.primitivemenagerie.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

import com.skd.primitivemenagerie.core.PMEvents;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;

/**
 * Fabric has no {@code LivingChangeTargetEvent}. The original used it to prevent sheepman haters
 * from targeting sheepmen and mobs from targeting a player in full camouflage armor from far away,
 * so the proposed target is filtered before {@code Mob.setTarget} stores it.
 */
@Mixin(Mob.class)
public abstract class MobTargetMixin {

    @ModifyVariable(method = "setTarget", at = @At("HEAD"), argsOnly = true)
    private LivingEntity primitiveMenagerie$filterTarget(LivingEntity target) {
        return PMEvents.filterTarget((Mob) (Object) this, target);
    }
}
