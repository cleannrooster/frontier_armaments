package com.cleannrooster.frontierarmaments.client;

import com.cleannrooster.frontierarmaments.client.renderer.BlazeRodShotRenderer;
import com.cleannrooster.frontierarmaments.entity.FrontierEntities;
import dev.architectury.registry.client.level.entity.EntityRendererRegistry;
import net.minecraft.client.renderer.entity.NoopRenderer;

/// Common client-side setup, invoked from each loader's client entrypoint.
///
/// Registers the firecannon projectile renderers: the blaze-rod shot renders as a spinning blaze rod,
/// the powder bolt is invisible (a [NoopRenderer]) — its fire/smoke trail is spawned server-side.
public final class FrontierArmamentsClient {
    private FrontierArmamentsClient() {
    }

    public static void init() {
        EntityRendererRegistry.register(FrontierEntities.BLAZE_ROD_SHOT, BlazeRodShotRenderer::new);
        EntityRendererRegistry.register(FrontierEntities.FIRECANNON_BOLT, NoopRenderer::new);
        EntityRendererRegistry.register(FrontierEntities.FIRE_CHARGE_SHOT, NoopRenderer::new);
    }
}
