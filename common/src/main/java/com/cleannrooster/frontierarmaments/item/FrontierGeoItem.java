package com.cleannrooster.frontierarmaments.item;

import com.cleannrooster.frontierarmaments.client.model.FrontierItemGeoModel;
import com.cleannrooster.frontierarmaments.client.renderer.FrontierGeoItemRenderer;
import com.geckolib.animatable.GeoItem;
import com.geckolib.animatable.client.GeoRenderProvider;
import com.geckolib.animatable.instance.AnimatableInstanceCache;
import com.geckolib.animatable.manager.AnimatableManager;
import com.geckolib.renderer.GeoItemRenderer;
import com.geckolib.util.GeckoLibUtil;
import net.minecraft.world.item.Item;

import java.util.function.Consumer;
import java.util.function.Supplier;

/// Base class for all GeckoLib-animated items in Frontier Armaments.
///
/// This centralizes the GeckoLib 5 boilerplate: an [AnimatableInstanceCache], (currently empty)
/// controller registration, and the [GeoRenderProvider] hook that supplies the renderer.
///
/// GeckoLib 5 no longer uses client-side renderer *registration*. Instead the item advertises its
/// renderer through [#createGeoRenderer], and GeckoLib's internal `SpecialModelRenderer` picks it up
/// — but only if the item's model definition (`assets/frontier_armaments/items/<id>.json`) uses the
/// `geckolib:geckolib` special model type. See the README for that JSON template.
///
/// Concrete items are created by passing the properties plus the [FrontierItemGeoModel] to use, e.g.
/// `new FrontierGeoItem(props, PistolModel::new)`. The same model class serves every tier of an item;
/// per-tier textures are resolved from the rendered item's registry id inside the model.
public class FrontierGeoItem extends Item implements GeoItem {
    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
    private final Supplier<FrontierItemGeoModel> modelSupplier;

    public FrontierGeoItem(Properties properties, Supplier<FrontierItemGeoModel> modelSupplier) {
        super(properties);
        this.modelSupplier = modelSupplier;
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        // No controllers yet — the extracted models render statically in their default pose.
        // To play a model's animation (e.g. the gun/mortar animation files), add an
        // AnimationController here and reference the animation by name.
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return this.cache;
    }

    @Override
    public void createGeoRenderer(Consumer<GeoRenderProvider> consumer) {
        // Invoked lazily on the client only; safe to reference the client-only renderer here.
        consumer.accept(new GeoRenderProvider() {
            private FrontierGeoItemRenderer renderer;

            @Override
            public GeoItemRenderer<?> getGeoItemRenderer() {
                if (this.renderer == null)
                    this.renderer = new FrontierGeoItemRenderer(FrontierGeoItem.this.modelSupplier.get());

                return this.renderer;
            }
        });
    }
}
