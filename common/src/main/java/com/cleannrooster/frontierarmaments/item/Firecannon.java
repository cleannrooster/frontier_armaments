package com.cleannrooster.frontierarmaments.item;

import com.cleannrooster.frontierarmaments.client.model.FrontierItemGeoModel;
import com.cleannrooster.frontierarmaments.entity.BlazeRodShot;
import com.cleannrooster.frontierarmaments.entity.FirecannonBolt;
import com.cleannrooster.frontierarmaments.entity.FrontierEntities;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.ChargedProjectiles;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

import java.util.function.Predicate;
import java.util.function.Supplier;

/// The Firecannon — a [FrontierFirearmItem] (crossbow-based) that loads a blaze rod or blaze powder.
///
/// The crossbow base handles charging/loading and ammo priority (held/off-hand first, then inventory);
/// we only change what counts as ammo and what gets fired:
///   - Blaze rod: one piercing [BlazeRodShot].
///   - Blaze powder: eight [FirecannonBolt]s in a 40° cone.
public class Firecannon extends FrontierFirearmItem {
    private static final float ROD_SPEED = 16.0f;
    private static final float BOLT_SPEED = 14.5f;
    private static final int BOLT_COUNT = 8;
    private static final double CONE_DEGREES = 12.0;

    private final int tier;

    public Firecannon(Properties properties, Supplier<? extends FrontierItemGeoModel<FrontierFirearmItem>> model, int tier) {
        super(properties, model);
        this.tier = tier;
    }

    /// Damage multiplier for this tier: ×1.2 per tier up, multiplicatively (tier 0 = 1.0).
    public float damageMultiplier() {
        return (float) Math.pow(1.2, this.tier);
    }

    @Override
    public Predicate<ItemStack> getAllSupportedProjectiles() {
        return stack -> stack.is(Items.BLAZE_ROD) || stack.is(Items.BLAZE_POWDER);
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

        // Thick, wide muzzle blast.
        FirearmEffects.muzzleBlast(serverLevel, eye.add(look.scale(0.5)), look, 55, 35.0, 0.7, 1.3,
                ParticleTypes.FLAME, ParticleTypes.LARGE_SMOKE, shooter.getRandom());

        if (charged.contains(Items.BLAZE_ROD)) {
            // Spawn centred on the view and offset forward so the rod clears the shooter.
            Vec3 spawn = eye.add(look.scale(0.75));
            BlazeRodShot shot = new BlazeRodShot(FrontierEntities.BLAZE_ROD_SHOT.get(), serverLevel);
            shot.setOwner(shooter);
            shot.setPos(spawn.x, spawn.y, spawn.z);
            shot.setDeltaMovement(look.scale(ROD_SPEED));
            shot.setDamageMultiplier(damageMultiplier());
            serverLevel.addFreshEntity(shot);
        } else {
            RandomSource random = shooter.getRandom();

            for (int i = 0; i < BOLT_COUNT; i++) {
                FirecannonBolt bolt = new FirecannonBolt(FrontierEntities.FIRECANNON_BOLT.get(), serverLevel);
                bolt.setOwner(shooter);
                bolt.setPos(eye.x, eye.y, eye.z);
                bolt.setDeltaMovement(coneDirection(look, CONE_DEGREES, random).scale(BOLT_SPEED));
                bolt.setDamageMultiplier(damageMultiplier());
                serverLevel.addFreshEntity(bolt);
            }
        }

        weapon.set(DataComponents.CHARGED_PROJECTILES, ChargedProjectiles.EMPTY);
    }

    /// A random unit vector within a cone of `coneDegrees` total angle around `axis`.
    private static Vec3 coneDirection(Vec3 axis, double coneDegrees, RandomSource random) {
        axis = axis.normalize();
        double maxAngle = Math.toRadians(coneDegrees) / 2.0;
        double phi = maxAngle * Math.sqrt(random.nextDouble());
        double theta = random.nextDouble() * 2.0 * Math.PI;

        Vec3 reference = Math.abs(axis.y) < 0.99 ? new Vec3(0.0, 1.0, 0.0) : new Vec3(1.0, 0.0, 0.0);
        Vec3 u = axis.cross(reference).normalize();
        Vec3 v = axis.cross(u).normalize();

        return axis.scale(Math.cos(phi))
                .add(u.scale(Math.sin(phi) * Math.cos(theta)))
                .add(v.scale(Math.sin(phi) * Math.sin(theta)))
                .normalize();
    }
}
