package com.cleannrooster.frontierarmaments.item;

import com.cleannrooster.frontierarmaments.client.model.FrontierItemGeoModel;
import com.cleannrooster.frontierarmaments.client.renderer.FrontierGeoItemRenderer;
import net.minecraft.world.item.UseAnim;
import software.bernie.geckolib.animatable.GeoItem;
import software.bernie.geckolib.animatable.client.GeoRenderProvider;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.animation.AnimatableManager;
import software.bernie.geckolib.renderer.GeoItemRenderer;
import software.bernie.geckolib.util.GeckoLibUtil;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.ItemStack;

import java.util.function.Consumer;
import java.util.function.Supplier;

public class FrontierFirearmItem extends CrossbowItem implements GeoItem {
    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
    private final Supplier<? extends FrontierItemGeoModel<FrontierFirearmItem>> modelSupplier;

    public FrontierFirearmItem(Properties properties, Supplier<? extends FrontierItemGeoModel<FrontierFirearmItem>> modelSupplier) {
        super(properties);
        this.modelSupplier = modelSupplier;

    }

    @Override
    public UseAnim getUseAnimation(ItemStack stack) {
        return UseAnim.BOW;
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
        consumer.accept(new GeoRenderProvider() {
            private FrontierGeoItemRenderer<FrontierFirearmItem> renderer;

            @Override
            public GeoItemRenderer<?> getGeoItemRenderer() {
                if (this.renderer == null) {
                    this.renderer = new FrontierGeoItemRenderer<>(
                            FrontierFirearmItem.this.modelSupplier.get()
                    );
                }

                return this.renderer;
            }

        });
    }
}
