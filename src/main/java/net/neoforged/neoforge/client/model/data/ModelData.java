package net.neoforged.neoforge.client.model.data;

/**
 * TODO: MC 1.21.5 Migration - Stub class
 * ModelData was removed in NeoForge 21.5 as part of the model rendering refactor.
 * This stub provides minimal compatibility. Functionality may need to be reimplemented using vanilla rendering.
 *
 * See NeoForge migration docs for 1.21.4+
 */
public final class ModelData {
    public static final ModelData EMPTY = new ModelData();

    private ModelData() {
    }

    // Stub methods for compatibility
    public static ModelData empty() {
        return EMPTY;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        public Builder with(ModelProperty<?> prop, Object value) {
            // TODO: Implement if needed
            return this;
        }

        public ModelData build() {
            return EMPTY;
        }
    }
}
