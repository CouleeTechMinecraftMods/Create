package net.neoforged.neoforge.common.util;

// TODO: MC 1.21.5 Migration stub
// This class was introduced/changed in NeoForge for MC 1.21.5
// Temporary stub for compilation - needs proper implementation

public enum TriState {
    TRUE,
    FALSE,
    DEFAULT;

    public boolean get() {
        return this == TRUE;
    }

    public boolean getOrElse(boolean defaultValue) {
        return this == DEFAULT ? defaultValue : get();
    }

    public static TriState of(boolean value) {
        return value ? TRUE : FALSE;
    }
}
