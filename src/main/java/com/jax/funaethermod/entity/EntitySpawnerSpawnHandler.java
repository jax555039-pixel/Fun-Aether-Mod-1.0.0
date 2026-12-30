
package com.jax.funaethermod.entity;

import com.jax.funaethermod.FunAetherMod;
import com.jax.funaethermod.config.FunAetherConfig;
import com.jax.funaethermod.registry.ModEntities;
import com.jax.funaethermod.world.WorldModeData;
import com.jax.funaethermod.world.WorldModeSelection;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.levelgen.Heightmap;

import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Mod.EventBusSubscriber(
        modid = FunAetherMod.MODID,
        bus = Mod.EventBusSubscriber.Bus.FORGE
)
public class EntitySpawnerSpawnHandler {

    /*
     * =========================================================
     * DIMENSION TIMERS
     * =========================================================
     *
     * Each dimension gets its own timer.
     */

    private static final Map<Level, Integer> SPAWN_TIMERS =
            new HashMap<>();

    private static final Map<Level, Integer> NEXT_SPAWN_INTERVALS =
            new HashMap<>();

    /*
     * =========================================================
     * LEVEL TICK
     * =========================================================
     */

    @SubscribeEvent
    public static void onLevelTick(TickEvent.LevelTickEvent event) {

        // Only run once per tick.
        if (event.phase != TickEvent.Phase.END) {
            return;
        }

        // Never run this spawning system on the client.
        if (event.level.isClientSide()) {
            return;
        }

        // Convert the level into a ServerLevel.
        if (!(event.level instanceof ServerLevel level)) {
            return;
        }

        // Stop spawning when disabled in the config.
        if (!FunAetherConfig.ENTITY_SPAWNING_ENABLED.get()) {
            return;
        }

        /*
         * =====================================================
         * FIRST SPAWN DAY
         * =====================================================
         */

        // Use the Overworld's day for all dimensions.
        long day = level.getServer()
                .overworld()
                .getDayTime() / 24000L;

        // Convert zero-based day count to Minecraft's day number.
        long minecraftDay = day + 1L;

        if (minecraftDay < FunAetherConfig.FIRST_SPAWN_DAY.get()) {
            SPAWN_TIMERS.put(level, 0);
            NEXT_SPAWN_INTERVALS.remove(level);
            return;
        }

        /*
         * =====================================================
         * GET THIS DIMENSION'S TIMER
         * =====================================================
         */

        int spawnTimer = SPAWN_TIMERS.getOrDefault(level, 0);

        int nextSpawnInterval = NEXT_SPAWN_INTERVALS.computeIfAbsent(
                level,
                ignored -> getRandomSpawnInterval()
        );

        spawnTimer++;

        // Debug message once every second.
        if (spawnTimer % 20 == 0) {
            System.out.println(
                    "EntitySpawnerSpawnHandler fired in dimension: "
                            + level.dimension().location()
                            + " | Timer: "
                            + spawnTimer
                            + "/"
                            + nextSpawnInterval
            );
        }

        SPAWN_TIMERS.put(level, spawnTimer);

        /*
         * =====================================================
         * WAIT FOR SPAWN TIMER
         * =====================================================
         */

        if (spawnTimer < nextSpawnInterval) {
            return;
        }

        System.out.println(
                "EntitySpawner timer reached "
                        + nextSpawnInterval
                        + " ticks in dimension: "
                        + level.dimension().location()
        );

        // Reset this dimension's timer.
        SPAWN_TIMERS.put(level, 0);

        // Select the next interval using the current config.
        NEXT_SPAWN_INTERVALS.put(
                level,
                getRandomSpawnInterval()
        );

        /*
         * =====================================================
         * SPAWN CHANCE
         * =====================================================
         */

        WorldModeSelection.Mode mode =
        WorldModeData.get(level.getServer()).getMode();

        double spawnChance = mode == WorldModeSelection.Mode.AGGRESSIVE
        ? Math.min(0.85, FunAetherConfig.ARG_SPAWN_CHANCE.get() + 0.15)
        : FunAetherConfig.ARG_SPAWN_CHANCE.get();

        if (level.random.nextDouble() >= spawnChance) {
            System.out.println(
                    "EntitySpawner spawn chance failed in dimension: "
                            + level.dimension().location()
            );
            return;
        }

        /*
         * =====================================================
         * FIND PLAYERS IN THIS DIMENSION
         * =====================================================
         */

        List<ServerPlayer> players = level.getServer()
                .getPlayerList()
                .getPlayers()
                .stream()
                .filter(player -> player.serverLevel() == level)
                .toList();

        if (players.isEmpty()) {
            System.out.println(
                    "EntitySpawner could not spawn in "
                            + level.dimension().location()
                            + " because there are no players in this dimension."
            );
            return;
        }

        // Pick a random player in this dimension.
        ServerPlayer player = players.get(
                level.random.nextInt(players.size())
        );

        System.out.println(
                "EntitySpawner attempting to spawn near "
                        + player.getName().getString()
                        + " in dimension: "
                        + level.dimension().location()
        );

        spawnEntitySpawner(level, player);
    }

