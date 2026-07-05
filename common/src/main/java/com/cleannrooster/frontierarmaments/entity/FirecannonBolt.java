package com.cleannrooster.frontierarmaments.entity;

import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.Level;

/// The blaze-powder bolt: fired eight-at-once in a cone, invisible (rendered with a NoopRenderer),
/// deals 3 damage bypassing invulnerability frames, and dies on its first hit. Fire + smoke trail.
public class FirecannonBolt extends AbstractFirecannonShot {
    public FirecannonBolt(EntityType<? extends Projectile> type, Level level) {
        super(type, level);
    }

    @Override
    protected float damage() {
        return 3.0f;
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
        return true;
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
    protected ParticleOptions[] trailParticles() {
        return new ParticleOptions[]{ParticleTypes.SMALL_FLAME, ParticleTypes.SMOKE};
    }
}
