
package com.jax.funaethermod.world;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.saveddata.SavedData;

public class WorldModeData extends SavedData {

    private static final String DATA_NAME = "funaethermod_world_mode";
    private static final String MODE_KEY = "Mode";

    private WorldModeSelection.Mode mode;

    public WorldModeData() {
        this.mode = WorldModeSelection.consumePendingMode();
    }

    private WorldModeData(WorldModeSelection.Mode mode) {
        this.mode = mode;
    }

    public static WorldModeData load(CompoundTag tag) {
        WorldModeSelection.Mode loadedMode = WorldModeSelection.Mode.ARG;

        if (tag.contains(MODE_KEY)) {
            try {
                loadedMode = WorldModeSelection.Mode.valueOf(
                        tag.getString(MODE_KEY)
                );
            } catch (IllegalArgumentException ignored) {
                loadedMode = WorldModeSelection.Mode.ARG;
            }
        }

        return new WorldModeData(loadedMode);
    }

    public static WorldModeData get(MinecraftServer server) {
        return server.overworld()
                .getDataStorage()
                .computeIfAbsent(
                        WorldModeData::load,
                        WorldModeData::new,
                        DATA_NAME
                );
    }

    public WorldModeSelection.Mode getMode() {
        return mode;
    }

    @Override
    public CompoundTag save(CompoundTag tag) {
        tag.putString(MODE_KEY, mode.name());
        return tag;
    }
}
