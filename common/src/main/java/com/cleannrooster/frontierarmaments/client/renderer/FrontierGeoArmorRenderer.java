package com.cleannrooster.frontierarmaments.client.renderer;

import com.cleannrooster.frontierarmaments.item.FrontierGeoArmorItem;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.cache.object.GeoBone;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoArmorRenderer;

import java.util.Objects;

/// Generic GeckoLib 4 armor renderer for Frontier Armaments.
///
/// All per-set variation (model + texture) lives in the [GeoModel] passed in, so one renderer class
/// covers every armor set. A `GeoArmorRenderer` IS a `HumanoidModel`; it maps the model's standard armor
/// bones (`armorHead`, `armorBody`, `armorLeftArm`, `armorRightArm`, `armorLeftLeg`, `armorRightLeg`,
/// `armorLeftBoot`, `armorRightBoot`) onto the wearer per equipment slot.
///
/// Subclass this only if a set needs bespoke behavior (a different bone via `getBodyBone`/`get*Bone`,
/// scaling via `withScale`, render layers, translucency via `getRenderType`).
public class FrontierGeoArmorRenderer extends GeoArmorRenderer<FrontierGeoArmorItem> {
    public FrontierGeoArmorRenderer(GeoModel<FrontierGeoArmorItem> model) {
        super(model);
    }

    @Override
    public void renderCubesOfBone(PoseStack poseStack, GeoBone bone, VertexConsumer buffer, int packedLight, int packedOverlay, int colour) {
        if(Objects.equals(bone.getName(), "armorWaist")){
            return;
        }
        super.renderCubesOfBone(poseStack, bone, buffer, packedLight, packedOverlay, colour);
    }

    @Override
    public void renderChildBones(PoseStack poseStack, FrontierGeoArmorItem animatable, GeoBone bone, RenderType renderType, MultiBufferSource bufferSource, VertexConsumer buffer, boolean isReRender, float partialTick, int packedLight, int packedOverlay, int colour) {
        if(Objects.equals(bone.getName(), "armorWaist")){
            return;
        }
        super.renderChildBones(poseStack, animatable, bone, renderType, bufferSource, buffer, isReRender, partialTick, packedLight, packedOverlay, colour);
    }

    @Override
    protected void grabRelevantBones(BakedGeoModel bakedModel) {
        super.grabRelevantBones(bakedModel);
    }
}
