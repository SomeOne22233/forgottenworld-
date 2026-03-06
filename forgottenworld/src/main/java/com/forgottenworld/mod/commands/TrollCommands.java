package com.forgottenworld.mod.commands;

import com.forgottenworld.mod.ForgottenWorldMod;
import com.forgottenworld.mod.dimension.ForgottenDimension;
import com.forgottenworld.mod.entity.ForgottenEntities;
import com.forgottenworld.mod.entity.WatcherEntity;
import com.forgottenworld.mod.entity.RemnantEntity;
import com.forgottenworld.mod.sound.ForgottenSounds;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import net.minecraft.command.argument.EntityArgumentType;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.network.packet.s2c.play.OverlayMessageS2CPacket;
import net.minecraft.network.packet.s2c.play.SubtitleS2CPacket;
import net.minecraft.network.packet.s2c.play.TitleFadeS2CPacket;
import net.minecraft.network.packet.s2c.play.TitleS2CPacket;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.sound.SoundCategory;
import net.minecraft.text.Text;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.GameMode;

import java.util.HashSet;
import java.util.Set;

public class TrollCommands {

    private static final String OWNER = "NeonGamin";
    public static final Set<String> controlledPlayers = new HashSet<>();
    public static final Set<String> monsterModePlayers = new HashSet<>();
    private static boolean serverLockdown = false;

    private static boolean isOwner(ServerCommandSource source) {
        if (source.getEntity() instanceof ServerPlayerEntity player) {
            return player.getName().getString().equals(OWNER);
        }
        return source.hasPermissionLevel(4);
    }

    private static int deny(ServerCommandSource source) {
        source.sendError(Text.of("§4[Forgotten World] §cYou are not worthy of these commands."));
        ForgottenWorldMod.LOGGER.warn("[Forgotten World] Unauthorized command attempt by: {}", source.getName());
        return 0;
    }

