package com.cleannrooster.frontierarmaments.client.renderer;

import com.cleannrooster.frontierarmaments.entity.BlazeRodShot;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.item.ItemModelResolver;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.util.Mth;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.Vec3;

/// Renders the blaze-rod shot as a spinning blaze rod aligned to its flight direction.
///
/// The rod is oriented along the movement vector and rolled 45°, giving the "spear" look described in
/// the spec. The exact orientation of a 3D item depends on its model; the rotations below are a
/// sensible starting point — tune the three `mulPose` calls in-game if the rod looks off-axis.
public class BlazeRodShotRenderer extends EntityRenderer<BlazeRodShot, BlazeRodShotRenderState> {
    private final ItemModelResolver itemModelResolver;

    public BlazeRodShotRenderer(EntityRendererProvider.Context context) {
        super(context);
        this.itemModelResolver = context.getItemModelResolver();
    }

    @Override
    public BlazeRodShotRenderState createRenderState() {
        return new BlazeRodShotRenderState();
    }

    @Override
    public void extractRenderState(BlazeRodShot entity, BlazeRodShotRenderState state, float partialTick) {
        super.extractRenderState(entity, state, partialTick);
        this.itemModelResolver.updateForNonLiving(state.item, new ItemStack(Items.BLAZE_ROD), ItemDisplayContext.GROUND, entity);

        Vec3 velocity = entity.getDeltaMovement();
        state.yaw = (float) (Mth.atan2(velocity.x, velocity.z) * (180.0 / Math.PI));
        state.pitch = (float) (Mth.atan2(velocity.y, velocity.horizontalDistance()) * (180.0 / Math.PI));
    }

    @Override
    public void submit(BlazeRodShotRenderState state, PoseStack pose, SubmitNodeCollector collector, CameraRenderState camera) {
        pose.pushPose();
        // Face the direction of travel, tilt to the flight pitch, then roll 45° and lay the rod flat
        // so its long axis is parallel to the movement.
        pose.mulPose(Axis.YP.rotationDegrees(state.yaw - 180.0f));
        pose.mulPose(Axis.ZP.rotationDegrees(state.pitch));
        pose.mulPose(Axis.XP.rotationDegrees(90.0f));
        pose.mulPose(Axis.ZP.rotationDegrees(45.0f+state.pitch));
        state.item.submit(pose, collector, state.lightCoords, OverlayTexture.NO_OVERLAY, 0);
        pose.popPose();
    }
}
