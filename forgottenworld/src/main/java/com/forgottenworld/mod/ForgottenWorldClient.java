package com.forgottenworld.mod;

import com.forgottenworld.mod.entity.ForgottenEntities;
import com.forgottenworld.mod.events.AmbientSoundEvent;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public class ForgottenWorldClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        ForgottenEntities.registerRenderers();
        AmbientSoundEvent.register();
    }
}
