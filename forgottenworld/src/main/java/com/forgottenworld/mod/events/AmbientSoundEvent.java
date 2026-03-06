package com.forgottenworld.mod.events;

import com.forgottenworld.mod.dimension.ForgottenDimension;
import com.forgottenworld.mod.sound.ForgottenSounds;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.sound.SoundCategory;
import net.minecraft.util.math.BlockPos;

import java.util.Random;

public class AmbientSoundEvent {

    private static int tickCounter = 0;
    private static final Random RANDOM = new Random();
    private static final int MIN_INTERVAL = 1200;
    private static final int MAX_INTERVAL = 3600;
    private static int nextSoundTick = MIN_INTERVAL;

    public static void register() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.player == null || client.world == null) return;
            tickCounter++;
            if (tickCounter >= nextSoundTick) {
                tickCounter = 0;
                nextSoundTick = MIN_INTERVAL + RANDOM.nextInt(MAX_INTERVAL - MIN_INTERVAL);
                boolean inForgottenDim = client.world.getRegistryKey().equals(ForgottenDimension.FORGOTTEN_WORLD_KEY);
                if (inForgottenDim || RANDOM.nextFloat() < 0.3f) {
                    playRandomAmbient(client);
                }
            }
        });
    }

    private static void playRandomAmbient(MinecraftClient client) {
        if (client.player == null || client.world == null) return;
        var sounds = new net.minecraft.sound.SoundEvent[]{
            ForgottenSounds.AMBIENT_WHISPER, ForgottenSounds.AMBIENT_HEARTBEAT,
            ForgottenSounds.AMBIENT_STATIC, ForgottenSounds.AMBIENT_DISTANT_SCREAM
        };
        var sound = sounds[RANDOM.nextInt(sounds.length)];
        BlockPos pos = client.player.getBlockPos();
        client.world.playSound(
            pos.getX() + (RANDOM.nextFloat() - 0.5f) * 16,
            pos.getY() + (RANDOM.nextFloat() - 0.5f) * 4,
            pos.getZ() + (RANDOM.nextFloat() - 0.5f) * 16,
            sound, SoundCategory.AMBIENT,
            0.4f + RANDOM.nextFloat() * 0.3f,
            0.7f + RANDOM.nextFloat() * 0.5f, false
        );
    }
}
