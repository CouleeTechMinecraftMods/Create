package net.minecraft.core.component;

// TODO: MC 1.21.5 - Stub class for DataComponentInput
// This is part of the new data component system
public interface DataComponentInput {

    <T> T get(DataComponentType<T> componentType);

    default <T> T getOrDefault(DataComponentType<T> componentType, T defaultValue) {
        T value = get(componentType);
        return value != null ? value : defaultValue;
    }
}
