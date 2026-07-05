package com.cleannrooster.frontierarmaments.mixin;

import com.cleannrooster.frontierarmaments.FrontierAttributes;
import com.cleannrooster.frontierarmaments.item.FrontierFirearmItem;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/// Applies the RELOAD_SPEED attribute to firearm charge time (Artillerist set gives 15% faster reload).
@Mixin(CrossbowItem.class)
public class CrossbowItemMixin {
    @Inject(method = "getChargeDuration", at = @At("RETURN"), cancellable = true)
    private static void frontierArmaments$reloadSpeed(ItemStack stack, LivingEntity entity, CallbackInfoReturnable<Integer> cir) {
        if (stack.getItem() instanceof FrontierFirearmItem && entity.getAttribute(FrontierAttributes.reloadSpeed()) != null) {
            double reduction = entity.getAttributeValue(FrontierAttributes.reloadSpeed());
            if (reduction > 0.0) {
                cir.setReturnValue(Math.max(1, (int) Math.round(cir.getReturnValue() * (1.0 - reduction))));
            }
        }
    }
}
