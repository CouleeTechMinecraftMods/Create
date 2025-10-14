package net.minecraft.world.item.equipment;

// TODO: MC 1.21.5 Migration stub
// This class was introduced/changed in MC 1.21.5 armor system refactor
// Temporary stub for compilation - needs proper implementation

public enum ArmorType {
    HELMET,
    CHESTPLATE,
    LEGGINGS,
    BOOTS,
    BODY;

    public static ArmorType bySlot(int slot) {
        return values()[slot];
    }

    public int getSlot() {
        return ordinal();
    }
}
