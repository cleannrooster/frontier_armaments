package com.cleannrooster.frontierarmaments.client.model;

import com.cleannrooster.frontierarmaments.item.FrontierFirearmItem;
import net.minecraft.resources.ResourceLocation;

/// Artificers rifle. Baseline: {@code AzRifleRenderer} + {@code RifleModel}.
///
/// The original mapped tiers 1/2 and the default to {@code gun_texture}, tier 3 to
/// {@code netherite_gun_texture} and tier 4 to {@code ruby_gun_texture}; reproduced here off the
/// item's registry id.
public class RifleModel extends FrontierItemGeoModel<FrontierFirearmItem> {
    public RifleModel() {
        super("artificers/rifle_dwarven", "artificers/gun");
    }

    @Override
    public ResourceLocation getTextureResource(FrontierFirearmItem animatable) {
        String path = itemPath(animatable);

        if (path.contains("netherite"))
            return texture("item/artificers/netherite_gun_texture.png");

        if (path.contains("ruby"))
            return texture("item/artificers/ruby_gun_texture.png");

        return texture("item/artificers/gun_texture.png");
    }
}