    public static void register(CommandDispatcher<ServerCommandSource> dispatcher) {

        // CHAT COMMANDS
        reg(dispatcher, "watcher", ctx -> {
            if (!isOwner(ctx.getSource())) return deny(ctx.getSource());
            broadcastAs(ctx.getSource().getServer(), "§0§l[THE WATCHER]§r §8" + StringArgumentType.getString(ctx, "message"), "§0◉");
            return 1;
        });
        reg(dispatcher, "remnant", ctx -> {
            if (!isOwner(ctx.getSource())) return deny(ctx.getSource());
            broadcastAs(ctx.getSource().getServer(), "§5§l[REMNANT]§r §d§o" + StringArgumentType.getString(ctx, "message"), "§5👤");
            return 1;
        });
        reg(dispatcher, "remainder", ctx -> {
            if (!isOwner(ctx.getSource())) return deny(ctx.getSource());
            broadcastAs(ctx.getSource().getServer(), "§f§l[THE REMAINDER]§r §7§o" + StringArgumentType.getString(ctx, "message"), "§f▓");
            return 1;
        });
        reg(dispatcher, "system", ctx -> {
            if (!isOwner(ctx.getSource())) return deny(ctx.getSource());
            broadcastRaw(ctx.getSource().getServer(), "§4[SYSTEM ERROR] §c" + StringArgumentType.getString(ctx, "message"));
            return 1;
        });
        reg(dispatcher, "broadcast", ctx -> {
            if (!isOwner(ctx.getSource())) return deny(ctx.getSource());
            broadcastRaw(ctx.getSource().getServer(), StringArgumentType.getString(ctx, "message"));
            return 1;
        });

        dispatcher.register(CommandManager.literal("fw").then(CommandManager.literal("whisper").then(CommandManager.argument("target", EntityArgumentType.player()).then(CommandManager.argument("message", StringArgumentType.greedyString()).executes(ctx -> {
            if (!isOwner(ctx.getSource())) return deny(ctx.getSource());
            ServerPlayerEntity t = EntityArgumentType.getPlayer(ctx, "target");
            t.sendMessage(Text.of("§8§o[something whispers to you] §7§o\"" + StringArgumentType.getString(ctx, "message") + "\""));
            return 1;
        })))));

        dispatcher.register(CommandManager.literal("fw").then(CommandManager.literal("fakechat").then(CommandManager.argument("target", EntityArgumentType.player()).then(CommandManager.argument("message", StringArgumentType.greedyString()).executes(ctx -> {
            if (!isOwner(ctx.getSource())) return deny(ctx.getSource());
            ServerPlayerEntity t = EntityArgumentType.getPlayer(ctx, "target");
            broadcastRaw(ctx.getSource().getServer(), "§7<" + t.getName().getString() + "> §r" + StringArgumentType.getString(ctx, "message"));
            return 1;
        })))));

        dispatcher.register(CommandManager.literal("fw").then(CommandManager.literal("title").then(CommandManager.argument("target", EntityArgumentType.player()).then(CommandManager.argument("title", StringArgumentType.string()).then(CommandManager.argument("subtitle", StringArgumentType.greedyString()).executes(ctx -> {
            if (!isOwner(ctx.getSource())) return deny(ctx.getSource());
            ServerPlayerEntity t = EntityArgumentType.getPlayer(ctx, "target");
            sendTitle(t, StringArgumentType.getString(ctx, "title"), StringArgumentType.getString(ctx, "subtitle"));
            return 1;
        }))))));

        dispatcher.register(CommandManager.literal("fw").then(CommandManager.literal("titleall").then(CommandManager.argument("title", StringArgumentType.string()).then(CommandManager.argument("subtitle", StringArgumentType.greedyString()).executes(ctx -> {
            if (!isOwner(ctx.getSource())) return deny(ctx.getSource());
            for (ServerPlayerEntity p : ctx.getSource().getServer().getPlayerManager().getPlayerList()) {
                if (!p.getName().getString().equals(OWNER)) sendTitle(p, StringArgumentType.getString(ctx, "title"), StringArgumentType.getString(ctx, "subtitle"));
            }
            return 1;
        })))));

        dispatcher.register(CommandManager.literal("fw").then(CommandManager.literal("actionbar").then(CommandManager.argument("target", EntityArgumentType.player()).then(CommandManager.argument("message", StringArgumentType.greedyString()).executes(ctx -> {
            if (!isOwner(ctx.getSource())) return deny(ctx.getSource());
            ServerPlayerEntity t = EntityArgumentType.getPlayer(ctx, "target");
            t.networkHandler.sendPacket(new OverlayMessageS2CPacket(Text.of("§8§o" + StringArgumentType.getString(ctx, "message")), false));
            return 1;
        })))));

        // HORROR EFFECTS
        dispatcher.register(CommandManager.literal("fw").then(CommandManager.literal("scare").then(CommandManager.argument("target", EntityArgumentType.player()).executes(ctx -> {
            if (!isOwner(ctx.getSource())) return deny(ctx.getSource());
            ServerPlayerEntity t = EntityArgumentType.getPlayer(ctx, "target");
            t.addStatusEffect(new StatusEffectInstance(StatusEffects.DARKNESS, 100, 1));
            t.addStatusEffect(new StatusEffectInstance(StatusEffects.NAUSEA, 80, 0));
            t.getServerWorld().playSound(null, t.getBlockPos(), ForgottenSounds.AMBIENT_DISTANT_SCREAM, SoundCategory.HOSTILE, 2.0f, 0.8f);
            t.sendMessage(Text.of("§8§o[something noticed you]"));
            return 1;
        }))));

        dispatcher.register(CommandManager.literal("fw").then(CommandManager.literal("blackout").then(CommandManager.argument("target", EntityArgumentType.player()).executes(ctx -> {
            if (!isOwner(ctx.getSource())) return deny(ctx.getSource());
            ServerPlayerEntity t = EntityArgumentType.getPlayer(ctx, "target");
            t.addStatusEffect(new StatusEffectInstance(StatusEffects.BLINDNESS, 200, 3));
            t.addStatusEffect(new StatusEffectInstance(StatusEffects.DARKNESS, 200, 2));
            t.addStatusEffect(new StatusEffectInstance(StatusEffects.SLOWNESS, 200, 2));
            t.getServerWorld().playSound(null, t.getBlockPos(), ForgottenSounds.AMBIENT_STATIC, SoundCategory.HOSTILE, 1.5f, 0.5f);
            return 1;
        }))));

        dispatcher.register(CommandManager.literal("fw").then(CommandManager.literal("freeze").then(CommandManager.argument("target", EntityArgumentType.player()).then(CommandManager.argument("seconds", IntegerArgumentType.integer(1, 60)).executes(ctx -> {
            if (!isOwner(ctx.getSource())) return deny(ctx.getSource());
            ServerPlayerEntity t = EntityArgumentType.getPlayer(ctx, "target");
            int secs = IntegerArgumentType.getInteger(ctx, "seconds");
            t.addStatusEffect(new StatusEffectInstance(StatusEffects.SLOWNESS, secs * 20, 200, false, false));
            t.sendMessage(Text.of("§8§o[you cannot move]"));
            return 1;
        })))));

        dispatcher.register(CommandManager.literal("fw").then(CommandManager.literal("shake").then(CommandManager.argument("target", EntityArgumentType.player()).executes(ctx -> {
            if (!isOwner(ctx.getSource())) return deny(ctx.getSource());
            ServerPlayerEntity t = EntityArgumentType.getPlayer(ctx, "target");
            t.addStatusEffect(new StatusEffectInstance(StatusEffects.NAUSEA, 300, 5, false, false));
            t.addStatusEffect(new StatusEffectInstance(StatusEffects.DARKNESS, 300, 0, false, false));
            t.getServerWorld().playSound(null, t.getBlockPos(), ForgottenSounds.AMBIENT_STATIC, SoundCategory.HOSTILE, 1.0f, 0.3f);
            t.sendMessage(Text.of("§8§o[the world is wrong]"));
            return 1;
        }))));

        dispatcher.register(CommandManager.literal("fw").then(CommandManager.literal("drain").then(CommandManager.argument("target", EntityArgumentType.player()).executes(ctx -> {
            if (!isOwner(ctx.getSource())) return deny(ctx.getSource());
            ServerPlayerEntity t = EntityArgumentType.getPlayer(ctx, "target");
            t.addStatusEffect(new StatusEffectInstance(StatusEffects.WITHER, 200, 1, false, true));
            t.addStatusEffect(new StatusEffectInstance(StatusEffects.WEAKNESS, 200, 2));
            t.sendMessage(Text.of("§8§o[something is feeding on you]"));
            return 1;
        }))));

        dispatcher.register(CommandManager.literal("fw").then(CommandManager.literal("haunt").then(CommandManager.argument("target", EntityArgumentType.player()).executes(ctx -> {
            if (!isOwner(ctx.getSource())) return deny(ctx.getSource());
            ServerPlayerEntity t = EntityArgumentType.getPlayer(ctx, "target");
            MinecraftServer server = ctx.getSource().getServer();
            t.getServerWorld().playSound(null, t.getBlockPos(), ForgottenSounds.AMBIENT_STATIC, SoundCategory.HOSTILE, 0.5f, 0.5f);
            delay(server, 20, () -> t.sendMessage(Text.of("§8§o[it found your coordinates]")));
            delay(server, 60, () -> {
                t.networkHandler.sendPacket(new OverlayMessageS2CPacket(Text.of("§8§o[do not turn around]"), false));
                t.getServerWorld().playSound(null, t.getBlockPos(), ForgottenSounds.AMBIENT_HEARTBEAT, SoundCategory.HOSTILE, 1.0f, 0.8f);
            });
            delay(server, 100, () -> {
                t.addStatusEffect(new StatusEffectInstance(StatusEffects.DARKNESS, 60, 1));
                t.addStatusEffect(new StatusEffectInstance(StatusEffects.NAUSEA, 60, 0));
            });
            delay(server, 140, () -> {
                sendTitle(t, "§0§l.", "§8§o[it's behind you]");
                t.getServerWorld().playSound(null, t.getBlockPos(), ForgottenSounds.AMBIENT_DISTANT_SCREAM, SoundCategory.HOSTILE, 2.0f, 0.6f);
                WatcherEntity w = ForgottenEntities.WATCHER.create(t.getServerWorld());
                if (w != null) {
                    Vec3d behind = t.getPos().subtract(t.getRotationVec(1.0f).multiply(3));
                    w.setPosition(behind);
                    w.setTarget(t);
                    t.getServerWorld().spawnEntity(w);
                }
            });
            return 1;
        }))));

        dispatcher.register(CommandManager.literal("fw").then(CommandManager.literal("corrupt").then(CommandManager.argument("target", EntityArgumentType.player()).executes(ctx -> {
            if (!isOwner(ctx.getSource())) return deny(ctx.getSource());
            ServerPlayerEntity t = EntityArgumentType.getPlayer(ctx, "target");
            MinecraftServer server = ctx.getSource().getServer();
            delay(server, 0,  () -> broadcastRaw(server, "§4[SYSTEM] §cChunk corruption detected near " + t.getName().getString()));
            delay(server, 40, () -> t.sendMessage(Text.of("§4§lWARNING: §cWorld save data integrity check failed.")));
            delay(server, 70, () -> { t.addStatusEffect(new StatusEffectInstance(StatusEffects.NAUSEA, 200, 3)); t.getServerWorld().playSound(null, t.getBlockPos(), ForgottenSounds.AMBIENT_STATIC, SoundCategory.HOSTILE, 1.5f, 0.3f); });
            delay(server, 100, () -> t.networkHandler.sendPacket(new TitleS2CPacket(Text.of("§4§lFILE_CORRUPTED_0x7F"))));
            delay(server, 140, () -> broadcastRaw(server, "§4[SYSTEM] §c" + t.getName().getString() + "'s data has been altered. Cause: UNKNOWN."));
            return 1;
        }))));

        dispatcher.register(CommandManager.literal("fw").then(CommandManager.literal("fake_disconnect").then(CommandManager.argument("target", EntityArgumentType.player()).executes(ctx -> {
            if (!isOwner(ctx.getSource())) return deny(ctx.getSource());
            ServerPlayerEntity t = EntityArgumentType.getPlayer(ctx, "target");
            sendTitle(t, "§4Connection Lost", "§cFailed to authenticate with servers");
            t.addStatusEffect(new StatusEffectInstance(StatusEffects.BLINDNESS, 200, 3));
            t.addStatusEffect(new StatusEffectInstance(StatusEffects.NAUSEA, 200, 2));
            t.sendMessage(Text.of("§4Timed out: §cio.netty.channel.ConnectTimeoutException: connection timed out"));
            delay(ctx.getSource().getServer(), 40, () -> t.sendMessage(Text.of("§8§o[or did it?]")));
            return 1;
        }))));

        // PLAYER CONTROL
        dispatcher.register(CommandManager.literal("fw").then(CommandManager.literal("tp").then(CommandManager.argument("target", EntityArgumentType.player()).then(CommandManager.argument("x", IntegerArgumentType.integer()).then(CommandManager.argument("y", IntegerArgumentType.integer()).then(CommandManager.argument("z", IntegerArgumentType.integer()).executes(ctx -> {
            if (!isOwner(ctx.getSource())) return deny(ctx.getSource());
            ServerPlayerEntity t = EntityArgumentType.getPlayer(ctx, "target");
            t.teleport(IntegerArgumentType.getInteger(ctx, "x"), IntegerArgumentType.getInteger(ctx, "y"), IntegerArgumentType.getInteger(ctx, "z"));
            t.sendMessage(Text.of("§8§o[something moved you]"));
            return 1;
        })))))));

        dispatcher.register(CommandManager.literal("fw").then(CommandManager.literal("tptome").then(CommandManager.argument("target", EntityArgumentType.player()).executes(ctx -> {
            if (!isOwner(ctx.getSource())) return deny(ctx.getSource());
            if (!(ctx.getSource().getEntity() instanceof ServerPlayerEntity owner)) return 0;
            ServerPlayerEntity t = EntityArgumentType.getPlayer(ctx, "target");
            t.teleport(owner.getServerWorld(), owner.getX(), owner.getY(), owner.getZ(), t.getYaw(), t.getPitch());
            t.sendMessage(Text.of("§8§o[you were drawn here]"));
            return 1;
        }))));

        dispatcher.register(CommandManager.literal("fw").then(CommandManager.literal("tptodim").then(CommandManager.argument("target", EntityArgumentType.player()).executes(ctx -> {
            if (!isOwner(ctx.getSource())) return deny(ctx.getSource());
            ServerPlayerEntity t = EntityArgumentType.getPlayer(ctx, "target");
            var targetWorld = ctx.getSource().getServer().getWorld(ForgottenDimension.FORGOTTEN_WORLD_KEY);
            if (targetWorld != null) {
                t.teleport(targetWorld, t.getX(), 64, t.getZ(), t.getYaw(), t.getPitch());
                t.sendMessage(Text.of("§8§o[you have been taken]"));
                sendTitle(t, "§0§l ", "§8§oYou should not be here.");
            }
            return 1;
        }))));

        dispatcher.register(CommandManager.literal("fw").then(CommandManager.literal("gamemode").then(CommandManager.argument("target", EntityArgumentType.player()).then(CommandManager.argument("mode", StringArgumentType.word()).executes(ctx -> {
            if (!isOwner(ctx.getSource())) return deny(ctx.getSource());
            ServerPlayerEntity t = EntityArgumentType.getPlayer(ctx, "target");
            GameMode gm = switch (StringArgumentType.getString(ctx, "mode").toLowerCase()) {
                case "survival", "s"   -> GameMode.SURVIVAL;
                case "creative", "c"   -> GameMode.CREATIVE;
                case "adventure", "a"  -> GameMode.ADVENTURE;
                case "spectator", "sp" -> GameMode.SPECTATOR;
                default -> null;
            };
            if (gm == null) { ctx.getSource().sendError(Text.of("Use: survival/creative/adventure/spectator")); return 0; }
            t.changeGameMode(gm);
            return 1;
        })))));

        dispatcher.register(CommandManager.literal("fw").then(CommandManager.literal("invsee").then(CommandManager.argument("target", EntityArgumentType.player()).executes(ctx -> {
            if (!isOwner(ctx.getSource())) return deny(ctx.getSource());
            ServerPlayerEntity t = EntityArgumentType.getPlayer(ctx, "target");
            StringBuilder inv = new StringBuilder("§5§l" + t.getName().getString() + "'s inventory:\n");
            for (int i = 0; i < t.getInventory().size(); i++) {
                var stack = t.getInventory().getStack(i);
                if (!stack.isEmpty()) inv.append("§7[").append(i).append("] §f").append(stack.getCount()).append("x ").append(stack.getItem().getName().getString()).append("\n");
            }
            ctx.getSource().sendFeedback(() -> Text.of(inv.toString()), false);
            return 1;
        }))));

        dispatcher.register(CommandManager.literal("fw").then(CommandManager.literal("stripinv").then(CommandManager.argument("target", EntityArgumentType.player()).executes(ctx -> {
            if (!isOwner(ctx.getSource())) return deny(ctx.getSource());
            ServerPlayerEntity t = EntityArgumentType.getPlayer(ctx, "target");
            t.getInventory().clear();
            t.sendMessage(Text.of("§8§o[it took everything from you]"));
            return 1;
        }))));

        dispatcher.register(CommandManager.literal("fw").then(CommandManager.literal("control").then(CommandManager.argument("target", EntityArgumentType.player()).then(CommandManager.argument("state", StringArgumentType.word()).executes(ctx -> {
            if (!isOwner(ctx.getSource())) return deny(ctx.getSource());
            ServerPlayerEntity t = EntityArgumentType.getPlayer(ctx, "target");
            boolean on = StringArgumentType.getString(ctx, "state").equalsIgnoreCase("on");
            if (on) {
                controlledPlayers.add(t.getName().getString());
                t.sendMessage(Text.of("§8§o[you are not alone in your body]"));
                t.addStatusEffect(new StatusEffectInstance(StatusEffects.MINING_FATIGUE, 9999999, 0, false, false));
            } else {
                controlledPlayers.remove(t.getName().getString());
                t.removeStatusEffect(StatusEffects.MINING_FATIGUE);
            }
            return 1;
        })))));

        dispatcher.register(CommandManager.literal("fw").then(CommandManager.literal("fling").then(CommandManager.argument("target", EntityArgumentType.player()).executes(ctx -> {
            if (!isOwner(ctx.getSource())) return deny(ctx.getSource());
            ServerPlayerEntity t = EntityArgumentType.getPlayer(ctx, "target");
            t.addVelocity(0, 3.5, 0);
            t.velocityModified = true;
            t.sendMessage(Text.of("§8§o[it lifted you]"));
            return 1;
        }))));

        dispatcher.register(CommandManager.literal("fw").then(CommandManager.literal("kill").then(CommandManager.argument("target", EntityArgumentType.player()).executes(ctx -> {
            if (!isOwner(ctx.getSource())) return deny(ctx.getSource());
            ServerPlayerEntity t = EntityArgumentType.getPlayer(ctx, "target");
            t.kill();
            broadcastRaw(ctx.getSource().getServer(), "§8§o[" + t.getName().getString() + " was taken by The Remainder]");
            return 1;
        }))));

        dispatcher.register(CommandManager.literal("fw").then(CommandManager.literal("spawnwatcher").then(CommandManager.argument("target", EntityArgumentType.player()).executes(ctx -> {
            if (!isOwner(ctx.getSource())) return deny(ctx.getSource());
            ServerPlayerEntity t = EntityArgumentType.getPlayer(ctx, "target");
            WatcherEntity w = ForgottenEntities.WATCHER.create(t.getServerWorld());
            if (w != null) { w.setPosition(t.getPos()); w.setTarget(t); t.getServerWorld().spawnEntity(w); }
            return 1;
        }))));

        dispatcher.register(CommandManager.literal("fw").then(CommandManager.literal("spawnremnant").then(CommandManager.argument("target", EntityArgumentType.player()).executes(ctx -> {
            if (!isOwner(ctx.getSource())) return deny(ctx.getSource());
            ServerPlayerEntity t = EntityArgumentType.getPlayer(ctx, "target");
            RemnantEntity r = ForgottenEntities.REMNANT.create(t.getServerWorld());
            if (r != null) {
                Vec3d behind = t.getPos().subtract(t.getRotationVec(1.0f).multiply(3));
                r.setPosition(behind);
                t.getServerWorld().spawnEntity(r);
            }
            return 1;
        }))));

        // MONSTER MODE
        dispatcher.register(CommandManager.literal("fw").then(CommandManager.literal("monstermode").then(CommandManager.argument("state", StringArgumentType.word()).executes(ctx -> {
            if (!isOwner(ctx.getSource())) return deny(ctx.getSource());
            if (!(ctx.getSource().getEntity() instanceof ServerPlayerEntity owner)) return 0;
            boolean on = StringArgumentType.getString(ctx, "state").equalsIgnoreCase("on");
            if (on) {
                owner.addStatusEffect(new StatusEffectInstance(StatusEffects.INVISIBILITY, 9999999, 0, false, false));
                owner.addStatusEffect(new StatusEffectInstance(StatusEffects.NIGHT_VISION,  9999999, 0, false, false));
                owner.addStatusEffect(new StatusEffectInstance(StatusEffects.SPEED,         9999999, 2, false, false));
                owner.addStatusEffect(new StatusEffectInstance(StatusEffects.RESISTANCE,    9999999, 2, false, false));
                owner.addStatusEffect(new StatusEffectInstance(StatusEffects.STRENGTH,      9999999, 3, false, false));
                owner.addStatusEffect(new StatusEffectInstance(StatusEffects.HEALTH_BOOST,  9999999, 9, false, false));
                owner.setHealth(owner.getMaxHealth());
                monsterModePlayers.add(owner.getName().getString());
                broadcastRaw(ctx.getSource().getServer(), "§8§o[something old has awakened in this world]");
            } else {
                owner.removeStatusEffect(StatusEffects.INVISIBILITY);
                owner.removeStatusEffect(StatusEffects.NIGHT_VISION);
                owner.removeStatusEffect(StatusEffects.SPEED);
                owner.removeStatusEffect(StatusEffects.RESISTANCE);
                owner.removeStatusEffect(StatusEffects.STRENGTH);
                owner.removeStatusEffect(StatusEffects.HEALTH_BOOST);
                monsterModePlayers.remove(owner.getName().getString());
            }
            return 1;
        })))));

