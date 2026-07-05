package com.cleannrooster.frontierarmaments.client.model;

import com.geckolib.renderer.base.GeoRenderState;
import net.minecraft.resources.Identifier;

/// Oathsworn Paladins forge mace. Baseline: {@code ForgemaceRenderer} + {@code ForgemaceModel}.
///
/// WARNING: the source mod referenced mace textures (`iron_mace.png`, `diamond_mace.png`, ...) that
/// were never actually shipped, so no forge-mace textures were extracted. Until PNGs are added under
/// `assets/frontier_armaments/textures/item/oathsworn/`, this item renders with the missing-texture
/// checkerboard. The tier→texture mapping below mirrors the original for when the art exists.
public class ForgemaceModel extends FrontierItemGeoModel {
    public ForgemaceModel() {
        super("oathsworn/forgemace", null);
    }

    @Override
    public Identifier getTextureResource(GeoRenderState renderState) {
        String path = itemPath(renderState);

        if (path.contains("iron"))
            return texture("item/oathsworn/forgemace_iron.png");

        if (path.contains("diamond"))
            return texture("item/oathsworn/forgemace_diamond.png");

        if (path.contains("netherite"))
            return texture("item/oathsworn/forgemace_netherite.png");



        return texture("item/oathsworn/forgemace_gold.png");
    }
}
