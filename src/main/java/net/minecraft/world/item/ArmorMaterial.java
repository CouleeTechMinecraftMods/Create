package net.minecraft.world.item;

import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.item.crafting.Ingredient;

import java.util.Map;
import java.util.List;
import java.util.function.Supplier;

// TODO: MC 1.21.5 Migration stub
// This class was refactored in MC 1.21.5 armor system
// Temporary stub for compilation - needs proper implementation

public class ArmorMaterial {
    private final Map<ArmorItem.Type, Integer> defense;
    private final int enchantmentValue;
    private final Holder<SoundEvent> equipSound;
    private final Supplier<Ingredient> repairIngredient;
    private final List<Layer> layers;
    private final float toughness;
    private final float knockbackResistance;

    public ArmorMaterial(
            Map<ArmorItem.Type, Integer> defense,
            int enchantmentValue,
            Holder<SoundEvent> equipSound,
            Supplier<Ingredient> repairIngredient,
            List<Layer> layers,
            float toughness,
            float knockbackResistance
    ) {
        this.defense = defense;
        this.enchantmentValue = enchantmentValue;
        this.equipSound = equipSound;
        this.repairIngredient = repairIngredient;
        this.layers = layers;
        this.toughness = toughness;
        this.knockbackResistance = knockbackResistance;
    }

    public int getDefense(ArmorItem.Type type) {
        return defense.getOrDefault(type, 0);
    }

    public int enchantmentValue() {
        return enchantmentValue;
    }

    public Holder<SoundEvent> equipSound() {
        return equipSound;
    }

    public Ingredient repairIngredient() {
        return repairIngredient.get();
    }

    public List<Layer> layers() {
        return layers;
    }

    public float toughness() {
        return toughness;
    }

    public float knockbackResistance() {
        return knockbackResistance;
    }

    public static class Layer {
        private final ResourceLocation texture;
        private final String suffix;
        private final boolean dyeable;

        public Layer(ResourceLocation texture) {
            this(texture, "", false);
        }

        public Layer(ResourceLocation texture, String suffix, boolean dyeable) {
            this.texture = texture;
            this.suffix = suffix;
            this.dyeable = dyeable;
        }

        public ResourceLocation texture() {
            return texture;
        }

        public String suffix() {
            return suffix;
        }

        public boolean dyeable() {
            return dyeable;
        }
    }
}
