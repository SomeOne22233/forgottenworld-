package com.forgottenworld.mod.entity;

import com.forgottenworld.mod.ForgottenWorldMod;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricEntityTypeBuilder;
import net.minecraft.entity.EntityDimensions;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ForgottenEntities {

    public static final EntityType<WatcherEntity> WATCHER = Registry.register(
        Registries.ENTITY_TYPE,
        new Identifier(ForgottenWorldMod.MOD_ID, "watcher"),
        FabricEntityTypeBuilder.create(SpawnGroup.MONSTER, WatcherEntity::new)
            .dimensions(EntityDimensions.fixed(0.8f, 2.5f))
            .build()
    );

    public static final EntityType<RemnantEntity> REMNANT = Registry.register(
        Registries.ENTITY_TYPE,
        new Identifier(ForgottenWorldMod.MOD_ID, "remnant"),
        FabricEntityTypeBuilder.create(SpawnGroup.MONSTER, RemnantEntity::new)
            .dimensions(EntityDimensions.fixed(0.6f, 1.8f))
            .build()
    );

    public static void register() {
        ForgottenWorldMod.LOGGER.info("[Forgotten World] Registering entities...");
        FabricDefaultAttributeRegistry.register(WATCHER, WatcherEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(REMNANT, RemnantEntity.createAttributes());
    }

    public static void registerRenderers() {
        // Client-side renderer registration goes here
    }
}
