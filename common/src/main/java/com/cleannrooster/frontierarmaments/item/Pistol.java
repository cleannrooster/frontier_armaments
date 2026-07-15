package com.cleannrooster.frontierarmaments.item;

import com.cleannrooster.frontierarmaments.client.model.FrontierItemGeoModel;
import com.cleannrooster.frontierarmaments.entity.FireChargeShot;
import com.cleannrooster.frontierarmaments.entity.FrontierEntities;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.ChargedProjectiles;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

import java.util.function.Predicate;
import java.util.function.Supplier;

/// The Pistol — a [FrontierFirearmItem] that loads and fires **fire charges**, launching a single
/// [FireChargeShot] (15 base damage, ignores 40% armor). Damage scales ×1.2 per tier, multiplicatively.
public class Pistol extends FrontierFirearmItem {
    private static final float SHOT_SPEED = 12.5f;

    private final int tier;

    public Pistol(Properties properties, Supplier<? extends FrontierItemGeoModel<FrontierFirearmItem>> model, int tier) {
        super(properties, model);
        this.tier = tier;
    }

    /// Damage multiplier for this tier: ×1.2 per tier up, multiplicatively (tier 0 = 1.0).
    public float damageMultiplier() {
        return (float) Math.pow(1.2, this.tier);
    }

    @Override
    public Predicate<ItemStack> getAllSupportedProjectiles() {
        return stack -> stack.is(Items.FIRE_CHARGE);
    }

    @Override
    public void performShooting(Level level, LivingEntity shooter, InteractionHand hand, ItemStack weapon,
                                float velocity, float inaccuracy, LivingEntity target) {
        if (!(level instanceof ServerLevel serverLevel)) {
            weapon.set(DataComponents.CHARGED_PROJECTILES, ChargedProjectiles.EMPTY);
            return;
        }

        ChargedProjectiles charged = weapon.get(DataComponents.CHARGED_PROJECTILES);
        if (charged == null || charged.isEmpty()) {
            return;
        }

        Vec3 eye = shooter.getEyePosition();
        Vec3 look = shooter.getLookAngle().normalize();

        serverLevel.playSound(null, shooter.getX(), shooter.getY(), shooter.getZ(),
                SoundEvents.GENERIC_EXPLODE, SoundSource.PLAYERS, 1.0f, 1.0f);

        // Smaller, condensed muzzle blast.
        FirearmEffects.muzzleBlast(serverLevel, eye.add(look.scale(0.4)), look, 18, 15.0, 0.45, 0.5,
                ParticleTypes.SMALL_FLAME, ParticleTypes.SMOKE, shooter.getRandom());

        Vec3 spawn = eye.add(look.scale(0.5));
        FireChargeShot shot = new FireChargeShot(FrontierEntities.FIRE_CHARGE_SHOT.get(), serverLevel);
        shot.setOwner(shooter);
        shot.setPos(spawn.x, spawn.y, spawn.z);
        shot.setDeltaMovement(look.scale(SHOT_SPEED));
        shot.setDamageMultiplier(damageMultiplier());
        serverLevel.addFreshEntity(shot);

        weapon.set(DataComponents.CHARGED_PROJECTILES, ChargedProjectiles.EMPTY);
    }
}
