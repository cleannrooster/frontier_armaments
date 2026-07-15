package com.cleannrooster.frontierarmaments.entity;

import com.cleannrooster.frontierarmaments.FrontierArmaments;
import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

/// Entity-type registration for the firecannon projectiles.
public final class FrontierEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(FrontierArmaments.MOD_ID, Registries.ENTITY_TYPE);

    public static final RegistrySupplier<EntityType<BlazeRodShot>> BLAZE_ROD_SHOT =
            ENTITY_TYPES.register("blaze_rod_shot", () -> EntityType.Builder.<BlazeRodShot>of(BlazeRodShot::new, MobCategory.MISC)
                    .sized(0.5f, 0.5f)
                    .clientTrackingRange(8)
                    .updateInterval(1)
                    // 1.21.1: EntityType.Builder.build takes the registry-name String, not a ResourceKey.
                    .build("blaze_rod_shot"));

    public static final RegistrySupplier<EntityType<FirecannonBolt>> FIRECANNON_BOLT =
            ENTITY_TYPES.register("firecannon_bolt", () -> EntityType.Builder.<FirecannonBolt>of(FirecannonBolt::new, MobCategory.MISC)
                    .sized(0.25f, 0.25f)
                    .clientTrackingRange(8)
                    .updateInterval(1)
                    .build("firecannon_bolt"));

    public static final RegistrySupplier<EntityType<FireChargeShot>> FIRE_CHARGE_SHOT =
            ENTITY_TYPES.register("fire_charge_shot", () -> EntityType.Builder.<FireChargeShot>of(FireChargeShot::new, MobCategory.MISC)
                    .sized(0.25f, 0.25f)
                    .clientTrackingRange(8)
                    .updateInterval(1)
                    .build("fire_charge_shot"));

    private FrontierEntities() {
    }

    public static void init() {
        ENTITY_TYPES.register();
    }
}
