package com.cleannrooster.frontierarmaments;

import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.RangedAttribute;

public final class FrontierAttributes {
    public static final DeferredRegister<Attribute> ATTRIBUTES =
            DeferredRegister.create(FrontierArmaments.MOD_ID, Registries.ATTRIBUTE);

    /// Fraction by which firearm reload (crossbow charge) time is reduced. 0 = none, 0.15 = 15% faster.
    public static final RegistrySupplier<Attribute> RELOAD_SPEED = ATTRIBUTES.register("reload_speed",
            () -> new RangedAttribute("attribute.name.frontier_armaments.reload_speed", 0.0, 0.0, 0.9).setSyncable(true));

    /// Fraction of the movement penalty removed while using an item. 0 = full penalty, 1 = no penalty.
    public static final RegistrySupplier<Attribute> ITEM_USE_MOVEMENT = ATTRIBUTES.register("item_use_movement",
            () -> new RangedAttribute("attribute.name.frontier_armaments.item_use_movement", 0.0, 0.0, 1.0).setSyncable(true));

    private FrontierAttributes() {
    }

    public static void init() {
        ATTRIBUTES.register();
    }
}
