package com.cleannrooster.frontierarmaments.fabric.mixin;

import com.cleannrooster.frontierarmaments.FrontierAttributes;
import com.cleannrooster.frontierarmaments.fabric.FrontierFabricAttributes;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.attributes.RangedAttribute;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import static com.cleannrooster.frontierarmaments.FrontierArmaments.MOD_ID;


@Mixin(Attributes.class)
public class EntityAttributesMixin {
    @Inject(method = "<clinit>", at = @At("TAIL"))
    private static void registerAttributes(CallbackInfo ci) {
        FrontierFabricAttributes.RELOAD_SPEED = Registry.registerForHolder(
                BuiltInRegistries.ATTRIBUTE,
                Identifier.fromNamespaceAndPath(MOD_ID, "reload_speed"),
                new RangedAttribute(
                        "attribute.name.frontier_armaments.reload_speed",
                        0.0,
                        0.0,
                        1024.0
                ).setSyncable(true)
        );
        FrontierFabricAttributes.ITEM_USE_MOVEMENT = Registry.registerForHolder(
                BuiltInRegistries.ATTRIBUTE,
                Identifier.fromNamespaceAndPath(MOD_ID, "item_use_movement"),
                new RangedAttribute(
                        "attribute.name.frontier_armaments.item_use_movement",
                        0.0,
                        0.0,
                        1024.0
                ).setSyncable(true)
        );
    }
}