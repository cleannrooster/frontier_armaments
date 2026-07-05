package com.cleannrooster.frontierarmaments.client.model;

import com.geckolib.renderer.base.GeoRenderState;
import net.minecraft.resources.Identifier;

/// Artificers rifle. Baseline: {@code AzRifleRenderer} + {@code RifleModel}.
///
/// The original mapped tiers 1/2 and the default to {@code gun_texture}, tier 3 to
/// {@code netherite_gun_texture} and tier 4 to {@code ruby_gun_texture}; reproduced here off the
/// item's registry id.
public class RifleModel extends FrontierItemGeoModel {
    public RifleModel() {
        super("artificers/rifle_dwarven", "artificers/gun");
    }

    @Override
    public Identifier getTextureResource(GeoRenderState renderState) {
        String path = itemPath(renderState);

        if (path.contains("netherite"))
            return texture("item/artificers/netherite_gun_texture.png");

        if (path.contains("ruby"))
            return texture("item/artificers/ruby_gun_texture.png");

        return texture("item/artificers/gun_texture.png");
    }
}
