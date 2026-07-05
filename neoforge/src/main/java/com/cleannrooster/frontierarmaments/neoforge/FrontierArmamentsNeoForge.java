package com.cleannrooster.frontierarmaments.neoforge;

import com.cleannrooster.frontierarmaments.FrontierArmaments;
import com.cleannrooster.frontierarmaments.FrontierAttributes;
import com.cleannrooster.frontierarmaments.client.FrontierArmamentsClient;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.neoforge.event.entity.EntityAttributeModificationEvent;

@Mod(FrontierArmaments.MOD_ID)
public final class FrontierArmamentsNeoForge {
    public FrontierArmamentsNeoForge(IEventBus modEventBus) {
        FrontierNeoForgeAttributes.register(modEventBus);

        FrontierArmaments.init();

       // modEventBus.addListener(FrontierArmamentsNeoForge::onAttributeModification);

        if (FMLEnvironment.getDist() == Dist.CLIENT) {
            FrontierArmamentsClient.init();
        }
    }

   /* /// NeoForge adds custom attributes to entities here (fires after registration, so the holders are
    /// bound) — Fabric uses a createLivingAttributes mixin instead.
    private static void onAttributeModification(EntityAttributeModificationEvent event) {
        for (EntityType<? extends LivingEntity> type : event.getTypes()) {
            if (!event.has(type, FrontierAttributes.RELOAD_SPEED)) {
                event.add(type, FrontierAttributes.RELOAD_SPEED);
            }
            if (!event.has(type, FrontierAttributes.ITEM_USE_MOVEMENT)) {
                event.add(type, FrontierAttributes.ITEM_USE_MOVEMENT);
            }
        }
    }*/
}
