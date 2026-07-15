package com.cleannrooster.frontierarmaments.client.renderer;


import com.cleannrooster.frontierarmaments.item.FrontierGeoArmorItem;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Item;
import org.jetbrains.annotations.Nullable;
import software.bernie.geckolib.animatable.GeoItem;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.cache.object.GeoBone;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoArmorRenderer;
import software.bernie.geckolib.util.RenderUtil;

public class FrontierLeggingsRenderer
        extends GeoArmorRenderer<FrontierGeoArmorItem> {

    @Nullable
    protected GeoBone waist;


    public FrontierLeggingsRenderer(GeoModel<FrontierGeoArmorItem> model) {
        super(model);
    }
    /**
     * Finds the custom waist bone in the armor model.
     */
    @Nullable
    protected GeoBone getWaistBone(GeoModel<FrontierGeoArmorItem> model) {
        return model.getBone("armorWaist").orElse(null);
    }

    /**
     * Cache armorWaist whenever GeckoLib caches the standard armor bones.
     */
    @Override
    protected void grabRelevantBones(BakedGeoModel bakedModel) {
        // The base implementation returns early when the model is already cached.
        // Check that before calling it so waist is refreshed at the same time.
        if (this.lastModel == bakedModel)
            return;

        super.grabRelevantBones(bakedModel);

        this.waist = getWaistBone(getGeoModel());
    }

    /**
     * Include armorWaist in GeckoLib's global visibility reset.
     */
    @Override
    protected void setAllBonesVisible(boolean visible) {
        super.setAllBonesVisible(visible);

        setBoneVisible(this.waist, visible);
    }

    /**
     * Only show armorWaist while the leggings slot is being rendered.
     */
    @Override
    protected void applyBoneVisibilityBySlot(EquipmentSlot currentSlot) {
        super.applyBoneVisibilityBySlot(currentSlot);

        if (currentSlot == EquipmentSlot.LEGS) {
            HumanoidModel<?> model = this;

            setBoneVisible(this.waist, model.body.visible);
        }
    }

    /**
     * Make the waist follow the vanilla torso's position and rotation.
     */
    @Override
    protected void applyBaseTransformations(HumanoidModel<?> baseModel) {
        super.applyBaseTransformations(baseModel);

        if (this.waist != null) {
            ModelPart bodyPart = baseModel.body;

            RenderUtil.matchModelPartRot(bodyPart, this.waist);
            this.waist.updatePosition(
                    bodyPart.x,
                    -bodyPart.y,
                    bodyPart.z
            );
        }
    }
}