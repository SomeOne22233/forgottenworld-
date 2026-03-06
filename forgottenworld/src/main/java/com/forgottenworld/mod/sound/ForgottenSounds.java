package com.forgottenworld.mod.sound;

import com.forgottenworld.mod.ForgottenWorldMod;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Identifier;

public class ForgottenSounds {

    public static final SoundEvent AMBIENT_WHISPER = register("ambient.whisper");
    public static final SoundEvent AMBIENT_HEARTBEAT = register("ambient.heartbeat");
    public static final SoundEvent AMBIENT_DISTANT_SCREAM = register("ambient.distant_scream");
    public static final SoundEvent AMBIENT_STATIC = register("ambient.static");
    public static final SoundEvent WATCHER_IDLE = register("entity.watcher.idle");
    public static final SoundEvent WATCHER_HURT = register("entity.watcher.hurt");
    public static final SoundEvent WATCHER_DEATH = register("entity.watcher.death");
    public static final SoundEvent WATCHER_AMBIENT = register("entity.watcher.ambient");
    public static final SoundEvent REMNANT_IDLE = register("entity.remnant.idle");
    public static final SoundEvent REMNANT_HURT = register("entity.remnant.hurt");
    public static final SoundEvent REMNANT_DEATH = register("entity.remnant.death");
    public static final SoundEvent ITEM_CURSED_ARTIFACT_USE = register("item.cursed_artifact.use");
    public static final SoundEvent DIMENSION_ENTER = register("dimension.enter");
    public static final SoundEvent LORE_BOOK_OPEN = register("item.lore_book.open");

    private static SoundEvent register(String name) {
        Identifier id = new Identifier(ForgottenWorldMod.MOD_ID, name);
        return Registry.register(Registries.SOUND_EVENT, id, SoundEvent.of(id));
    }

    public static void register() {
        ForgottenWorldMod.LOGGER.info("[Forgotten World] Registering sounds...");
    }
}
