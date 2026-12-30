
package com.jax.funaethermod.world;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.saveddata.SavedData;

public class PurgatoryStructureSavedData extends SavedData {

    private static final String DATA_NAME =
            "funaethermod_purgatory_structures";

    private final Map<String, BlockPos> positions =
            new HashMap<>();

    public PurgatoryStructureSavedData() {
    }

    public static PurgatoryStructureSavedData load(CompoundTag tag) {

        PurgatoryStructureSavedData data =
                new PurgatoryStructureSavedData();

        int count = tag.getInt("StructureCount");

        for (int i = 0; i < count; i++) {

            CompoundTag structure =
                    tag.getCompound("Structure_" + i);

            String name = structure.getString("Name");

            if (!name.isEmpty()) {

                BlockPos position = new BlockPos(
                        structure.getInt("X"),
                        structure.getInt("Y"),
                        structure.getInt("Z")
                );

                data.positions.put(name, position);
            }
        }

        return data;
    }

    @Override
    public CompoundTag save(CompoundTag tag) {

        tag.putInt("StructureCount", positions.size());

        int index = 0;

        for (Map.Entry<String, BlockPos> entry
                : positions.entrySet()) {

            CompoundTag structure = new CompoundTag();

            structure.putString("Name", entry.getKey());
            structure.putInt("X", entry.getValue().getX());
            structure.putInt("Y", entry.getValue().getY());
            structure.putInt("Z", entry.getValue().getZ());

            tag.put("Structure_" + index, structure);
            index++;
        }

        return tag;
    }

    public static PurgatoryStructureSavedData get(ServerLevel level) {

        return level.getDataStorage().computeIfAbsent(
                PurgatoryStructureSavedData::load,
                PurgatoryStructureSavedData::new,
                DATA_NAME
        );
    }

    public int getGeneratedCountInRegion(
            int regionX,
            int regionZ
    ) {

        int count = 0;

        for (BlockPos position : positions.values()) {

            int chunkX = Math.floorDiv(position.getX(), 16);
            int chunkZ = Math.floorDiv(position.getZ(), 16);

            int existingRegionX = Math.floorDiv(chunkX, 100);
            int existingRegionZ = Math.floorDiv(chunkZ, 100);

            if (existingRegionX == regionX
                    && existingRegionZ == regionZ) {
                count++;
            }
        }

        return count;
    }

    public void setGenerated(BlockPos position) {

        String name = "space_ocean_entrance_" + positions.size();

        positions.put(name, position.immutable());

        setDirty();
    }

    public Map<String, BlockPos> getPositions() {
        return Collections.unmodifiableMap(positions);
    }
}
