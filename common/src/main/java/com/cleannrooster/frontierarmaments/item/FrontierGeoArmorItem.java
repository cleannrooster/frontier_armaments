package com.cleannrooster.frontierarmaments.item;

import com.cleannrooster.frontierarmaments.client.model.FrontierArmorGeoModel;
import com.cleannrooster.frontierarmaments.client.renderer.FrontierGeoArmorRenderer;
import com.cleannrooster.frontierarmaments.client.renderer.FrontierLeggingsRenderer;
import com.geckolib.animatable.GeoItem;
import com.geckolib.animatable.client.GeoRenderProvider;
import com.geckolib.animatable.instance.AnimatableInstanceCache;
import com.geckolib.animatable.manager.AnimatableManager;
import com.geckolib.renderer.GeoArmorRenderer;
import com.geckolib.util.GeckoLibUtil;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

import java.util.function.Consumer;

/// Base class for all GeckoLib-animated armor pieces in Frontier Armaments.
///
/// GeckoLib 5 renders custom armor by hooking the vanilla `HumanoidArmorLayer` and mapping the model's
/// `armorHead`/`armorBody`/`armorLeftArm`/... bones onto the wearer's humanoid model. As with items,
/// the renderer is advertised through [#createGeoRenderer] — here via
/// [GeoRenderProvider#getGeoArmorRenderer] — rather than registered client-side.
///
/// One instance backs a single armor piece (a helmet, chestplate, etc.); all four pieces of a set are
/// created with the same [FrontierArmorSet], and the renderer draws only the bones for the piece's slot.
///
/// Registration requirements (done where items are registered, not here):
///   - the item must carry an `EQUIPPABLE` data component so it is wearable; GeckoLib's armor layer
///     replaces the vanilla flat-texture rendering with the 3D model for that slot.
///   - the inventory sprite still comes from a normal `items/<id>.json` + 2D icon texture.
public class FrontierGeoArmorItem extends Item implements GeoItem {
    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
    private final FrontierArmorSet armorSet;

    public FrontierGeoArmorItem(Properties properties, FrontierArmorSet armorSet) {
        super(properties);
        this.armorSet = armorSet;
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        // No controllers — armor renders statically. Add an AnimationController here to animate a set.
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return this.cache;
    }

    @Override
    public void createGeoRenderer(Consumer<GeoRenderProvider> consumer) {
        // Invoked lazily on the client only; safe to reference the client-only renderer here.
        consumer.accept(new GeoRenderProvider() {
            private FrontierGeoArmorRenderer renderer;
            private FrontierLeggingsRenderer leggingsRenderer;

            @Override
            public GeoArmorRenderer<?, ?> getGeoArmorRenderer(ItemStack itemStack, EquipmentSlot equipmentSlot) {
                if (this.renderer == null)
                    if(equipmentSlot == EquipmentSlot.LEGS) {
                        this.leggingsRenderer = new FrontierLeggingsRenderer(
                                new FrontierArmorGeoModel(FrontierGeoArmorItem.this.armorSet.geoKey(),
                                        FrontierGeoArmorItem.this.armorSet.texturePath()));
                        return this.leggingsRenderer;

                    }
                else{
                        this.renderer = new FrontierGeoArmorRenderer(
                                new FrontierArmorGeoModel(FrontierGeoArmorItem.this.armorSet.geoKey(),
                                        FrontierGeoArmorItem.this.armorSet.texturePath()));

                        return this.renderer;
                    }
                return this.renderer;

            }
        });
    }
}
