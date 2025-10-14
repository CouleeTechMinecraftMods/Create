package net.neoforged.neoforge.client.model.generators;

import net.minecraft.resources.ResourceLocation;

/**
 * TODO: MC 1.21.5 Migration - Stub class
 * NeoForge removed model generators in 21.4/21.5 in favor of vanilla data generation.
 * This stub provides minimal API compatibility. Actual functionality is provided by Registrate.
 *
 * See: https://neoforged.net/news/2024-retrospection/
 */
public abstract class BlockModelProvider {

    public ModelFile.ExistingModelFile getExistingFile(ResourceLocation path) {
        return new ModelFile.ExistingModelFile(path);
    }

    // Stub methods - actual implementation provided by Registrate or should be overridden
    public abstract ModelFile withExistingParent(String name, ResourceLocation parent);
    public abstract ModelFile withExistingParent(String name, String parent);
    public abstract ModelFile cubeAll(String name, ResourceLocation texture);
    public abstract ModelFile cube(String name, ResourceLocation down, ResourceLocation up, ResourceLocation north, ResourceLocation south, ResourceLocation east, ResourceLocation west);
    public abstract ModelFile singleTexture(String name, ResourceLocation parent, ResourceLocation texture);
    public abstract ModelFile singleTexture(String name, ResourceLocation parent, String textureKey, ResourceLocation texture);
}
