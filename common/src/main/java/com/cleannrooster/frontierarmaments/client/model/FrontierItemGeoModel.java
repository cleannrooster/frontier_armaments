package com.cleannrooster.frontierarmaments.client.model;

import com.cleannrooster.frontierarmaments.FrontierArmaments;
import com.cleannrooster.frontierarmaments.item.FrontierGeoItem;
import com.geckolib.model.GeoModel;
import com.geckolib.renderer.GeoItemRenderer;
import com.geckolib.renderer.base.GeoRenderState;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;

/// Base [GeoModel] for Frontier Armaments items.
///
/// GeckoLib 5 changed the model API: `getModelResource`/`getTextureResource` now receive a
/// [GeoRenderState] rather than the item itself, so per-tier texture selection must read the item out
/// of the render state. [GeoItemRenderer] stashes the animatable under [GeoItemRenderer#CURRENT_ITEM]
/// during `captureDefaultRenderState`, which [#itemPath] retrieves.
///
/// Model/animation resources use GeckoLib 5's stripped-key form: a file at
/// `assets/frontier_armaments/geckolib/models/artificers/pistol.geo.json` is referenced as
/// `frontier_armaments:artificers/pistol` (no `geckolib/models/` prefix, no `.geo.json` suffix).
/// Textures are ordinary resources referenced by full path under `textures/`.
public abstract class FrontierItemGeoModel extends GeoModel<FrontierGeoItem> {
    private final Identifier modelResource;
    private final Identifier animationResource;

    /// @param modelSubPath     stripped model key, e.g. `"artificers/pistol"`
    /// @param animationSubPath stripped animation key, e.g. `"artificers/gun"`, or null if the item has none
    protected FrontierItemGeoModel(String modelSubPath, String animationSubPath) {
        this.modelResource = id(modelSubPath);
        this.animationResource = animationSubPath == null ? null : id(animationSubPath);
    }

    @Override
    public Identifier getModelResource(GeoRenderState renderState) {
        return this.modelResource;
    }

    @Override
    public Identifier getAnimationResource(FrontierGeoItem animatable) {
        return this.animationResource;
    }

    /// The registry path of the item currently being rendered (e.g. `"diamond_pistol"`),
    /// or `""` if it can't be resolved. Used by subclasses to pick a per-tier texture.
    protected static String itemPath(GeoRenderState renderState) {
        Item item = renderState.getGeckolibData(GeoItemRenderer.CURRENT_ITEM);

        if (item == null)
            return "";

        Identifier id = BuiltInRegistries.ITEM.getKey(item);

        return id == null ? "" : id.getPath();
    }

    protected static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(FrontierArmaments.MOD_ID, path);
    }

    /// Builds a texture Identifier from a path relative to the `textures/` root,
    /// e.g. `texture("item/artificers/pistol_texture.png")`.
    protected static Identifier texture(String pathUnderTextures) {
        return id("textures/" + pathUnderTextures);
    }
}
