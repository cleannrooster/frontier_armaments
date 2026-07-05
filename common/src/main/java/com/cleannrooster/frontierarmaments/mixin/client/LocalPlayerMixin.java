package com.cleannrooster.frontierarmaments.mixin.client;

import com.cleannrooster.frontierarmaments.FrontierAttributes;
import net.minecraft.client.player.LocalPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/// Reduces the movement penalty while using an item, per the ITEM_USE_MOVEMENT attribute (Thief set).
///
/// `itemUseSpeedMultiplier` is the ~0.2 factor `modifyInput` multiplies the movement input by while
/// using an item. We lerp it toward 1.0 by the attribute fraction (0.5 = penalty halved).
@Mixin(LocalPlayer.class)
public abstract class LocalPlayerMixin {
    @Inject(method = "itemUseSpeedMultiplier", at = @At("RETURN"), cancellable = true)
    private void frontierArmaments$reduceItemUsePenalty(CallbackInfoReturnable<Float> cir) {
        LocalPlayer self = (LocalPlayer) (Object) this;

        if (self.getAttribute(FrontierAttributes.ITEM_USE_MOVEMENT) != null) {
            double removed = self.getAttributeValue(FrontierAttributes.ITEM_USE_MOVEMENT);
            if (removed > 0.0) {
                float base = cir.getReturnValue();
                cir.setReturnValue((float) (base + removed * (1.0 - base)));
            }
        }
    }
}
