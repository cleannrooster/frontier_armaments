package com.cleannrooster.frontierarmaments.client.model;

import com.cleannrooster.frontierarmaments.item.FrontierFirearmItem;
import net.minecraft.resources.ResourceLocation;

/// Artificers pistol. Baseline: {@code AzPistolRenderer} + {@code PistolModel}.
///
/// The original selected the texture from Spell Engine RPG-series loot tiers; here the tier is taken
/// from the item's registry id instead, so there is no Spell Engine dependency.
public class PistolModel extends FrontierItemGeoModel<FrontierFirearmItem> {
    public PistolModel() {
        super("artificers/pistol", "artificers/gun");
    }

    @Override
    public ResourceLocation getTextureResource(FrontierFirearmItem animatable) {
        String path = itemPath(animatable);

        if (path.contains("diamond"))
            return texture("item/artificers/diamond_pistol_texture.png");

        if (path.contains("netherite"))
            return texture("item/artificers/netherite_pistol_texture.png");

        if (path.contains("ruby"))
            return texture("item/artificers/ruby_pistol_texture.png");

        return texture("item/artificers/pistol_texture.png");
    }
}
