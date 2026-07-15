package com.cleannrooster.frontierarmaments.client.renderer;

import software.bernie.geckolib.animatable.GeoItem;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoItemRenderer;
import net.minecraft.world.item.Item;

/// Generic GeckoLib item renderer for Frontier Armaments items.
///
/// The per-item differences (which `.geo.json`, which texture, which animation) live entirely in the
/// [GeoModel] passed in, so a single renderer class covers every animated item. It is generic over the
/// concrete item type so it renders both the forge-mace ([com.cleannrooster.frontierarmaments.item.FrontierGeoItem])
/// and the firearms ([com.cleannrooster.frontierarmaments.item.FrontierFirearmItem]): GeckoLib 4 passes
/// the actual animatable through, so the renderer's type must match the item being rendered.
public class FrontierGeoItemRenderer<T extends Item & GeoItem> extends GeoItemRenderer<T> {
    public FrontierGeoItemRenderer(GeoModel<T> model) {
        super(model);

        // 3D item models often light poorly under the default item lighting; the entity-in-UI scheme
        // reads better for these. Drop this call if a given model looks wrong in the inventory.
        useAlternateGuiLighting();
    }
}
