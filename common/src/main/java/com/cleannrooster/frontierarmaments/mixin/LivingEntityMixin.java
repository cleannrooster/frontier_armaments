package com.cleannrooster.frontierarmaments.mixin;

import com.cleannrooster.frontierarmaments.FrontierAttributes;
import com.cleannrooster.frontierarmaments.entity.AbstractFirecannonShot;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/// Applies firecannon-family armor penetration.
///
/// `getDamageAfterArmorAbsorb` returns the damage left after armor mitigation; for a shot with an
/// [AbstractFirecannonShot#armorPierceFraction], we give back that fraction of the amount the armor
/// blocked (e.g. 0.4 = the armor is 40% less effective against this shot).
@Mixin(LivingEntity.class)
public class LivingEntityMixin {
    /// Sanguine set: scales incoming healing by the HEALING_RECEIVED attribute (+20% full set).
    @ModifyVariable(method = "heal", at = @At("HEAD"), argsOnly = true)
    private float frontierArmaments$scaleHealing(float amount) {
        LivingEntity self = (LivingEntity) (Object) this;
        if (self.getAttribute(FrontierAttributes.healingReceived()) != null) {
            double bonus = self.getAttributeValue(FrontierAttributes.healingReceived());
            if (bonus != 0.0) {
                return (float) (amount * (1.0 + bonus));
            }
        }
        return amount;
    }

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
