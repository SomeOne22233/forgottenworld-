package com.forgottenworld.mod.entity;

import com.forgottenworld.mod.sound.ForgottenSounds;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

/**
 * The Remnant — a ghostly silhouette that mimics the movements of the
 * original player who owned this world. It wanders their old paths,
 * builds nothing, breaks nothing. It just... exists. A memory made manifest.
 *
 * It only becomes hostile if the new player damages it or tries to "take"
 * things that belonged to the original player (opening their chests, etc.)
 */
public class RemnantEntity extends HostileEntity {

    private boolean provoked = false;

    public RemnantEntity(EntityType<? extends RemnantEntity> type, World world) {
        super(type, world);
    }

    public static DefaultAttributeContainer.Builder createAttributes() {
        return HostileEntity.createHostileAttributes()
            .add(EntityAttributes.GENERIC_MAX_HEALTH, 30.0)
            .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.18)
            .add(EntityAttributes.GENERIC_ATTACK_DAMAGE, 5.0)
            .add(EntityAttributes.GENERIC_FOLLOW_RANGE, 48.0);
    }

    @Override
    protected void initGoals() {
        this.goalSelector.add(1, new SwimGoal(this));
        this.goalSelector.add(2, new MeleeAttackGoal(this, 1.0, false));
        this.goalSelector.add(4, new WanderAroundFarGoal(this, 0.6));
        this.goalSelector.add(6, new LookAtEntityGoal(this, PlayerEntity.class, 8.0f));
        this.goalSelector.add(7, new LookAroundGoal(this));

        // Only targets the player when provoked
        this.targetSelector.add(1, new RevengeGoal(this));
    }

    @Override
    public void tick() {
        super.tick();

        // Emit eerie particle trail
        if (this.getWorld().isClient()) {
            Vec3d pos = this.getPos();
            for (int i = 0; i < 2; i++) {
                this.getWorld().addParticle(
                    ParticleTypes.ENTITY_EFFECT,
                    pos.x + (random.nextDouble() - 0.5) * 0.5,
                    pos.y + random.nextDouble() * 1.8,
                    pos.z + (random.nextDouble() - 0.5) * 0.5,
                    0.3, 0.3, 0.5
                );
            }
        }
    }

    @Override
    public boolean damage(DamageSource source, float amount) {
        boolean result = super.damage(source, amount);
        if (result && !provoked) {
            provoked = true;
            // Aggro all nearby Remnants when provoked
            this.getWorld().getEntitiesByClass(RemnantEntity.class,
                this.getBoundingBox().expand(16), e -> !e.equals(this))
                .forEach(r -> r.provoked = true);
        }
        return result;
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return ForgottenSounds.REMNANT_IDLE;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return ForgottenSounds.REMNANT_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return ForgottenSounds.REMNANT_DEATH;
    }

    @Override
    protected void dropLoot(DamageSource damageSource, boolean causedByPlayer) {
        if (this.getRandom().nextFloat() < 0.3f) {
            this.dropItem(com.forgottenworld.mod.item.ForgottenItems.VOID_SHARD);
        }
        if (this.getRandom().nextFloat() < 0.1f) {
            // Random lore book drop
            int chapter = this.getRandom().nextInt(5) + 1;
            this.dropStack(new net.minecraft.item.ItemStack(
                switch (chapter) {
                    case 1 -> com.forgottenworld.mod.item.ForgottenItems.LORE_BOOK_I;
                    case 2 -> com.forgottenworld.mod.item.ForgottenItems.LORE_BOOK_II;
                    case 3 -> com.forgottenworld.mod.item.ForgottenItems.LORE_BOOK_III;
                    case 4 -> com.forgottenworld.mod.item.ForgottenItems.LORE_BOOK_IV;
                    default -> com.forgottenworld.mod.item.ForgottenItems.LORE_BOOK_V;
                }
            ));
        }
    }
}
