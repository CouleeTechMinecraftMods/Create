package net.neoforged.neoforge.client.model.generators;

import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.client.model.generators.ModelFile;

// TODO: MC 1.21.5 - Stub class for ItemModelBuilder
// This needs to be replaced with actual implementation from NeoForge
public class ItemModelBuilder {

    public ItemModelBuilder parent(ModelFile parent) {
        return this;
    }

    public ItemModelBuilder texture(String key, ResourceLocation texture) {
        return this;
    }

    public OverrideBuilder override() {
        return new OverrideBuilder();
    }

    public static class OverrideBuilder {
        public OverrideBuilder predicate(ResourceLocation id, float value) {
            return this;
        }

        public OverrideBuilder predicate(ResourceLocation id, int value) {
            return this;
        }

        public OverrideBuilder model(ItemModelBuilder model) {
            return this;
        }

        public ItemModelBuilder end() {
            return null;
        }
    }
}
