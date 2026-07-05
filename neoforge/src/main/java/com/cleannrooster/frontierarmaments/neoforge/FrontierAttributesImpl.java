package com.cleannrooster.frontierarmaments.neoforge;

import net.minecraft.core.Holder;
import net.minecraft.world.entity.ai.attributes.Attribute;

public final class FrontierAttributesImpl {
    private FrontierAttributesImpl() {
    }

    public static Holder<Attribute> reloadSpeed() {
        return FrontierNeoForgeAttributes.RELOAD_SPEED;
    }

    public static Holder<Attribute> itemUseMovement() {
        return FrontierNeoForgeAttributes.ITEM_USE_MOVEMENT;
    }
}