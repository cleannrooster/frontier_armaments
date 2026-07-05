package com.cleannrooster.frontierarmaments.client.model;

import com.cleannrooster.frontierarmaments.FrontierArmaments;
import com.cleannrooster.frontierarmaments.item.FrontierGeoArmorItem;
import com.geckolib.model.GeoModel;
import com.geckolib.renderer.base.GeoRenderState;
import net.minecraft.resources.Identifier;

/// [GeoModel] for a Frontier Armaments armor set: a fixed model + texture pair.
///
/// Unlike the item models, armor texture selection is fixed per set (see [FrontierGeoArmorItem] /
/// {@link com.cleannrooster.frontierarmaments.item.FrontierArmorSet}) because GeckoLib 5's armor render
/// state does not expose the worn item for dynamic lookup. Armor is static, so there is no animation.
public class FrontierArmorGeoModel extends GeoModel<FrontierGeoArmorItem> {
    private final Identifier modelResource;
    private final Identifier textureResource;

    /// @param geoKey                stripped model key, e.g. `"oathsworn/templar"`
    ///                              (file `geckolib/models/oathsworn/templar.geo.json`)
    /// @param texturePathUnderTextures texture path relative to `textures/`, e.g. `"armor/oathsworn/templar.png"`
    public FrontierArmorGeoModel(String geoKey, String texturePathUnderTextures) {
        this.modelResource = id(geoKey);
        this.textureResource = id("textures/" + texturePathUnderTextures);
    }

    @Override
    public Identifier getModelResource(GeoRenderState renderState) {
        return this.modelResource;
    }

    @Override
    public Identifier getTextureResource(GeoRenderState renderState) {
        return this.textureResource;
    }

    @Override
    public Identifier getAnimationResource(FrontierGeoArmorItem animatable) {
        return null;
    }

    private static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(FrontierArmaments.MOD_ID, path);
    }
}
