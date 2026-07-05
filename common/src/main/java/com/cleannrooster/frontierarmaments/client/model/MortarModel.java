package com.cleannrooster.frontierarmaments.client.model;

import com.geckolib.renderer.base.GeoRenderState;
import net.minecraft.resources.Identifier;

/// Artificers mortar. Baseline: {@code MortarItemRenderer} + {@code MortarItemModel} (single texture).
public class MortarModel extends FrontierItemGeoModel {
    public MortarModel() {
        super("artificers/mortar", "artificers/mortar");
    }

    @Override
    public Identifier getTextureResource(GeoRenderState renderState) {
        return texture("item/artificers/mortartexture.png");
    }
}
