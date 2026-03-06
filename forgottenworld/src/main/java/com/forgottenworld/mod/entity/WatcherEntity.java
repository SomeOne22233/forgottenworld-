package com.forgottenworld.mod.entity;

import com.forgottenworld.mod.sound.ForgottenSounds;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.world.World;
import net.minecraft.util.math.Vec3d;

public class WatcherEntity extends HostileEntity {

    private int stareTimer = 0;
    private boolean isStaring = false;
    private PlayerEntity targetPlayer = null;

    public WatcherEntity(EntityType<? extends WatcherEntity> type, World world) {
        super(type, world);
        this.setStepHeight(1.0f);
    }

    public static DefaultAttributeContainer.Builder createAttributes() {
        return HostileEntity.createHostileAttributes()
            .add(EntityAttributes.GENERIC_MAX_HEALTH, 60.0)
            .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.22)
            .add(EntityAttributes.GENERIC_ATTACK_DAMAGE, 8.0)
            .add(EntityAttributes.GENERIC_FOLLOW_RANGE, 64.0)
            .add(EntityAttributes.GENERIC_KNOCKBACK_RESISTANCE, 0.8);
    }

    @Override
    protected void initGoals() {
        this.goalSelector.add(1, new SwimGoal(this));
        this.goalSelector.add(2, new WatcherStareGoal(this));
        this.goalSelector.add(3, new MeleeAttackGoal(this, 1.0, true));
        this.goalSelector.add(5, new WanderAroundFarGoal(this, 0.7));
        this.goalSelector.add(6, new LookAtEntityGoal(this, PlayerEntity.class, 12.0f));

        this.targetSelector.add(1, new ActiveTargetGoal<>(this, PlayerEntity.class, true));
    }

    @Override
    public void tick() {
        super.tick();

        if (!this.getWorld().isClient()) {
            // The Watcher only moves when NOT being looked at by the player
            PlayerEntity nearest = this.getWorld().getClosestPlayer(this, 32);
            if (nearest != null) {
                boolean playerLooking = isPlayerLookingAt(nearest);
                this.setMovementSpeed(playerLooking ? 0.0f : 0.22f);

                if (playerLooking) {
                    stareTimer++;
                    // After 3 seconds of being stared at — ATTACK
                    if (stareTimer > 60) {
                        this.setTarget(nearest);
                        stareTimer = 0;
                    }
                } else {
                    stareTimer = 0;
                }
            }
        }

        // Spawn void particles while alive
        if (this.getWorld().isClient() && this.getRandom().nextInt(5) == 0) {
            Vec3d pos = this.getPos();
            this.getWorld().addParticle(ParticleTypes.SOUL,
                pos.x + (random.nextDouble() - 0.5),
                pos.y + random.nextDouble() * 2,
                pos.z + (random.nextDouble() - 0.5),
                0, 0.05, 0);
        }
    }

    private boolean isPlayerLookingAt(PlayerEntity player) {
        Vec3d lookVec = player.getRotationVec(1.0f).normalize();
        Vec3d toEntity = this.getPos().subtract(player.getEyePos()).normalize();
        double dot = lookVec.dotProduct(toEntity);
        double distanceSq = player.squaredDistanceTo(this);
        // Within 24 blocks and within ~30° FOV
        return dot > 0.85 && distanceSq < 576;
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return ForgottenSounds.WATCHER_AMBIENT;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return ForgottenSounds.WATCHER_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return ForgottenSounds.WATCHER_DEATH;
    }

    @Override
    protected void dropLoot(DamageSource damageSource, boolean causedByPlayer) {
        // Drop echo fragments
        this.dropItem(com.forgottenworld.mod.item.ForgottenItems.ECHO_FRAGMENT);
        if (this.getRandom().nextFloat() < 0.2f) {
            this.dropItem(com.forgottenworld.mod.item.ForgottenItems.WATCHERS_EYE);
        }
    }
}
