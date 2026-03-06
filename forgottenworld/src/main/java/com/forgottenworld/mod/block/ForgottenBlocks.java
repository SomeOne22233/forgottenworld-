package com.forgottenworld.mod.block;

import com.forgottenworld.mod.ForgottenWorldMod;
import net.fabricmc.fabric.api.object.builder.v1.block.FabricBlockSettings;
import net.minecraft.block.Block;
import net.minecraft.block.MapColor;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.Identifier;

public class ForgottenBlocks {

    public static final Block FORGOTTEN_STONE = register("forgotten_stone",
        new Block(FabricBlockSettings.create().mapColor(MapColor.GRAY).strength(2.0f, 6.0f).sounds(BlockSoundGroup.STONE)));

    public static final Block FORGOTTEN_WOOD = register("forgotten_wood",
        new Block(FabricBlockSettings.create().mapColor(MapColor.OAK_TAN).strength(1.5f, 3.0f).sounds(BlockSoundGroup.WOOD)));

    public static final Block VOID_MOSS = register("void_moss",
        new Block(FabricBlockSettings.create().mapColor(MapColor.BLACK).strength(0.3f).sounds(BlockSoundGroup.MOSS)));

    public static final Block ECHO_GLASS = register("echo_glass",
        new Block(FabricBlockSettings.create().mapColor(MapColor.PALE_PURPLE).strength(0.3f).nonOpaque().sounds(BlockSoundGroup.GLASS)));

    public static final Block ETCHED_STONE = register("etched_stone",
        new Block(FabricBlockSettings.create().mapColor(MapColor.STONE_GRAY).strength(3.0f, 8.0f).luminance(state -> 2).sounds(BlockSoundGroup.STONE)));

    public static final Block THRESHOLD_FRAME = register("threshold_frame",
        new ThresholdFrameBlock(FabricBlockSettings.create().mapColor(MapColor.BLACK).strength(-1.0f, 3600000.0f).luminance(state -> 4).sounds(BlockSoundGroup.DEEPSLATE)));

    public static final Block THRESHOLD_PORTAL = register("threshold_portal",
        new ThresholdPortalBlock(FabricBlockSettings.create().mapColor(MapColor.BLACK).noCollision().dropsNothing().luminance(state -> 11)));

    private static Block register(String name, Block block) {
        return Registry.register(Registries.BLOCK, new Identifier(ForgottenWorldMod.MOD_ID, name), block);
    }

    public static void register() {
        ForgottenWorldMod.LOGGER.info("[Forgotten World] Registering blocks...");
    }
}