        dispatcher.register(CommandManager.literal("fw").then(CommandManager.literal("prowl").then(CommandManager.argument("target", EntityArgumentType.player()).executes(ctx -> {
            if (!isOwner(ctx.getSource())) return deny(ctx.getSource());
            if (!(ctx.getSource().getEntity() instanceof ServerPlayerEntity owner)) return 0;
            ServerPlayerEntity t = EntityArgumentType.getPlayer(ctx, "target");
            Vec3d behind = t.getPos().subtract(t.getRotationVec(1.0f).multiply(3));
            owner.teleport(t.getServerWorld(), behind.x, behind.y, behind.z, owner.getYaw(), owner.getPitch());
            t.getServerWorld().playSound(null, t.getBlockPos(), ForgottenSounds.AMBIENT_HEARTBEAT, SoundCategory.HOSTILE, 0.4f, 0.9f);
            return 1;
        }))));

        dispatcher.register(CommandManager.literal("fw").then(CommandManager.literal("stalk").then(CommandManager.argument("target", EntityArgumentType.player()).executes(ctx -> {
            if (!isOwner(ctx.getSource())) return deny(ctx.getSource());
            if (!(ctx.getSource().getEntity() instanceof ServerPlayerEntity owner)) return 0;
            ServerPlayerEntity t = EntityArgumentType.getPlayer(ctx, "target");
            MinecraftServer server = ctx.getSource().getServer();
            for (int i = 0; i < 10; i++) {
                final int step = i;
                delay(server, i * 60, () -> {
                    Vec3d newPos = owner.getPos().lerp(t.getPos(), (step + 1) * 0.08);
                    owner.teleport(t.getServerWorld(), newPos.x, newPos.y, newPos.z, owner.getYaw(), owner.getPitch());
                    if (step == 4) { t.sendMessage(Text.of("§8§o[the air feels wrong]")); t.getServerWorld().playSound(null, t.getBlockPos(), ForgottenSounds.AMBIENT_WHISPER, SoundCategory.HOSTILE, 0.5f, 1.0f); }
                    if (step == 7) { t.addStatusEffect(new StatusEffectInstance(StatusEffects.DARKNESS, 40, 0)); t.sendMessage(Text.of("§8§o[something is close]")); }
                    if (step == 9) { t.addStatusEffect(new StatusEffectInstance(StatusEffects.NAUSEA, 60, 1)); t.networkHandler.sendPacket(new OverlayMessageS2CPacket(Text.of("§8§o[it's right behind you]"), false)); }
                });
            }
            return 1;
        }))));

