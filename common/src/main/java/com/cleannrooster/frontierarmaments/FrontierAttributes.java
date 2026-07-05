package com.cleannrooster.frontierarmaments;

import dev.architectury.injectables.annotations.ExpectPlatform;
import net.minecraft.core.Holder;
import net.minecraft.world.entity.ai.attributes.Attribute;

public final class FrontierAttributes {
    private FrontierAttributes() {
    }

    @ExpectPlatform
    public static Holder<Attribute> reloadSpeed() {
        throw new AssertionError();
    }

    @ExpectPlatform
    public static Holder<Attribute> itemUseMovement() {
        throw new AssertionError();
    }
}