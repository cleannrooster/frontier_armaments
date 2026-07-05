package com.cleannrooster.frontierarmaments.client.renderer;

import com.cleannrooster.frontierarmaments.item.FrontierGeoItem;
import com.geckolib.model.GeoModel;
import com.geckolib.renderer.GeoItemRenderer;

/// Generic GeckoLib 5 item renderer for Frontier Armaments items.
///
/// The per-item differences (which `.geo.json`, which texture, which animation) live entirely in the
/// [GeoModel] passed in, so a single renderer class covers every animated item. Subclass this only if
/// an item needs bespoke render behavior (scale, render layers, GUI lighting overrides).
public class FrontierGeoItemRenderer extends GeoItemRenderer<FrontierGeoItem> {
    public FrontierGeoItemRenderer(GeoModel<FrontierGeoItem> model) {
        super(model);

        // 3D item models often light poorly under the default item lighting; the entity-in-UI scheme
        // reads better for these. Drop this call if a given model looks wrong in the inventory.
        useAlternateGuiLighting();
    }
}
