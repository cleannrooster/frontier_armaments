package com.cleannrooster.frontierarmaments.mixin.client;

import com.cleannrooster.frontierarmaments.FrontierAttributes;
import net.minecraft.client.player.LocalPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

/// Reduces the movement penalty while using an item, per the ITEM_USE_MOVEMENT attribute (Thief set).
///
/// In 1.21.1 there is no `LocalPlayer#itemUseSpeedMultiplier()` method (that was extracted in a later
/// version). Instead `aiStep()` inlines `input.leftImpulse *= 0.2F; input.forwardImpulse *= 0.2F;` while
/// `isUsingItem() && !isPassenger()`. Both multipliers use the same `0.2F` constant and it appears
/// nowhere else in `aiStep`, so we [ModifyConstant] that constant, lerping it toward 1.0 by the
/// attribute fraction (0.5 = penalty halved). The handler runs once per impulse; the result is identical
/// for both.
@Mixin(LocalPlayer.class)
public abstract class LocalPlayerMixin {
    @ModifyConstant(method = "aiStep", constant = @Constant(floatValue = 0.2F))
    private float frontierArmaments$reduceItemUsePenalty(float itemUseMultiplier) {
        LocalPlayer self = (LocalPlayer) (Object) this;

        if (self.getAttribute(FrontierAttributes.itemUseMovement()) != null) {
            double removed = self.getAttributeValue(FrontierAttributes.itemUseMovement());
            if (removed > 0.0) {
                return (float) (itemUseMultiplier + removed * (1.0 - itemUseMultiplier));
            }
        }

        return itemUseMultiplier;
    }
}
