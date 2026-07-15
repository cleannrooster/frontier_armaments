package com.cleannrooster.frontierarmaments.client.model;

import com.cleannrooster.frontierarmaments.FrontierArmaments;
import com.cleannrooster.frontierarmaments.item.FrontierGeoArmorItem;
import software.bernie.geckolib.model.GeoModel;
import net.minecraft.resources.ResourceLocation;

/// [GeoModel] for a Frontier Armaments armor set: a fixed model + texture pair.
///
/// Armor texture selection is fixed per set (see [FrontierGeoArmorItem] /
/// {@link com.cleannrooster.frontierarmaments.item.FrontierArmorSet}). Armor is static, so there is no
/// animation.
public class FrontierArmorGeoModel extends GeoModel<FrontierGeoArmorItem> {
    private final ResourceLocation modelResource;
    private final ResourceLocation textureResource;

    /// @param geoKey                model key under `geo/`, e.g. `"oathsworn/templar"`
    ///                              (file `assets/frontier_armaments/geo/oathsworn/templar.geo.json`)
    /// @param texturePathUnderTextures texture path relative to `textures/`, e.g. `"armor/oathsworn/templar.png"`
    public FrontierArmorGeoModel(String geoKey, String texturePathUnderTextures) {
        this.modelResource = id("geo/" + geoKey + ".geo.json");
        this.textureResource = id("textures/" + texturePathUnderTextures);
    }

    @Override
    public ResourceLocation getModelResource(FrontierGeoArmorItem animatable) {
        return this.modelResource;
    }

    @Override
    public ResourceLocation getTextureResource(FrontierGeoArmorItem animatable) {
        return this.textureResource;
    }

    @Override
    public ResourceLocation getAnimationResource(FrontierGeoArmorItem animatable) {
        return null;
    }

    private static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath(FrontierArmaments.MOD_ID, path);
    }
}
