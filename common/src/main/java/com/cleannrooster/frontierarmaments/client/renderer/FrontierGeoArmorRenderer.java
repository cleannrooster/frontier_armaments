package com.cleannrooster.frontierarmaments.client.renderer;

import com.cleannrooster.frontierarmaments.item.FrontierGeoArmorItem;
import com.geckolib.model.GeoModel;
import com.geckolib.renderer.GeoArmorRenderer;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.world.entity.EquipmentSlot;

import java.util.List;

/// Generic GeckoLib 5 armor renderer for Frontier Armaments.
///
/// All per-set variation (model + texture) lives in the [GeoModel] passed in, so one renderer class
/// covers every armor set. `GeoArmorRenderer` requires a [HumanoidRenderState] and maps the model's
/// standard armor bones (`armorHead`, `armorBody`, `armorLeftArm`, `armorRightArm`, `armorLeftLeg`,
/// `armorRightLeg`, `armorLeftBoot`, `armorRightBoot`) onto the wearer per equipment slot.
///
/// Subclass this only if a set needs bespoke behavior (different bone names via
/// `getBoneNameForSegment`, scaling, render layers, translucency via `getRenderType`).
public class FrontierGeoArmorRenderer extends GeoArmorRenderer<FrontierGeoArmorItem, HumanoidRenderState> {
    public FrontierGeoArmorRenderer(GeoModel<FrontierGeoArmorItem> model) {
        super(model);
    }

}
