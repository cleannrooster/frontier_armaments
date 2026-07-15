package com.cleannrooster.frontierarmaments.client.renderer;

import com.cleannrooster.frontierarmaments.entity.BlazeRodShot;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.Vec3;

/// Renders the blaze-rod shot as a spinning blaze rod aligned to its flight direction.
///
/// The rod is oriented along the movement vector and rolled 45°, giving the "spear" look described in
/// the spec. The exact orientation of a 3D item depends on its model; the rotations below are a
/// sensible starting point — tune the four `mulPose` calls in-game if the rod looks off-axis.
///
/// 1.21.1 uses the direct-render `EntityRenderer` model (no separate render state / submit-node
/// collector, which are 1.21.5+): the item is drawn immediately in [#render].
public class BlazeRodShotRenderer extends EntityRenderer<BlazeRodShot> {
    private final ItemRenderer itemRenderer;
    private final ItemStack blazeRod = new ItemStack(Items.BLAZE_ROD);

    public BlazeRodShotRenderer(EntityRendererProvider.Context context) {
        super(context);
        this.itemRenderer = context.getItemRenderer();
    }

    @Override
    public void render(BlazeRodShot entity, float entityYaw, float partialTicks, PoseStack pose,
                       MultiBufferSource buffer, int packedLight) {
        Vec3 velocity = entity.getDeltaMovement();
        float yaw = (float) (Mth.atan2(velocity.x, velocity.z) * (180.0 / Math.PI));
        float pitch = (float) (Mth.atan2(velocity.y, velocity.horizontalDistance()) * (180.0 / Math.PI));

        pose.pushPose();
        // Face the direction of travel, tilt to the flight pitch, then roll 45° and lay the rod flat
        // so its long axis is parallel to the movement.
        pose.mulPose(Axis.YP.rotationDegrees(yaw - 180.0f));
        pose.mulPose(Axis.ZP.rotationDegrees(pitch));
        pose.mulPose(Axis.XP.rotationDegrees(90.0f));
        pose.mulPose(Axis.ZP.rotationDegrees(45.0f + pitch));
        this.itemRenderer.renderStatic(this.blazeRod, ItemDisplayContext.GROUND, packedLight,
                OverlayTexture.NO_OVERLAY, pose, buffer, entity.level(), entity.getId());
        pose.popPose();

        super.render(entity, entityYaw, partialTicks, pose, buffer, packedLight);
    }

    @Override
    public ResourceLocation getTextureLocation(BlazeRodShot entity) {
        // Item rendering supplies its own atlas texture; return the block atlas as the nominal sheet.
        return InventoryMenu.BLOCK_ATLAS;
    }
}
