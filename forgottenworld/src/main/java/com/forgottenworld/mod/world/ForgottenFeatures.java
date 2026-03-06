package com.forgottenworld.mod.world;

import com.forgottenworld.mod.ForgottenWorldMod;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.minecraft.world.gen.GenerationStep;
import net.minecraft.world.gen.feature.PlacedFeature;

public class ForgottenFeatures {

    public static final RegistryKey<PlacedFeature> FORGOTTEN_HOUSE_KEY =
        RegistryKey.of(RegistryKeys.PLACED_FEATURE, new Identifier(ForgottenWorldMod.MOD_ID, "forgotten_house"));

    public static void register() {
        ForgottenWorldMod.LOGGER.info("[Forgotten World] Registering world features...");
        BiomeModifications.addFeature(
            BiomeSelectors.foundInOverworld(),
            GenerationStep.Feature.SURFACE_STRUCTURES,
            FORGOTTEN_HOUSE_KEY
        );
    }
}
