package com.cleannrooster.frontierarmaments.client.model;

import com.geckolib.renderer.base.GeoRenderState;
import net.minecraft.resources.Identifier;

/// RPG Minibosses "Whispering Ice" staff. Baseline: {@code WhisperingIceRenderer} (single texture).
public class WhisperingIceModel extends FrontierItemGeoModel {
    public WhisperingIceModel() {
        super("minibosses/whispering_ice", null);
    }

    @Override
    public Identifier getTextureResource(GeoRenderState renderState) {
        return texture("item/minibosses/whispering.png");
    }
}
