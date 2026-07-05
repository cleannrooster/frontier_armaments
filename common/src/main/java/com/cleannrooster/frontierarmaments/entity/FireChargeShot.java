package com.cleannrooster.frontierarmaments.entity;

import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.Level;

/// The pistol's fire-charge shot: a single projectile, 15 base damage, ignores 40% armor, dies on its
/// first hit. Invisible (rendered with a NoopRenderer) with a fire + smoke trail — the same visual
/// treatment as the firecannon's blaze-powder bolt, but a single shot. Damage scales with pistol tier.
public class FireChargeShot extends AbstractFirecannonShot {
    public FireChargeShot(EntityType<? extends Projectile> type, Level level) {
        super(type, level);
    }

    @Override
    protected float damage() {
        return 15.0f;
    }

    @Override
    protected int maxEnemyPierce() {
        return 1;
    }

    @Override
    protected int maxBlockPierce() {
        return 0;
    }

    @Override
    protected boolean bypassIFrames() {
        return false;
    }

    @Override
    protected boolean igniteTargets() {
        return false;
    }

    @Override
    protected float launchSpeed() {
        return 2.5f;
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
