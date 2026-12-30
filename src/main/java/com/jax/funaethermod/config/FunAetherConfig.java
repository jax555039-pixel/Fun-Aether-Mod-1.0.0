
package com.jax.funaethermod.config;

import net.minecraftforge.common.ForgeConfigSpec;

public class FunAetherConfig {

    private static final ForgeConfigSpec.Builder BUILDER =
            new ForgeConfigSpec.Builder();

    // General settings
    public static final ForgeConfigSpec.BooleanValue ENTITY_SPAWNING_ENABLED;
    public static final ForgeConfigSpec.IntValue FIRST_SPAWN_DAY;

    // Spawn timing (20 ticks = 1 second)
    public static final ForgeConfigSpec.IntValue MIN_SPAWN_INTERVAL;
    public static final ForgeConfigSpec.IntValue MAX_SPAWN_INTERVAL;

    // Spawn chance, from 0.0 (0%) to 1.0 (100%)
    public static final ForgeConfigSpec.DoubleValue ARG_SPAWN_CHANCE;
    public static final ForgeConfigSpec.DoubleValue AGGRESSIVE_SPAWN_CHANCE;

    // Individual entity spawn chances (ARG mode).
    public static final ForgeConfigSpec.DoubleValue POORBOY_CHANCE;
    public static final ForgeConfigSpec.DoubleValue REAL_OBSERVE_CHANCE;
    public static final ForgeConfigSpec.DoubleValue FAKE_CHANCE;
    public static final ForgeConfigSpec.DoubleValue FAKE_AGGRO_CHANCE;
    public static final ForgeConfigSpec.DoubleValue TRICK_CHANCE;
    public static final ForgeConfigSpec.DoubleValue GLUTTONY_CHANCE;
    public static final ForgeConfigSpec.DoubleValue HOLLOW_CHANCE;
    public static final ForgeConfigSpec.DoubleValue REAL_STALK_CHANCE;
    public static final ForgeConfigSpec.DoubleValue SPORE_CHANCE;
    public static final ForgeConfigSpec.DoubleValue CORRUPT_CHANCE;
    public static final ForgeConfigSpec.DoubleValue ANOMALY_221_CHANCE;
    public static final ForgeConfigSpec.DoubleValue ENTITY2020_CHANCE;
    public static final ForgeConfigSpec.DoubleValue ENTITY2020_ATTACK_CHANCE;

    // Spawn distance from players
    public static final ForgeConfigSpec.IntValue MIN_SPAWN_DISTANCE;
    public static final ForgeConfigSpec.IntValue MAX_SPAWN_DISTANCE;

    // File creation (for future implementation)
    public static final ForgeConfigSpec.BooleanValue TXT_FILE_CREATION_ENABLED;

    public static final ForgeConfigSpec SPEC;

    static {
        BUILDER.push("general");

        ENTITY_SPAWNING_ENABLED = BUILDER
                .comment("Enable or disable the entity spawner system.")
                .define("entity_spawning_enabled", true);

        FIRST_SPAWN_DAY = BUILDER
                .comment("The earliest Minecraft day when entity spawning can begin. Day 2 is 2.")
                .defineInRange("first_spawn_day", 2, 1, 1000000);

        BUILDER.pop();

        BUILDER.push("entity_spawning");

        MIN_SPAWN_INTERVAL = BUILDER
                .comment("Minimum time between spawn attempts, in ticks. 12000 ticks = 10 minutes.")
                .defineInRange("min_spawn_interval", 12000, 20, 720000);

        MAX_SPAWN_INTERVAL = BUILDER
                .comment("Maximum time between spawn attempts, in ticks. 54000 ticks = 45 minutes.")
                .defineInRange("max_spawn_interval", 54000, 20, 720000);

        ARG_SPAWN_CHANCE = BUILDER
                .comment("ARG Mode spawn chance. 0.30 = 30%.")
                .defineInRange("arg_spawn_chance", 0.30, 0.0, 1.0);

        AGGRESSIVE_SPAWN_CHANCE = BUILDER
                .comment("Aggressive Mode spawn chance. 0.70 = 70%.")
                .defineInRange("aggressive_spawn_chance", 0.70, 0.0, 1.0);

        POORBOY_CHANCE = BUILDER.comment("Poorboy spawn chance. 0.05 = 5%.")
        .defineInRange("poorboy_chance", 0.30, 0.0, 0.85);

        REAL_OBSERVE_CHANCE = BUILDER.comment("Real Observe spawn chance.")
        .defineInRange("real_observe_chance", 0.12, 0.0, 0.85);

        FAKE_CHANCE = BUILDER.comment("Fake spawn chance.")
        .defineInRange("fake_chance", 0.23, 0.0, 0.85);

        FAKE_AGGRO_CHANCE = BUILDER.comment("Fake Aggro spawn chance.")
        .defineInRange("fake_aggro_chance", 0.32, 0.0, 0.85);

        TRICK_CHANCE = BUILDER.comment("Trick spawn chance.")
        .defineInRange("trick_chance", 0.37, 0.0, 0.85);

        GLUTTONY_CHANCE = BUILDER.comment("Gluttony spawn chance.")
        .defineInRange("gluttony_chance", 0.25, 0.0, 0.85);

        HOLLOW_CHANCE = BUILDER.comment("Hollow spawn chance.")
        .defineInRange("hollow_chance", 0.16, 0.0, 0.85);

        REAL_STALK_CHANCE = BUILDER.comment("Real Stalk spawn chance.")
        .defineInRange("real_stalk_chance", 0.32, 0.0, 0.85);

        SPORE_CHANCE = BUILDER.comment("Spore spawn chance.")
        .defineInRange("spore_chance", 0.24, 0.0, 0.85);

        CORRUPT_CHANCE = BUILDER.comment("Corrupt spawn chance.")
        .defineInRange("corrupt_chance", 0.35, 0.0, 0.85);

        ANOMALY_221_CHANCE = BUILDER.comment("Anomaly 221 spawn chance.")
        .defineInRange("anomaly_221_chance", 0.30, 0.0, 0.85);

        ENTITY2020_CHANCE = BUILDER.comment("Entity 2020 spawn chance.")
        .defineInRange("entity2020_chance", 0.14, 0.0, 0.85);

        ENTITY2020_ATTACK_CHANCE = BUILDER.comment("Entity 2020 Attack spawn chance.")
        .defineInRange("entity2020_attack_chance", 0.09, 0.0, 0.85);

        MIN_SPAWN_DISTANCE = BUILDER
                .comment("Minimum distance from a player to spawn the entity spawner.")
                .defineInRange("min_spawn_distance", 16, 1, 256);

        MAX_SPAWN_DISTANCE = BUILDER
                .comment("Maximum distance from a player to spawn the entity spawner.")
                .defineInRange("max_spawn_distance", 32, 1, 256);

        BUILDER.pop();

        BUILDER.push("file_creation");

        TXT_FILE_CREATION_ENABLED = BUILDER
                .comment("Allow the future text-file creation feature. Currently unused.")
                .define("txt_file_creation_enabled", false);

        BUILDER.pop();

        SPEC = BUILDER.build();
    }
}
