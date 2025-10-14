package net.minecraft.world.item.crafting;

import net.minecraft.core.Holder;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.common.crafting.ICustomIngredient;

import java.util.Collection;
import java.util.Collections;

// TODO: MC 1.21.5 Migration stub
// This class was refactored in MC 1.21.5
// Temporary stub for compilation - needs proper implementation

public class Ingredient {
    public Value[] values;

    public static Ingredient of(Object... items) {
        return new Ingredient();
    }

    public boolean test(ItemStack stack) {
        return false;
    }

    public ICustomIngredient getCustomIngredient() {
        return null;
    }

    public interface Value {
        Collection<ItemStack> getItems();
    }

    public static class ItemValue implements Value {
        private final ItemStack item;

        public ItemValue(ItemStack stack) {
            this.item = stack;
        }

        @Override
        public Collection<ItemStack> getItems() {
            return Collections.singleton(item);
        }
    }

    public static class TagValue implements Value {
        private final TagKey<Item> tag;

        public TagValue(TagKey<Item> tag) {
            this.tag = tag;
        }

        public TagKey<Item> tag() {
            return tag;
        }

        @Override
        public Collection<ItemStack> getItems() {
            return Collections.emptyList();
        }
    }
}
