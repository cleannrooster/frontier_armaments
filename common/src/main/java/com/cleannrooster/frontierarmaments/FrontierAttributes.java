package com.cleannrooster.frontierarmaments;

import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.RangedAttribute;

public final class FrontierAttributes {
    public static Holder.Reference<Attribute> RELOAD_SPEED;
    public static Holder.Reference<Attribute> ITEM_USE_MOVEMENT;

    private FrontierAttributes() {
    }
}