package com.forgottenworld.mod;

import com.forgottenworld.mod.block.ForgottenBlocks;
import com.forgottenworld.mod.commands.TrollCommands;
import com.forgottenworld.mod.dimension.ForgottenDimension;
import com.forgottenworld.mod.entity.ForgottenEntities;
import com.forgottenworld.mod.item.ForgottenItems;
import com.forgottenworld.mod.lore.LoreBooks;
import com.forgottenworld.mod.sound.ForgottenSounds;
import com.forgottenworld.mod.world.ForgottenFeatures;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ForgottenWorldMod implements ModInitializer {

    public static final String MOD_ID = "forgottenworld";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("[Forgotten World] Something stirs in the lost places...");

        ForgottenSounds.register();
        ForgottenBlocks.register();
        ForgottenItems.register();
        LoreBooks.register();
        ForgottenEntities.register();
        ForgottenFeatures.register();
        ForgottenDimension.register();

        // Register NeonGamin's troll commands
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) ->
            TrollCommands.register(dispatcher));
    }
}
