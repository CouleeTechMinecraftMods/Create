package net.neoforged.neoforge.client.model.generators;

/**
 * TODO: MC 1.21.5 Migration - Stub class
 * NeoForge removed model generators in 21.4/21.5 in favor of vanilla data generation.
 * This stub provides minimal API compatibility for Registrate.
 *
 * See: https://neoforged.net/news/2024-retrospection/
 */
public class ConfiguredModel {
    private final ModelFile model;
    private final int rotationX;
    private final int rotationY;
    private final boolean uvLock;
    private final int weight;

    private ConfiguredModel(ModelFile model, int rotationX, int rotationY, boolean uvLock, int weight) {
        this.model = model;
        this.rotationX = rotationX;
        this.rotationY = rotationY;
        this.uvLock = uvLock;
        this.weight = weight;
    }

    public ModelFile getModel() {
        return model;
    }

    public int getRotationX() {
        return rotationX;
    }

    public int getRotationY() {
        return rotationY;
    }

    public boolean isUvLock() {
        return uvLock;
    }

    public int getWeight() {
        return weight;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private ModelFile model;
        private int rotationX = 0;
        private int rotationY = 0;
        private boolean uvLock = false;
        private int weight = 1;

        public Builder modelFile(ModelFile model) {
            this.model = model;
            return this;
        }

        public Builder rotationX(int rotationX) {
            this.rotationX = rotationX;
            return this;
        }

        public Builder rotationY(int rotationY) {
            this.rotationY = rotationY;
            return this;
        }

        public Builder uvLock(boolean uvLock) {
            this.uvLock = uvLock;
            return this;
        }

        public Builder weight(int weight) {
            this.weight = weight;
            return this;
        }

        public ConfiguredModel[] build() {
            return new ConfiguredModel[]{new ConfiguredModel(model, rotationX, rotationY, uvLock, weight)};
        }

        public ConfiguredModel[] buildLast() {
            return build();
        }
    }
}
