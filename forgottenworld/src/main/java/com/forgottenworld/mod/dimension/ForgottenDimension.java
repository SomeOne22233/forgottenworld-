package com.forgottenworld.mod.dimension;

import com.forgottenworld.mod.ForgottenWorldMod;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.minecraft.world.World;

public class ForgottenDimension {

    public static final RegistryKey<World> FORGOTTEN_WORLD_KEY = RegistryKey.of(
        RegistryKeys.WORLD,
        new Identifier(ForgottenWorldMod.MOD_ID, "forgotten_world")
    );

    public static void register() {
        ForgottenWorldMod.LOGGER.info("[Forgotten World] Registering dimension...");
    }
}
