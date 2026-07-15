package com.cleannrooster.frontierarmaments;

import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.ai.attributes.Attribute;

public final class FrontierAttributes {
    public static final ResourceKey<Attribute> RELOAD_SPEED_KEY =
            ResourceKey.create(
                    Registries.ATTRIBUTE,
                    ResourceLocation.fromNamespaceAndPath(
                            FrontierArmaments.MOD_ID,
                            "reload_speed"
                    )
            );

    public static final ResourceKey<Attribute> ITEM_USE_MOVEMENT_KEY =
            ResourceKey.create(
                    Registries.ATTRIBUTE,
                    ResourceLocation.fromNamespaceAndPath(
                            FrontierArmaments.MOD_ID,
                            "item_use_movement"
                    )
            );

    public static final ResourceKey<Attribute> HEALING_RECEIVED_KEY =
            ResourceKey.create(
                    Registries.ATTRIBUTE,
                    ResourceLocation.fromNamespaceAndPath(
                            FrontierArmaments.MOD_ID,
                            "healing_received"
                    )
            );

    private FrontierAttributes() {
    }

    public static Holder<Attribute> reloadSpeed() {
        return BuiltInRegistries.ATTRIBUTE.getHolderOrThrow(RELOAD_SPEED_KEY);
    }

    public static Holder<Attribute> itemUseMovement() {
        return BuiltInRegistries.ATTRIBUTE.getHolderOrThrow(ITEM_USE_MOVEMENT_KEY);
    }

    public static Holder<Attribute> healingReceived() {
        return BuiltInRegistries.ATTRIBUTE.getHolderOrThrow(HEALING_RECEIVED_KEY);
    }
}