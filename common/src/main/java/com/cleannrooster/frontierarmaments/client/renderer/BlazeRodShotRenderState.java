package com.cleannrooster.frontierarmaments.client.renderer;

import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.item.ItemStackRenderState;

/// Render state for [com.cleannrooster.frontierarmaments.entity.BlazeRodShot]: the resolved blaze-rod
/// item plus the shot's flight yaw/pitch so the model can be aligned to its movement.
public class BlazeRodShotRenderState extends EntityRenderState {
    public final ItemStackRenderState item = new ItemStackRenderState();
    public float yaw;
    public float pitch;
}