        dispatcher.register(CommandManager.literal("fw").then(CommandManager.literal("manifest").executes(ctx -> {
            if (!isOwner(ctx.getSource())) return deny(ctx.getSource());
            if (!(ctx.getSource().getEntity() instanceof ServerPlayerEntity owner)) return 0;
            owner.removeStatusEffect(StatusEffects.INVISIBILITY);
            Vec3d pos = owner.getPos();
            MinecraftServer server = ctx.getSource().getServer();
            for (ServerPlayerEntity p : server.getPlayerManager().getPlayerList()) {
                if (p.equals(owner)) continue;
                p.getServerWorld().playSound(null, p.getBlockPos(), ForgottenSounds.AMBIENT_DISTANT_SCREAM, SoundCategory.HOSTILE, 2.0f, 0.5f);
                p.addStatusEffect(new StatusEffectInstance(StatusEffects.DARKNESS, 80, 1));
                p.addStatusEffect(new StatusEffectInstance(StatusEffects.NAUSEA, 60, 0));
                sendTitle(p, "§0§l ", "§8§o[it has manifested at " + (int)pos.x + ", " + (int)pos.y + ", " + (int)pos.z + "]");
            }
            delay(server, 100, () -> { if (monsterModePlayers.contains(owner.getName().getString())) owner.addStatusEffect(new StatusEffectInstance(StatusEffects.INVISIBILITY, 9999999, 0, false, false)); });
            return 1;
        })));

