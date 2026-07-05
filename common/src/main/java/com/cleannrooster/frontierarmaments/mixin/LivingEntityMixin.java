package com.cleannrooster.frontierarmaments.mixin;

import com.cleannrooster.frontierarmaments.entity.AbstractFirecannonShot;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/// Applies firecannon-family armor penetration.
///
/// `getDamageAfterArmorAbsorb` returns the damage left after armor mitigation; for a shot with an
/// [AbstractFirecannonShot#armorPierceFraction], we give back that fraction of the amount the armor
/// blocked (e.g. 0.4 = the armor is 40% less effective against this shot).
@Mixin(LivingEntity.class)
public class LivingEntityMixin {
    @Inject(method = "getDamageAfterArmorAbsorb", at = @At("RETURN"), cancellable = true)
    private void frontierArmaments$firecannonArmorPen(DamageSource source, float damage, CallbackInfoReturnable<Float> cir) {
        if (source.getDirectEntity() instanceof AbstractFirecannonShot shot) {
            float pierce = shot.armorPierceFraction();

            if (pierce > 0.0f) {
                float afterArmor = cir.getReturnValue();
                float mitigated = damage - afterArmor;

                if (mitigated > 0.0f) {
                    cir.setReturnValue(afterArmor + mitigated * pierce);
                }
            }
        }
    }
}
