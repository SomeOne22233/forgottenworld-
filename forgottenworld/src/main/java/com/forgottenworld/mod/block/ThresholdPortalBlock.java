package com.forgottenworld.mod.block;

import com.forgottenworld.mod.dimension.ForgottenDimension;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.server.MinecraftServer;
import net.minecraft.registry.RegistryKey;
import com.forgottenworld.mod.sound.ForgottenSounds;

import java.util.Random;

public class ThresholdPortalBlock extends Block {

    public ThresholdPortalBlock(Settings settings) {
        super(settings);
    }

    @Override
    public void onEntityCollision(BlockState state, World world, BlockPos pos, Entity entity) {
        if (!world.isClient() && entity instanceof PlayerEntity player) {
            ServerWorld serverWorld = (ServerWorld) world;
            MinecraftServer server = serverWorld.getServer();

            RegistryKey<World> targetKey = world.getRegistryKey().equals(ForgottenDimension.FORGOTTEN_WORLD_KEY)
                ? World.OVERWORLD
                : ForgottenDimension.FORGOTTEN_WORLD_KEY;

            ServerWorld targetWorld = server.getWorld(targetKey);
            if (targetWorld != null) {
                world.playSound(null, pos, ForgottenSounds.DIMENSION_ENTER,
                    SoundCategory.BLOCKS, 1.5f, 0.5f);
                player.teleport(targetWorld,
                    player.getX(), 64, player.getZ(),
                    player.getYaw(), player.getPitch());
            }
        }
    }

    @Override
    public void randomDisplayTick(BlockState state, World world, BlockPos pos, net.minecraft.util.math.random.Random random) {
        // Eerie particle effects in portal
        for (int i = 0; i < 4; i++) {
            double x = pos.getX() + random.nextDouble();
            double y = pos.getY() + random.nextDouble();
            double z = pos.getZ() + random.nextDouble();
            world.addParticle(ParticleTypes.PORTAL, x, y, z,
                (random.nextDouble() - 0.5) * 0.5,
                random.nextDouble() - 0.5,
                (random.nextDouble() - 0.5) * 0.5);
        }
    }
}
