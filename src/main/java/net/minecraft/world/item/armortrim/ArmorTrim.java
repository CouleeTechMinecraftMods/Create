package net.minecraft.world.item.armortrim;

// TODO: MC 1.21.5 Migration stub
// This class was relocated/changed in MC 1.21.5
// Temporary stub for compilation - needs proper implementation

import net.minecraft.core.Holder;

public class ArmorTrim {
    private final Holder<TrimMaterial> material;
    private final Holder<TrimPattern> pattern;

    public ArmorTrim(Holder<TrimMaterial> material, Holder<TrimPattern> pattern) {
        this.material = material;
        this.pattern = pattern;
    }

    public Holder<TrimMaterial> material() {
        return material;
    }

    public Holder<TrimPattern> pattern() {
        return pattern;
    }
}
