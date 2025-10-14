package net.minecraft.client.resources.model;

import net.minecraft.resources.ResourceLocation;

// TODO: MC 1.21.5 Migration Stub
// This class needs proper implementation
// Note: ResourceLocation is final in 1.21.5, so we implement this differently
public class ModelResourceLocation {
    private final ResourceLocation location;
    private final String variant;

    public ModelResourceLocation(String namespace, String path) {
        this(namespace, path, "");
    }

    public ModelResourceLocation(String namespace, String path, String variant) {
        this.location = ResourceLocation.fromNamespaceAndPath(namespace, path);
        this.variant = variant;
    }

    public ModelResourceLocation(ResourceLocation resourceLocation) {
        this(resourceLocation, "");
    }

    public ModelResourceLocation(ResourceLocation resourceLocation, String variant) {
        this.location = resourceLocation;
        this.variant = variant;
    }

    public ResourceLocation id() {
        return location;
    }

    public String variant() {
        return variant;
    }

    @Override
    public String toString() {
        return location.toString() + (variant.isEmpty() ? "" : "#" + variant);
    }
}