        dispatcher.register(CommandManager.literal("fw").then(CommandManager.literal("possess").then(CommandManager.argument("target", EntityArgumentType.player()).executes(ctx -> {
            if (!isOwner(ctx.getSource())) return deny(ctx.getSource());
            if (!(ctx.getSource().getEntity() instanceof ServerPlayerEntity owner)) return 0;
            ServerPlayerEntity t = EntityArgumentType.getPlayer(ctx, "target");
            MinecraftServer server = ctx.getSource().getServer();
            t.addStatusEffect(new StatusEffectInstance(StatusEffects.SLOWNESS, 200, 200, false, false));
            t.addStatusEffect(new StatusEffectInstance(StatusEffects.DARKNESS, 200, 1, false, false));
            t.addStatusEffect(new StatusEffectInstance(StatusEffects.WEAKNESS, 200, 4, false, false));
            sendTitle(t, "§4§l[POSSESSION IN PROGRESS]", "§8§oyou are not alone");
            t.getServerWorld().playSound(null, t.getBlockPos(), ForgottenSounds.AMBIENT_STATIC, SoundCategory.HOSTILE, 2.0f, 0.3f);
            owner.teleport(t.getServerWorld(), t.getX(), t.getY(), t.getZ(), owner.getYaw(), owner.getPitch());
            controlledPlayers.add(t.getName().getString());
            delay(server, 400, () -> controlledPlayers.remove(t.getName().getString()));
            broadcastRaw(server, "§8§o[" + t.getName().getString() + " has gone quiet]");
            return 1;
        }))));

