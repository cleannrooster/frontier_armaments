package com.cleannrooster.frontierarmaments.fabric.mixin;

import com.cleannrooster.frontierarmaments.FrontierArmaments;
import com.cleannrooster.frontierarmaments.fabric.FrontierFabricAttributes;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.attributes.RangedAttribute;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Attributes.class)
public abstract class EntityAttributesMixin {
    @Inject(method = "<clinit>", at = @At("TAIL"))
    private static void frontierArmaments$registerAttributes(CallbackInfo ci) {
        FrontierFabricAttributes.RELOAD_SPEED = Registry.registerForHolder(
                BuiltInRegistries.ATTRIBUTE,
                ResourceLocation.fromNamespaceAndPath(
                        FrontierArmaments.MOD_ID,
                        "reload_speed"
                ),
                new RangedAttribute(
                        "attribute.name.frontier_armaments.reload_speed",
                        0.0,
                        0.0,
                        0.9
                ).setSyncable(true)
        );

        FrontierFabricAttributes.ITEM_USE_MOVEMENT = Registry.registerForHolder(
                BuiltInRegistries.ATTRIBUTE,
                ResourceLocation.fromNamespaceAndPath(
                        FrontierArmaments.MOD_ID,
                        "item_use_movement"
                ),
                new RangedAttribute(
                        "attribute.name.frontier_armaments.item_use_movement",
                        0.0,
                        0.0,
                        1.0
                ).setSyncable(true)
        );

        FrontierFabricAttributes.HEALING_RECEIVED = Registry.registerForHolder(
                BuiltInRegistries.ATTRIBUTE,
                ResourceLocation.fromNamespaceAndPath(
                        FrontierArmaments.MOD_ID,
                        "healing_received"
                ),
                new RangedAttribute(
                        "attribute.name.frontier_armaments.healing_received",
                        0.0,
                        0.0,
                        4.0
                ).setSyncable(true)
        );
    }
}