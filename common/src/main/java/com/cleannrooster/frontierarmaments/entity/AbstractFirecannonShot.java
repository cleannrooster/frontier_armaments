package com.cleannrooster.frontierarmaments.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

import java.util.HashSet;
import java.util.Set;

/// Base for the firecannon's straight-flying, piercing projectiles.
///
/// Movement, collision, piercing and the particle trail are handled here in [#tick]; subclasses only
/// configure damage/pierce limits/effects. Server-authoritative: hits and particles are done on the
/// server so all nearby players see them.
public abstract class AbstractFirecannonShot extends Projectile {
    private final Set<Integer> piercedEntities = new HashSet<>();
    protected int enemiesPierced = 0;
    protected int blocksPierced = 0;
    private BlockPos lastCountedBlock = null;

    protected AbstractFirecannonShot(EntityType<? extends Projectile> type, Level level) {
        super(type, level);
        this.setNoGravity(true);
    }

    // ---- per-projectile configuration ----
    protected abstract float damage();

    protected abstract int maxEnemyPierce();

    protected abstract int maxBlockPierce();

    protected abstract boolean bypassIFrames();

    protected abstract boolean igniteTargets();

    protected abstract ParticleOptions[] trailParticles();

    protected float launchSpeed() {
        return 3.0f;
    }

    private float damageMultiplier = 1.0f;

    /// Scales this shot's damage. The firing weapon sets this before spawn from its tier
    /// (×1.2 per tier up, multiplicatively).
    public void setDamageMultiplier(float multiplier) {
        this.damageMultiplier = multiplier;
    }

    /// Fraction of the target's armor this shot ignores (0 = none). Read by `LivingEntityMixin`.
    /// Public so the mixin (a different package) can query it.
    public float armorPierceFraction() {
        return 0.0f;
    }

    // ---- required Entity/Projectile overrides ----
    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
    }

    @Override
    protected void readAdditionalSaveData(ValueInput input) {
    }

    @Override
    protected void addAdditionalSaveData(ValueOutput output) {
    }

    @Override
    public boolean hurtServer(ServerLevel level, DamageSource source, float amount) {
        return false;
    }

    @Override
    protected boolean canHitEntity(Entity entity) {
        // Never hit the shooter — otherwise the shot "pierces" its owner on spawn, which (for the
        // blaze rod) makes the very next block absorb it instead of piercing through.
        return entity != getOwner()
                && super.canHitEntity(entity)
                && !this.piercedEntities.contains(entity.getId());
    }

    @Override
    public void tick() {
        super.tick();

        Level level = level();
        Vec3 pos = position();
        Vec3 movement = getDeltaMovement();
        Vec3 next = pos.add(movement);

        if (level instanceof ServerLevel serverLevel) {
            // Entities swept along this tick's movement (piercing handled via the ignore set).
            AABB swept = getBoundingBox().expandTowards(movement).inflate(0.3);
            for (Entity entity : level.getEntities(this, swept, this::canHitEntity)) {
                onHitEntity(new EntityHitResult(entity));
                if (isRemoved()) {
                    return;
                }
            }

            // First block along the movement vector (we fly with no physics and count blocks manually).
            BlockHitResult blockHit = level.clip(new ClipContext(pos, next, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, this));
            if (blockHit.getType() == HitResult.Type.BLOCK && !blockHit.getBlockPos().equals(this.lastCountedBlock)) {
                this.lastCountedBlock = blockHit.getBlockPos().immutable();
                onHitBlock(blockHit);
                if (isRemoved()) {
                    return;
                }
            }

            for (ParticleOptions particle : trailParticles()) {
                serverLevel.sendParticles(particle, getX(), getY(), getZ(), 1, 0.02, 0.02, 0.02, 0.0);
            }
        }

        setPos(next.x, next.y, next.z);
        updateRotationFromMovement();

        if (this.tickCount > 120) {
            discard();
        }
    }

    @Override
    protected void onHitEntity(EntityHitResult result) {
        Entity target = result.getEntity();
        this.piercedEntities.add(target.getId());
        this.enemiesPierced++;

        if (level() instanceof ServerLevel serverLevel) {
            Entity owner = getOwner();
            DamageSource source = serverLevel.damageSources().mobProjectile ( this, owner instanceof LivingEntity living ? living : null );

            if (bypassIFrames()) {
                target.invulnerableTime = 0;
            }

            target.hurtServer(serverLevel, source, damage() * this.damageMultiplier);

            if (igniteTargets()) {
                target.igniteForSeconds(5.0f);
            }
        }

        if (this.enemiesPierced >= maxEnemyPierce()) {
            discard();
        }
    }

    @Override
    protected void onHitBlock(BlockHitResult result) {
        // Once we've pierced any enemy, the first block harmlessly absorbs the shot (no break).
        if (this.enemiesPierced > 0) {
            discard();
            return;
        }

        this.blocksPierced++;
        if (this.blocksPierced > maxBlockPierce()) {
            discard();
        }
    }

    private void updateRotationFromMovement() {
        Vec3 v = getDeltaMovement();
        double horizontal = v.horizontalDistance();
        setYRot((float) (Mth.atan2(v.x, v.z) * (180.0 / Math.PI)));
        setXRot((float) (Mth.atan2(v.y, horizontal) * (180.0 / Math.PI)));
        this.yRotO = getYRot();
        this.xRotO = getXRot();
    }
}
