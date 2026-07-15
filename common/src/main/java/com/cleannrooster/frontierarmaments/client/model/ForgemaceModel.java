package com.cleannrooster.frontierarmaments.client.model;

import com.cleannrooster.frontierarmaments.item.FrontierGeoItem;
import net.minecraft.resources.ResourceLocation;

/// Oathsworn Paladins forge mace. Baseline: {@code ForgemaceRenderer} + {@code ForgemaceModel}.
///
/// WARNING: the source mod referenced mace textures (`iron_mace.png`, `diamond_mace.png`, ...) that
/// were never actually shipped, so no forge-mace textures were extracted. Until PNGs are added under
/// `assets/frontier_armaments/textures/item/oathsworn/`, this item renders with the missing-texture
/// checkerboard. The tier→texture mapping below mirrors the original for when the art exists.
public class ForgemaceModel extends FrontierItemGeoModel<FrontierGeoItem> {
    public ForgemaceModel() {
        super("oathsworn/forgemace", null);
    }

    @Override
    public ResourceLocation getTextureResource(FrontierGeoItem animatable) {
        String path = itemPath(animatable);

        if (path.contains("iron"))
            return texture("item/oathsworn/forgemace_iron.png");

        if (path.contains("diamond"))
            return texture("item/oathsworn/forgemace_diamond.png");

        if (path.contains("netherite"))
            return texture("item/oathsworn/forgemace_netherite.png");



        return texture("item/oathsworn/forgemace_gold.png");
    }
}
