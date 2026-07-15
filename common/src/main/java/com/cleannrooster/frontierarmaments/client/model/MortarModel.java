package com.cleannrooster.frontierarmaments.client.model;

import com.cleannrooster.frontierarmaments.item.FrontierGeoItem;
import net.minecraft.resources.ResourceLocation;

/// Artificers mortar. Baseline: {@code MortarItemRenderer} + {@code MortarItemModel} (single texture).
public class MortarModel extends FrontierItemGeoModel<FrontierGeoItem> {
    public MortarModel() {
        super("artificers/mortar", "artificers/mortar");
    }

    @Override
    public ResourceLocation getTextureResource(FrontierGeoItem animatable) {
        return texture("item/artificers/mortartexture.png");
    }
}
