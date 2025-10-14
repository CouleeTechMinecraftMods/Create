package net.minecraft.world.item.crafting;

import com.mojang.serialization.MapCodec;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;

// TODO: MC 1.21.5 Migration stub
// This class was introduced/changed in MC 1.21.5
// Temporary stub for compilation - needs proper implementation

public class SimpleCraftingRecipeSerializer<T extends CraftingRecipe> implements RecipeSerializer<T> {
    public SimpleCraftingRecipeSerializer(Object factory) {
    }

    @Override
    public MapCodec<T> codec() {
        return null;
    }

    @Override
    public StreamCodec<RegistryFriendlyByteBuf, T> streamCodec() {
        return null;
    }
}