    /*
     * =========================================================
     * RANDOM SPAWN INTERVAL
     * =========================================================
     */

    private static int getRandomSpawnInterval() {

        int min = FunAetherConfig.MIN_SPAWN_INTERVAL.get();
        int max = FunAetherConfig.MAX_SPAWN_INTERVAL.get();

        // Keep the interval valid if the values are reversed.
        if (max < min) {
            max = min;
        }

        // Random interval, inclusive of both endpoints.
        return min + (int) (
                Math.random() * ((long) max - min + 1L)
        );
    }

    /*
     * =========================================================
     * SPAWN ENTITY SPAWNER
     * =========================================================
     */

    private static void spawnEntitySpawner(
            ServerLevel level,
            ServerPlayer player
    ) {

        BlockPos spawnPos = findSpawnPosition(level, player);

        if (spawnPos == null) {
            System.out.println(
                    "EntitySpawner could not find a valid spawn position in dimension: "
                            + level.dimension().location()
            );
            return;
        }

        EntityType<?> type = ModEntities.ENTITY_SPAWNER.get();

        Entity entity = type.create(level);

        if (entity == null) {
            System.out.println(
                    "EntitySpawner type.create() returned null in dimension: "
                            + level.dimension().location()
            );
            return;
        }

        entity.moveTo(
                spawnPos.getX() + 0.5D,
                spawnPos.getY(),
                spawnPos.getZ() + 0.5D,
                level.random.nextFloat() * 360.0F,
                0.0F
        );

        level.addFreshEntity(entity);

        System.out.println(
                "EntitySpawner spawned at "
                        + spawnPos.getX()
                        + ", "
                        + spawnPos.getY()
                        + ", "
                        + spawnPos.getZ()
                        + " in dimension: "
                        + level.dimension().location()
        );
    }

    /*
     * =========================================================
     * FIND SPAWN POSITION
     * =========================================================
     */

    private static BlockPos findSpawnPosition(
            ServerLevel level,
            ServerPlayer player
    ) {

        // Read configurable spawn distances.
        int minDistance = FunAetherConfig.MIN_SPAWN_DISTANCE.get();
        int maxDistance = FunAetherConfig.MAX_SPAWN_DISTANCE.get();

        if (maxDistance < minDistance) {
            maxDistance = minDistance;
        }

        // Try up to 20 random locations.
        for (int attempt = 0; attempt < 20; attempt++) {

            // Pick a random distance, inclusive of both endpoints.
            int distance = minDistance + level.random.nextInt(
                    maxDistance - minDistance + 1
            );

            // Pick a random direction.
            double angle = level.random.nextDouble() * Math.PI * 2.0D;

            int offsetX = (int) Math.round(Math.cos(angle) * distance);
            int offsetZ = (int) Math.round(Math.sin(angle) * distance);

            BlockPos playerPos = player.blockPosition();

            BlockPos position = playerPos.offset(
                    offsetX,
                    0,
                    offsetZ
            );

            // Find the highest ground position.
            int y = level.getHeight(
                    Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                    position.getX(),
                    position.getZ()
            );

            BlockPos groundPos = new BlockPos(
                    position.getX(),
                    y - 1,
                    position.getZ()
            );

            BlockPos spawnPos = groundPos.above();

            // Make sure the position is inside the world.
            if (!level.isInWorldBounds(spawnPos)) {
                continue;
            }

            // Make sure there is solid ground.
            if (!level.getBlockState(groundPos).isSolid()) {
                continue;
            }

            // Make sure the spawn position is empty.
            if (!level.getBlockState(spawnPos).isAir()) {
                continue;
            }

            // Make sure the entity has room above it.
            if (!level.getBlockState(spawnPos.above()).isAir()) {
                continue;
            }

            return spawnPos;
        }

        // All attempts failed.
        return null;
    }
}
