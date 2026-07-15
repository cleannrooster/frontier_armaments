package com.cleannrooster.frontierarmaments.client.model;

import com.cleannrooster.frontierarmaments.item.FrontierGeoItem;
import net.minecraft.resources.ResourceLocation;

/// RPG Minibosses "Whispering Ice" staff. Baseline: {@code WhisperingIceRenderer} (single texture).
public class WhisperingIceModel extends FrontierItemGeoModel<FrontierGeoItem> {
    public WhisperingIceModel() {
        super("minibosses/whispering_ice", null);
    }

    @Override
    public ResourceLocation getTextureResource(FrontierGeoItem animatable) {
        return texture("item/minibosses/whispering.png");
    }
}
