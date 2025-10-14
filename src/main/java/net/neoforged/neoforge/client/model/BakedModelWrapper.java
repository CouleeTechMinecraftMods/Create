package net.neoforged.neoforge.client.model;

import net.minecraft.client.resources.model.BakedModel;

// TODO: MC 1.21.5 - Stub class for BakedModelWrapper
// This needs to be replaced with actual implementation from NeoForge
public abstract class BakedModelWrapper<T extends BakedModel> implements BakedModel {

    protected final T originalModel;

    public BakedModelWrapper(T originalModel) {
        this.originalModel = originalModel;
    }

    public T getOriginalModel() {
        return originalModel;
    }
}
