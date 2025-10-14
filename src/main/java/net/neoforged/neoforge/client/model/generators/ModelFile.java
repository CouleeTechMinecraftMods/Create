package net.neoforged.neoforge.client.model.generators;

import net.minecraft.resources.ResourceLocation;

/**
 * TODO: MC 1.21.5 Migration - Stub class
 * NeoForge removed model generators in 21.4/21.5 in favor of vanilla data generation.
 * This stub provides minimal API compatibility for Registrate.
 *
 * See: https://neoforged.net/news/2024-retrospection/
 */
public abstract class ModelFile {
    protected final ResourceLocation location;

    protected ModelFile(ResourceLocation location) {
        this.location = location;
    }

    public ResourceLocation getLocation() {
        return location;
    }

    public String toString() {
        return location.toString();
    }

    public static class ExistingModelFile extends ModelFile {
        public ExistingModelFile(ResourceLocation location) {
            super(location);
        }
    }

    public static class UncheckedModelFile extends ModelFile {
        public UncheckedModelFile(ResourceLocation location) {
            super(location);
        }

        public UncheckedModelFile(String location) {
            this(ResourceLocation.parse(location));
        }
    }
}
