
package com.jax.funaethermod.world;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.saveddata.SavedData;

public class SpaceOceanStructureSavedData extends SavedData {

    private static final String DATA_NAME =
            "funaethermod_space_ocean_structures";

    private final List<StructureEntry> structures =
            new ArrayList<>();

    public SpaceOceanStructureSavedData() {
    }

    public static SpaceOceanStructureSavedData load(CompoundTag tag) {

        SpaceOceanStructureSavedData data =
                new SpaceOceanStructureSavedData();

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

                data.structures.add(
                        new StructureEntry(name, position)
                );
            }
        }

        return data;
    }

    @Override
    public CompoundTag save(CompoundTag tag) {

        tag.putInt("StructureCount", structures.size());

        for (int i = 0; i < structures.size(); i++) {

            StructureEntry entry = structures.get(i);

            CompoundTag structure = new CompoundTag();

            structure.putString("Name", entry.name);
            structure.putInt("X", entry.position.getX());
            structure.putInt("Y", entry.position.getY());
            structure.putInt("Z", entry.position.getZ());

            tag.put("Structure_" + i, structure);
        }

        return tag;
    }

    public static SpaceOceanStructureSavedData get(ServerLevel level) {

        return level.getDataStorage().computeIfAbsent(
                SpaceOceanStructureSavedData::load,
                SpaceOceanStructureSavedData::new,
                DATA_NAME
        );
    }

    public int getGeneratedCount(String structureName) {

        int count = 0;

        for (StructureEntry entry : structures) {
            if (entry.name.equals(structureName)) {
                count++;
            }
        }

        return count;
    }

    public void setGenerated(String structureName, BlockPos position) {

        structures.add(
                new StructureEntry(
                        structureName,
                        position.immutable()
                )
        );

        setDirty();
    }

    public List<StructureEntry> getStructures() {
        return Collections.unmodifiableList(structures);
    }

    public static class StructureEntry {

        public final String name;
        public final BlockPos position;

        public StructureEntry(String name, BlockPos position) {
            this.name = name;
            this.position = position;
        }
    }
}