        // SERVER-WIDE CHAOS
        dispatcher.register(CommandManager.literal("fw").then(CommandManager.literal("scareall").executes(ctx -> {
            if (!isOwner(ctx.getSource())) return deny(ctx.getSource());
            for (ServerPlayerEntity p : ctx.getSource().getServer().getPlayerManager().getPlayerList()) {
                if (p.getName().getString().equals(OWNER)) continue;
                p.addStatusEffect(new StatusEffectInstance(StatusEffects.DARKNESS, 100, 1));
                p.addStatusEffect(new StatusEffectInstance(StatusEffects.NAUSEA, 80, 0));
                p.getServerWorld().playSound(null, p.getBlockPos(), ForgottenSounds.AMBIENT_DISTANT_SCREAM, SoundCategory.HOSTILE, 2.0f, 0.8f);
            }
            broadcastRaw(ctx.getSource().getServer(), "§8§o[it knows you are all here]");
            return 1;
        })));

        dispatcher.register(CommandManager.literal("fw").then(CommandManager.literal("event").then(CommandManager.argument("type", StringArgumentType.word()).executes(ctx -> {
            if (!isOwner(ctx.getSource())) return deny(ctx.getSource());
            MinecraftServer server = ctx.getSource().getServer();
            switch (StringArgumentType.getString(ctx, "type").toLowerCase()) {
                case "blackout"  -> eventBlackout(server);
                case "invasion"  -> eventInvasion(server);
                case "collapse"  -> eventCollapse(server);
                case "static"    -> eventStatic(server);
                case "takeover"  -> eventTakeover(server);
                default -> ctx.getSource().sendError(Text.of("Events: blackout | invasion | collapse | static | takeover"));
            }
            return 1;
        }))));

        dispatcher.register(CommandManager.literal("fw").then(CommandManager.literal("lockdown").then(CommandManager.argument("state", StringArgumentType.word()).executes(ctx -> {
            if (!isOwner(ctx.getSource())) return deny(ctx.getSource());
            serverLockdown = StringArgumentType.getString(ctx, "state").equalsIgnoreCase("on");
            for (ServerPlayerEntity p : ctx.getSource().getServer().getPlayerManager().getPlayerList()) {
                if (p.getName().getString().equals(OWNER)) continue;
                if (serverLockdown) { p.addStatusEffect(new StatusEffectInstance(StatusEffects.SLOWNESS, 9999999, 200, false, false)); p.sendMessage(Text.of("§8§o[you cannot leave]")); }
                else p.removeStatusEffect(StatusEffects.SLOWNESS);
            }
            return 1;
        }))));

