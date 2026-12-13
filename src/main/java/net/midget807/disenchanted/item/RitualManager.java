package net.midget807.disenchanted.item;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.level.storage.LevelResource;

public class RitualManager {
    public static final long RITUAL_TICKS = 20*60*15;   // 5 seconds for testing, 20L * 60 * 20 for 20 minutes

    private record Ritual(String id, String dimension, BlockPos pos, long endTick) {
    }

    private record Claim(String player, String time) {
    }

    private static final DateTimeFormatter TIME_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss z");

    private static final Map<String, Claim> CLAIMED = new HashMap<>();
    private static final List<Ritual> ACTIVE = new ArrayList<>();
    private static final Map<BlockPos, UUID> TIMER_STANDS = new HashMap<>();


    public static boolean isClaimed(String id) {
        return CLAIMED.containsKey(id);
    }

    public static void start(ServerLevel level, BlockPos pos, ShardType type, String playerName) {
        String safeName = playerName.replace("|", "");   // "|" is the file's separator
        CLAIMED.put(type.id(), new Claim(safeName, ZonedDateTime.now().format(TIME_FORMAT)));

        ACTIVE.add(new Ritual(type.id(), level.dimension().toString(), pos.immutable(),
                level.getGameTime() + RITUAL_TICKS));
        save(level.getServer());
    }

    public static void tick(MinecraftServer server) {
        boolean changed = false;
        Iterator<Ritual> it = ACTIVE.iterator();

        while (it.hasNext()) {
            Ritual ritual = it.next();
            ShardType type = ShardType.byId(ritual.id());
            ServerLevel level = findLevel(server, ritual.dimension());

            if (type == null) {
                it.remove();
                changed = true;
                continue;
            }
            if (level == null || !level.hasChunkAt(ritual.pos())) {
                continue;
            }

            long now = level.getGameTime();
            double x = ritual.pos().getX() + 0.5;
            double y = ritual.pos().getY() + 1.2;
            double z = ritual.pos().getZ() + 0.5;

            if (now % 4 == 0) {
                level.sendParticles(type.particle(), x, y, z, 4, 0.3, 0.6, 0.3, 0.02);
            }
            if (now % 10 == 0) {
                level.sendParticles(ParticleTypes.ENCHANT, x, y + 1.0, z, 25, 1.0, 0.8, 1.0, 0.05);
            }

            if (now % 20 == 0) {
                updateTimerText(level, ritual.pos(), ritual.endTick() - now);
            }

            if (now >= ritual.endTick()) {
                complete(server, level, ritual, type);
                it.remove();
                changed = true;
            }
        }

        if (changed) {
            save(server);
        }
    }

    private static void updateTimerText(ServerLevel level, BlockPos pos, long remainingTicks) {
        long seconds = Math.max(0, remainingTicks / 20);
        Component text = Component.literal(String.format("%d:%02d", seconds / 60, seconds % 60))
                .withColor(0xFFAA00);

        ArmorStand stand = null;

        UUID id = TIMER_STANDS.get(pos);
        if (id != null && level.getEntity(id) instanceof ArmorStand existing) {
            stand = existing;
        }

        if (stand == null) {
            stand = new ArmorStand(EntityTypes.ARMOR_STAND, level);
            stand.setInvisible(true);
            stand.setNoGravity(true);
            stand.setCustomNameVisible(true);
            stand.setPos(pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5);
            level.addFreshEntity(stand);

            TIMER_STANDS.put(pos, stand.getUUID());
            save(level.getServer());
        }

        stand.setCustomName(text);
    }

    private static void removeTimerText(ServerLevel level, BlockPos pos) {
        UUID id = TIMER_STANDS.remove(pos);
        if (id != null) {
            Entity stand = level.getEntity(id);
            if (stand != null) {
                stand.discard();
            }
        }
    }

    private static void complete(MinecraftServer server, ServerLevel level, Ritual ritual, ShardType type) {
        removeTimerText(level, ritual.pos());

        type.finish(level, ritual.pos());

        Component message = Component.literal(type.completeMessage());
        for (ServerPlayer p : server.getPlayerList().getPlayers()) {
            p.sendSystemMessage(message);
        }
    }

    private static Path file(MinecraftServer server) {
        return server.getWorldPath(LevelResource.ROOT).resolve("disenchanted_rituals.txt");
    }

    private static ServerLevel findLevel(MinecraftServer server, String dimension) {
        for (ServerLevel level : server.getAllLevels()) {
            if (level.dimension().toString().equals(dimension)) {
                return level;
            }
        }
        return null;
    }

    private static void save(MinecraftServer server) {
        List<String> lines = new ArrayList<>();
        for (Map.Entry<String, Claim> e : CLAIMED.entrySet()) {
            lines.add("claimed|" + e.getKey() + "|" + e.getValue().player() + "|" + e.getValue().time());
        }
        for (Ritual r : ACTIVE) {
            lines.add("active|" + r.id() + "|" + r.dimension() + "|"
                    + r.pos().getX() + "|" + r.pos().getY() + "|" + r.pos().getZ() + "|" + r.endTick());
        }
        for (Map.Entry<BlockPos, UUID> e : TIMER_STANDS.entrySet()) {
            BlockPos p = e.getKey();
            lines.add("stand|" + p.getX() + "|" + p.getY() + "|" + p.getZ() + "|" + e.getValue());
        }
        try {
            Files.write(file(server), lines);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void load(MinecraftServer server) {
        CLAIMED.clear();
        ACTIVE.clear();
        TIMER_STANDS.clear();

        Path path = file(server);
        if (!Files.exists(path)) {
            return;
        }
        try {
            for (String line : Files.readAllLines(path)) {
                String[] p = line.split("\\|");
                if (p[0].equals("claimed") && p.length >= 2) {
                    String player = p.length >= 3 ? p[2] : "unknown";
                    String time = p.length >= 4 ? p[3] : "unknown";
                    CLAIMED.put(p[1], new Claim(player, time));
                } else if (p[0].equals("active") && p.length >= 7) {
                    ACTIVE.add(new Ritual(p[1], p[2],
                            new BlockPos(Integer.parseInt(p[3]), Integer.parseInt(p[4]), Integer.parseInt(p[5])),
                            Long.parseLong(p[6])));
                } else if (p[0].equals("stand") && p.length >= 5) {
                    TIMER_STANDS.put(
                            new BlockPos(Integer.parseInt(p[1]), Integer.parseInt(p[2]), Integer.parseInt(p[3])),
                            UUID.fromString(p[4]));
                }
            }
        } catch (IOException | IllegalArgumentException e) {
            e.printStackTrace();
        }
    }
}