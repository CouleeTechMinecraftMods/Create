package com.simibubi.create.foundation.utility;

import net.minecraft.core.Registry;

import java.util.HashMap;
import java.util.Map;

// TODO: MC 1.21.5 Migration stub
// This class needs proper implementation
// Temporary stub for compilation - needs proper implementation

public class AttachedRegistry<K, V> {
    private final Registry<K> registry;
    private final Map<K, V> map = new HashMap<>();

    public AttachedRegistry(Registry<K> registry) {
        this.registry = registry;
    }

    public void put(K key, V value) {
        map.put(key, value);
    }

    public V get(K key) {
        return map.get(key);
    }
}
