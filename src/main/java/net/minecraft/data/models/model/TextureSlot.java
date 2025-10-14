package net.minecraft.data.models.model;

// TODO: MC 1.21.5 Migration stub
// This class was relocated/changed in MC 1.21.5
// Temporary stub for compilation - needs proper implementation

public class TextureSlot {
    public static final TextureSlot LAYER0 = new TextureSlot("layer0");
    public static final TextureSlot LAYER1 = new TextureSlot("layer1");
    public static final TextureSlot LAYER2 = new TextureSlot("layer2");

    private final String name;

    public TextureSlot(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
