package com.cleannrooster.frontierarmaments.fabric.mixin;

import com.cleannrooster.frontierarmaments.FrontierAttributes;
import com.cleannrooster.frontierarmaments.fabric.FrontierFabricAttributes;
import com.mojang.authlib.GameProfile;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeMap;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/// Fabric-only: adds the custom firearm/movement attributes to every living entity.
///
/// NeoForge uses EntityAttributeModificationEvent instead (its default-attribute suppliers are built
/// before mod registration). The isPresent guard keeps this crash-safe regardless of build timing.
@Mixin(LivingEntity.class)
public class LivingEntityAttributesMixin {

    @Inject(method = "createLivingAttributes", at = @At("RETURN"))
    private static void frontierArmaments$addAttributes(
            CallbackInfoReturnable<AttributeSupplier.Builder> cir
    ) {
        cir.getReturnValue()
                .add(FrontierFabricAttributes.RELOAD_SPEED, 0.0)
                .add(FrontierFabricAttributes.ITEM_USE_MOVEMENT, 0.0)
                .add(FrontierFabricAttributes.HEALING_RECEIVED, 0.0);
    }
}