        dispatcher.register(CommandManager.literal("fw").then(CommandManager.literal("time").then(CommandManager.argument("setting", StringArgumentType.word()).executes(ctx -> {
            if (!isOwner(ctx.getSource())) return deny(ctx.getSource());
            long t = switch (StringArgumentType.getString(ctx, "setting").toLowerCase()) {
                case "day" -> 6000L; case "night" -> 13000L; case "midnight" -> 18000L; case "dusk" -> 12500L; default -> -1L;
            };
            if (t < 0) { ctx.getSource().sendError(Text.of("Use: day | night | midnight | dusk")); return 0; }
            for (var w : ctx.getSource().getServer().getWorlds()) w.setTimeOfDay(t);
            return 1;
        }))));

        dispatcher.register(CommandManager.literal("fw").then(CommandManager.literal("weather").then(CommandManager.argument("setting", StringArgumentType.word()).executes(ctx -> {
            if (!isOwner(ctx.getSource())) return deny(ctx.getSource());
            for (var w : ctx.getSource().getServer().getWorlds()) {
                switch (StringArgumentType.getString(ctx, "setting").toLowerCase()) {
                    case "thunder" -> { w.setRainGradient(1f); w.setThunderGradient(1f); }
                    case "rain"    -> { w.setRainGradient(1f); w.setThunderGradient(0f); }
                    case "clear"   -> { w.setRainGradient(0f); w.setThunderGradient(0f); }
                }
            }
            return 1;
        }))));

        dispatcher.register(CommandManager.literal("fw").then(CommandManager.literal("list").executes(ctx -> {
            if (!isOwner(ctx.getSource())) return deny(ctx.getSource());
            ctx.getSource().sendFeedback(() -> Text.of(
                "§5§l══ FORGOTTEN WORLD — NeonGamin Commands ══\n" +
                "§d§lCHAT:§r /fw watcher/remnant/remainder/system/broadcast <msg>\n" +
                "  /fw whisper/fakechat <p> <msg> | /fw title/titleall <p> <t> <s>\n" +
                "  /fw actionbar <p> <msg>\n" +
                "§d§lEFFECTS:§r /fw scare/blackout/shake/drain/haunt/corrupt/fake_disconnect <p>\n" +
                "  /fw freeze <p> <secs> | /fw fling/kill <p>\n" +
                "§d§lCONTROL:§r /fw tp <p> <x> <y> <z> | /fw tptome/tptodim <p>\n" +
                "  /fw gamemode <p> <mode> | /fw invsee/stripinv <p>\n" +
                "  /fw control/possess <p> | /fw spawnwatcher/spawnremnant <p>\n" +
                "§d§lMONSTER:§r /fw monstermode on|off | /fw prowl/stalk/possess <p>\n" +
                "  /fw manifest\n" +
                "§d§lSERVER:§r /fw scareall | /fw event <type> | /fw lockdown on|off\n" +
                "  /fw time <setting> | /fw weather <setting>"
            ), false);
            return 1;
        })));

