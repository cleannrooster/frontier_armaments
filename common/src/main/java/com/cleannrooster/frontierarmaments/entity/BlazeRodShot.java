package com.cleannrooster.frontierarmaments.entity;

import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.Level;

/// The blaze-rod shot: pierces up to 8 enemies (igniting them) and up to 4 blocks, is harmlessly
/// absorbed by the first block it meets after piercing any enemy, and deals 25 damage. Ignores 40% of
/// the target's armor (applied in {@code LivingEntityMixin}). Rendered as a spinning blaze rod.
public class BlazeRodShot extends AbstractFirecannonShot {
    public BlazeRodShot(EntityType<? extends Projectile> type, Level level) {
        super(type, level);
    }

    @Override
    protected float damage() {
        return 25.0f;
    }

    @Override
    protected int maxEnemyPierce() {
        return 8;
    }

    @Override
    protected int maxBlockPierce() {
        return 4;
    }

    @Override
    protected boolean bypassIFrames() {
        return false;
    }

    @Override
    protected boolean igniteTargets() {
        return true;
    }

    @Override
    public float armorPierceFraction() {
        return 0.4f;
    }

    @Override
    protected ParticleOptions[] trailParticles() {
        return new ParticleOptions[]{ParticleTypes.FLAME, ParticleTypes.SMOKE};
    }
}
