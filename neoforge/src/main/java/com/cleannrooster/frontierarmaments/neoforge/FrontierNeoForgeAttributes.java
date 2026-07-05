package com.cleannrooster.frontierarmaments.neoforge;

import com.cleannrooster.frontierarmaments.FrontierArmaments;
import net.minecraft.core.registries.Registries;
// 26.2 moved the vanilla entity-type constants out of EntityType into EntityTypes (plural).
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.RangedAttribute;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.event.entity.EntityAttributeModificationEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class FrontierNeoForgeAttributes {
    public static final DeferredRegister<Attribute> ATTRIBUTES =
            DeferredRegister.create(
                    Registries.ATTRIBUTE,
                    FrontierArmaments.MOD_ID
            );

    public static final DeferredHolder<Attribute, Attribute> RELOAD_SPEED =
            ATTRIBUTES.register(
                    "reload_speed",
                    () -> new RangedAttribute(
                            "attribute.name.frontier_armaments.reload_speed",
                            0.0,
                            0.0,
                            0.9
                    ).setSyncable(true)
            );

    public static final DeferredHolder<Attribute, Attribute> ITEM_USE_MOVEMENT =
            ATTRIBUTES.register(
                    "item_use_movement",
                    () -> new RangedAttribute(
                            "attribute.name.frontier_armaments.item_use_movement",
                            0.0,
                            0.0,
                            1.0
                    ).setSyncable(true)
            );

    public static final DeferredHolder<Attribute, Attribute> HEALING_RECEIVED =
            ATTRIBUTES.register(
                    "healing_received",
                    () -> new RangedAttribute(
                            "attribute.name.frontier_armaments.healing_received",
                            0.0,
                            0.0,
                            4.0
                    ).setSyncable(true)
            );

    private FrontierNeoForgeAttributes() {
    }

    public static void register(IEventBus modBus) {
        ATTRIBUTES.register(modBus);
        modBus.addListener(FrontierNeoForgeAttributes::modifyAttributes);
    }

    private static void modifyAttributes(
            EntityAttributeModificationEvent event
    ) {
        event.add(EntityTypes.PLAYER, RELOAD_SPEED);
        event.add(EntityTypes.PLAYER, ITEM_USE_MOVEMENT);
        event.add(EntityTypes.PLAYER, HEALING_RECEIVED);
    }
}