package com.cleannrooster.frontierarmaments.client.model;

import com.cleannrooster.frontierarmaments.item.FrontierGeoItem;
import net.minecraft.resources.ResourceLocation;

/// Artificers trap. Baseline: {@code TrapitemRenderer} + {@code TrapItemModel} (single texture).
///
/// The baseline item model returned a null animation; the trap animation file is still wired here so
/// it is available if a controller is added later.
public class TrapModel extends FrontierItemGeoModel<FrontierGeoItem> {
    public TrapModel() {
        super("artificers/trapmodel", "artificers/trapmodel");
    }

    @Override
    public ResourceLocation getTextureResource(FrontierGeoItem animatable) {
        return texture("item/artificers/traptexture.png");
    }
}