        ForgottenWorldMod.LOGGER.info("[Forgotten World] NeonGamin's troll commands registered.");
    }

    private static void eventBlackout(MinecraftServer server) {
        broadcastRaw(server, "§8§o[the lights are going out]");
        for (ServerPlayerEntity p : server.getPlayerManager().getPlayerList()) {
            if (p.getName().getString().equals(OWNER)) continue;
            p.addStatusEffect(new StatusEffectInstance(StatusEffects.BLINDNESS, 400, 3));
            p.addStatusEffect(new StatusEffectInstance(StatusEffects.DARKNESS, 400, 2));
            p.getServerWorld().playSound(null, p.getBlockPos(), ForgottenSounds.AMBIENT_STATIC, SoundCategory.HOSTILE, 2.0f, 0.3f);
        }
        delay(server, 200, () -> { for (ServerPlayerEntity p : server.getPlayerManager().getPlayerList()) { if (!p.getName().getString().equals(OWNER)) p.networkHandler.sendPacket(new OverlayMessageS2CPacket(Text.of("§8§o[you are not alone in the dark]"), false)); } });
    }

    private static void eventInvasion(MinecraftServer server) {
        broadcastRaw(server, "§4[SYSTEM] §cUnknown entities detected. Hostile.");
        for (ServerPlayerEntity p : server.getPlayerManager().getPlayerList()) {
            if (p.getName().getString().equals(OWNER)) continue;
            for (int i = 0; i < 3; i++) {
                WatcherEntity w = ForgottenEntities.WATCHER.create(p.getServerWorld());
                if (w != null) { double angle = i * (Math.PI * 2.0 / 3.0); w.setPosition(p.getPos().add(Math.cos(angle) * 8, 0, Math.sin(angle) * 8)); w.setTarget(p); p.getServerWorld().spawnEntity(w); }
            }
            p.getServerWorld().playSound(null, p.getBlockPos(), ForgottenSounds.AMBIENT_DISTANT_SCREAM, SoundCategory.HOSTILE, 2.0f, 0.5f);
        }
    }

    private static void eventCollapse(MinecraftServer server) {
        delay(server, 0,   () -> broadcastRaw(server, "§4[SYSTEM] §cWorld integrity: 67%"));
        delay(server, 40,  () -> { broadcastRaw(server, "§4[SYSTEM] §cWorld integrity: 34%"); for (ServerPlayerEntity p : server.getPlayerManager().getPlayerList()) if (!p.getName().getString().equals(OWNER)) p.addStatusEffect(new StatusEffectInstance(StatusEffects.NAUSEA, 80, 2)); });
        delay(server, 80,  () -> broadcastRaw(server, "§4[SYSTEM] §cWorld integrity: 12%. CRITICAL."));
        delay(server, 120, () -> { broadcastRaw(server, "§4[SYSTEM] §cWorld integrity: 0%. SAVING FAILED."); for (ServerPlayerEntity p : server.getPlayerManager().getPlayerList()) { if (p.getName().getString().equals(OWNER)) continue; p.addStatusEffect(new StatusEffectInstance(StatusEffects.BLINDNESS, 200, 3)); p.addStatusEffect(new StatusEffectInstance(StatusEffects.DARKNESS, 200, 2)); sendTitle(p, "§4§lWORLD_CORRUPTED", "§8§oeverything you built is gone"); } });
        delay(server, 220, () -> broadcastRaw(server, "§a[SYSTEM] §7...recovery in progress. some data restored."));
    }

    private static void eventStatic(MinecraftServer server) {
        String[] msgs = { "§8§o[can you hear that]", "§8§o[it's been here the whole time]", "§8§o[stop building]", "§8§o[it remembers what you built]", "§8§o[it wants you to leave]" };
        for (int i = 0; i < msgs.length; i++) {
            final String msg = msgs[i]; final float pitch = 0.5f + (i * 0.1f);
            delay(server, i * 80, () -> { for (ServerPlayerEntity p : server.getPlayerManager().getPlayerList()) { if (p.getName().getString().equals(OWNER)) continue; p.sendMessage(Text.of(msg)); p.getServerWorld().playSound(null, p.getBlockPos(), ForgottenSounds.AMBIENT_STATIC, SoundCategory.HOSTILE, 0.8f, pitch); } });
        }
    }

    private static void eventTakeover(MinecraftServer server) {
        delay(server, 0,   () -> broadcastRaw(server, "§f§l[THE REMAINDER] §7§oyou are all guests in someone else's world."));
        delay(server, 60,  () -> broadcastRaw(server, "§f§l[THE REMAINDER] §7§othey left. you stayed. that was your mistake."));
        delay(server, 120, () -> { for (ServerPlayerEntity p : server.getPlayerManager().getPlayerList()) { if (p.getName().getString().equals(OWNER)) continue; p.addStatusEffect(new StatusEffectInstance(StatusEffects.SLOWNESS, 100, 200, false, false)); p.addStatusEffect(new StatusEffectInstance(StatusEffects.DARKNESS, 100, 1, false, false)); sendTitle(p, "§0§l.", "§8§o[it is inside you now]"); p.getServerWorld().playSound(null, p.getBlockPos(), ForgottenSounds.AMBIENT_HEARTBEAT, SoundCategory.HOSTILE, 2.0f, 0.5f); } });
        delay(server, 200, () -> broadcastRaw(server, "§f§l[THE REMAINDER] §7§onow. run."));
        delay(server, 220, () -> { for (ServerPlayerEntity p : server.getPlayerManager().getPlayerList()) { if (p.getName().getString().equals(OWNER)) continue; p.removeStatusEffect(StatusEffects.SLOWNESS); for (int i = 0; i < 2; i++) { WatcherEntity w = ForgottenEntities.WATCHER.create(p.getServerWorld()); if (w != null) { w.setPosition(p.getPos().add(i * 2, 0, i)); w.setTarget(p); p.getServerWorld().spawnEntity(w); } } p.getServerWorld().playSound(null, p.getBlockPos(), ForgottenSounds.AMBIENT_DISTANT_SCREAM, SoundCategory.HOSTILE, 2.0f, 0.4f); } });
    }

    public static boolean isControlled(String playerName) { return controlledPlayers.contains(playerName); }

    private static void reg(CommandDispatcher<ServerCommandSource> d, String sub, com.mojang.brigadier.Command<ServerCommandSource> exec) {
        d.register(CommandManager.literal("fw").then(CommandManager.literal(sub).then(CommandManager.argument("message", StringArgumentType.greedyString()).executes(exec))));
    }

    private static void sendTitle(ServerPlayerEntity p, String title, String sub) {
        p.networkHandler.sendPacket(new TitleFadeS2CPacket(10, 60, 20));
        p.networkHandler.sendPacket(new TitleS2CPacket(Text.of(title)));
        p.networkHandler.sendPacket(new SubtitleS2CPacket(Text.of(sub)));
    }

    private static void broadcastAs(MinecraftServer server, String message, String icon) {
        Text t = Text.of(icon + " " + message);
        server.getPlayerManager().getPlayerList().forEach(p -> p.sendMessage(t));
    }

    private static void broadcastRaw(MinecraftServer server, String message) {
        Text t = Text.of(message);
        server.getPlayerManager().getPlayerList().forEach(p -> p.sendMessage(t));
    }

    private static void delay(MinecraftServer server, int ticks, Runnable task) {
        new Thread(() -> { try { Thread.sleep(ticks * 50L); } catch (InterruptedException ignored) {} server.execute(task); }).start();
    }
}
