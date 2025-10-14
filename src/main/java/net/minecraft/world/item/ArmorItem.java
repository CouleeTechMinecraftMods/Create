package net.minecraft.world.item;

import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorType;

/**
 * TODO: MC 1.21.5 Migration - Stub class
 * ArmorItem was removed in MC 1.21 and replaced with a component-based equipment system.
 * This stub provides backward compatibility for mods that still reference ArmorItem.
 *
 * The proper migration would be to refactor armor to use the new equipment system.
 * See: https://docs.neoforged.net/primer/docs/1.21/
 */
public class ArmorItem extends Item {
    private final ArmorType type;
    private final Holder<ArmorMaterial> material;

    public ArmorItem(Holder<ArmorMaterial> material, ArmorType type, Properties properties) {
        super(properties);
        this.material = material;
        this.type = type;
    }

    public ArmorType getType() {
        return type;
    }

    public Holder<ArmorMaterial> getMaterial() {
        return material;
    }

    /**
     * @deprecated Use ArmorType directly
     */
    @Deprecated
    public static class Type {
        public static final ArmorType HELMET = ArmorType.HELMET;
        public static final ArmorType CHESTPLATE = ArmorType.CHESTPLATE;
        public static final ArmorType LEGGINGS = ArmorType.LEGGINGS;
        public static final ArmorType BOOTS = ArmorType.BOOTS;
    }
}
