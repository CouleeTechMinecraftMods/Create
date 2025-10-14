package net.minecraft.data.models.model;

import net.minecraft.resources.ResourceLocation;

// TODO: MC 1.21.5 Migration stub
// This class was relocated/changed in MC 1.21.5
// Temporary stub for compilation - needs proper implementation

public class TextureMapping {
    public TextureMapping put(TextureSlot slot, ResourceLocation location) {
        return this;
    }

    public static TextureMapping layer0(ResourceLocation location) {
        return new TextureMapping();
    }
}
