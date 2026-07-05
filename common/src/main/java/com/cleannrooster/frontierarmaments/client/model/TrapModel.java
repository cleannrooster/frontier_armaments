package com.cleannrooster.frontierarmaments.client.model;

import com.geckolib.renderer.base.GeoRenderState;
import net.minecraft.resources.Identifier;

/// Artificers trap. Baseline: {@code TrapitemRenderer} + {@code TrapItemModel} (single texture).
///
/// The baseline item model returned a null animation; the trap animation file is still wired here so
/// it is available if a controller is added later.
public class TrapModel extends FrontierItemGeoModel {
    public TrapModel() {
        super("artificers/trapmodel", "artificers/trapmodel");
    }

    @Override
    public Identifier getTextureResource(GeoRenderState renderState) {
        return texture("item/artificers/traptexture.png");
    }
}
