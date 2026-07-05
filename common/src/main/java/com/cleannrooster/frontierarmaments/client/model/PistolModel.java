package com.cleannrooster.frontierarmaments.client.model;

import com.geckolib.renderer.base.GeoRenderState;
import net.minecraft.resources.Identifier;

/// Artificers pistol. Baseline: {@code AzPistolRenderer} + {@code PistolModel}.
///
/// The original selected the texture from Spell Engine RPG-series loot tiers; here the tier is taken
/// from the item's registry id instead, so there is no Spell Engine dependency.
public class PistolModel extends FrontierItemGeoModel {
    public PistolModel() {
        super("artificers/pistol", "artificers/gun");
    }

    @Override
    public Identifier getTextureResource(GeoRenderState renderState) {
        String path = itemPath(renderState);

        if (path.contains("diamond"))
            return texture("item/artificers/diamond_pistol_texture.png");

        if (path.contains("netherite"))
            return texture("item/artificers/netherite_pistol_texture.png");

        if (path.contains("ruby"))
            return texture("item/artificers/ruby_pistol_texture.png");

        return texture("item/artificers/pistol_texture.png");
    }
}
