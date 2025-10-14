package net.minecraft.client.renderer;

// TODO: MC 1.21.5 Migration stub
// This class was introduced/changed in MC 1.21.5 rendering refactor
// Temporary stub for compilation - needs proper implementation

public class ChunkRenderTypeSet {
    public static final ChunkRenderTypeSet EMPTY = new ChunkRenderTypeSet();

    public static ChunkRenderTypeSet of(RenderType... types) {
        return new ChunkRenderTypeSet();
    }

    public static ChunkRenderTypeSet none() {
        return EMPTY;
    }

    public static ChunkRenderTypeSet all() {
        return new ChunkRenderTypeSet();
    }
}
