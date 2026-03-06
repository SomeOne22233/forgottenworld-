package com.forgottenworld.mod.item;

import com.forgottenworld.mod.sound.ForgottenSounds;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.world.World;

import java.util.List;

public class WatchersEyeItem extends Item {

    private static final int COOLDOWN_TICKS = 200;

    public WatchersEyeItem(Settings settings) {
        super(settings);
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        ItemStack stack = user.getStackInHand(hand);
        if (user.getItemCooldownManager().isCoolingDown(this)) return TypedActionResult.fail(stack);

        world.playSound(null, user.getBlockPos(), ForgottenSounds.ITEM_CURSED_ARTIFACT_USE, SoundCategory.PLAYERS, 1.0f, 0.7f);

        if (!world.isClient()) {
            user.addStatusEffect(new StatusEffectInstance(StatusEffects.NIGHT_VISION, 200, 0));
            user.addStatusEffect(new StatusEffectInstance(StatusEffects.GLOWING, 200, 0));
            user.addStatusEffect(new StatusEffectInstance(StatusEffects.DARKNESS, 60, 0));
            user.addStatusEffect(new StatusEffectInstance(StatusEffects.SLOWNESS, 100, 1));

            List<Entity> nearby = world.getOtherEntities(user, user.getBoundingBox().expand(32), e -> e instanceof LivingEntity);
            for (Entity e : nearby) {
                if (e instanceof LivingEntity living) {
                    living.addStatusEffect(new StatusEffectInstance(StatusEffects.GLOWING, 200, 0));
                }
            }

            if (world instanceof ServerWorld serverWorld) {
                serverWorld.spawnParticles(ParticleTypes.SOUL, user.getX(), user.getY() + 1, user.getZ(), 20, 0.5, 0.5, 0.5, 0.1);
            }
            user.getItemCooldownManager().set(this, COOLDOWN_TICKS);
        }
        return TypedActionResult.success(stack);
    }

    @Override
    public Text getName(ItemStack stack) {
        return Text.translatable("item.forgottenworld.watchers_eye");
    }
}
