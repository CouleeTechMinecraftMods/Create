package net.minecraft.world.level.saveddata;

import net.minecraft.nbt.CompoundTag;

// TODO: MC 1.21.5 Migration stub
// This class was refactored in MC 1.21.5
// Temporary stub for compilation - needs proper implementation

public abstract class SavedData {
    public abstract CompoundTag save(CompoundTag tag);

    public static class Factory<T extends SavedData> {
        public Factory(Object loader, Object constructor) {
        }
    }
}
