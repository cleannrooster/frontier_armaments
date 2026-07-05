package com.cleannrooster.frontierarmaments.item;

import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.phys.Vec3;

/// Shared muzzle-blast effect for the firearms: a forward-facing cone of fire + smoke particles.
public final class FirearmEffects {
    private FirearmEffects() {
    }

    /// Spawns a cone of fire + smoke particles from `origin`, spraying forward along `direction`.
    ///
    /// Each particle is sent individually (count 0) so it carries a directional velocity — the delta
    /// vector *is* the velocity. A larger `count`/`coneDegrees`/`lengthSpread` reads as a thicker blast.
    ///
    /// @param count        number of particles
    /// @param coneDegrees  full cone angle around `direction`
    /// @param speed        base outward velocity
    /// @param lengthSpread how far forward from `origin` particles may start
    public static void muzzleBlast(ServerLevel level, Vec3 origin, Vec3 direction, int count,
                                   double coneDegrees, double speed, double lengthSpread,
                                   ParticleOptions flame, ParticleOptions smoke, RandomSource random) {
        Vec3 axis = direction.normalize();

        for (int i = 0; i < count; i++) {
            Vec3 velocity = coneDirection(axis, coneDegrees, random).scale(speed * (0.6 + random.nextDouble() * 0.7));
            Vec3 pos = origin.add(axis.scale(random.nextDouble() * lengthSpread));
            ParticleOptions particle = random.nextBoolean() ? flame : smoke;

            level.sendParticles(particle, pos.x, pos.y, pos.z, 0, velocity.x, velocity.y, velocity.z, 1.0);
        }
    }

    /// A random unit vector within a cone of `coneDegrees` total angle around `axis`.
    private static Vec3 coneDirection(Vec3 axis, double coneDegrees, RandomSource random) {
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
