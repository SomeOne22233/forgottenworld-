package com.forgottenworld.mod.mixin;

import com.forgottenworld.mod.entity.WatcherEntity;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

@Environment(EnvType.CLIENT)
@Mixin(GameRenderer.class)
public class ClientMixin {

    @Inject(at = @At("HEAD"), method = "render")
    private void onRender(float tickDelta, long startTime, boolean tick, CallbackInfo ci) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null || client.world == null) return;

        List<WatcherEntity> nearby = client.world.getEntitiesByClass(
            WatcherEntity.class,
            client.player.getBoundingBox().expand(20),
            e -> true
        );

        if (!nearby.isEmpty()) {
            double closest = nearby.stream()
                .mapToDouble(w -> client.player.squaredDistanceTo(w))
                .min().orElse(400);

            if (closest < 100 && !client.player.hasStatusEffect(StatusEffects.NAUSEA)) {
                client.player.addStatusEffect(
                    new StatusEffectInstance(StatusEffects.NAUSEA, 60, 0, false, false));
            }
        }
    }
}
