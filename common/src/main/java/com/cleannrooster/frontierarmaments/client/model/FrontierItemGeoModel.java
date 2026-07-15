package com.cleannrooster.frontierarmaments.client.model;

import com.cleannrooster.frontierarmaments.FrontierArmaments;
import software.bernie.geckolib.animatable.GeoItem;
import software.bernie.geckolib.model.GeoModel;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;

/// Base [GeoModel] for Frontier Armaments items.
///
/// GeckoLib 4's model API passes the animatable itself to `getModelResource`/`getTextureResource`/
/// `getAnimationResource`. For items the animatable IS the [FrontierGeoItem] (an `Item`), so per-tier
/// texture selection reads the item's registry id directly (see [#itemPath]) — no render-state lookup.
///
/// GeckoLib 4 uses full resource paths: a model at `assets/frontier_armaments/geo/artificers/pistol.geo.json`
/// is referenced as `frontier_armaments:geo/artificers/pistol.geo.json`, an animation at
/// `assets/frontier_armaments/animations/artificers/gun.animation.json` as
/// `frontier_armaments:animations/artificers/gun.animation.json`, and textures by full path under
/// `textures/`. (GeckoLib 5's stripped-key `geckolib/models/...` form does NOT apply here.)
/// Generic over the concrete item type so it serves both the pickaxe-based forge-mace ([FrontierGeoItem])
/// and the crossbow-based firearms ([com.cleannrooster.frontierarmaments.item.FrontierFirearmItem]).
/// GeckoLib 4 passes the actual animatable to these methods, so the type parameter must match the item
/// the model is attached to — a single `FrontierGeoItem`-typed model would ClassCastException when used
/// for a firearm.
public abstract class FrontierItemGeoModel<T extends Item & GeoItem> extends GeoModel<T> {
    private final ResourceLocation modelResource;
    private final ResourceLocation animationResource;

    /// @param modelSubPath     model key under `geo/`, e.g. `"artificers/pistol"` → `geo/artificers/pistol.geo.json`
    /// @param animationSubPath animation key under `animations/`, e.g. `"artificers/gun"`, or null if none
    protected FrontierItemGeoModel(String modelSubPath, String animationSubPath) {
        this.modelResource = id("geo/" + modelSubPath + ".geo.json");
        this.animationResource = animationSubPath == null ? null : id("animations/" + animationSubPath + ".animation.json");
    }

    @Override
    public ResourceLocation getModelResource(T animatable) {
        return this.modelResource;
    }

    @Override
    public ResourceLocation getAnimationResource(T animatable) {
        return this.animationResource;
    }

    /// The registry path of the item being rendered (e.g. `"diamond_pistol"`), or `""` if it can't be
    /// resolved. Used by subclasses to pick a per-tier texture. In GeckoLib 4 the animatable IS the item.
    protected static String itemPath(Item animatable) {
        if (animatable == null)
            return "";

        ResourceLocation id = BuiltInRegistries.ITEM.getKey(animatable);

        return id == null ? "" : id.getPath();
    }

    protected static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath(FrontierArmaments.MOD_ID, path);
    }

    /// Builds a texture ResourceLocation from a path relative to the `textures/` root,
    /// e.g. `texture("item/artificers/pistol_texture.png")`.
    protected static ResourceLocation texture(String pathUnderTextures) {
        return id("textures/" + pathUnderTextures);
    }
}
