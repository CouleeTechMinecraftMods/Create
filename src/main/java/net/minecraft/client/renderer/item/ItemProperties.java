package net.minecraft.client.renderer.item;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;

// TODO: MC 1.21.5 - Stub class for ItemProperties
// This needs to be replaced with actual implementation from Minecraft
public class ItemProperties {

    @FunctionalInterface
    public interface ItemPropertyFunction {
        float call(net.minecraft.world.item.ItemStack stack,
                   net.minecraft.world.level.Level level,
                   net.minecraft.world.entity.LivingEntity entity,
                   int seed);
    }

    public static void register(Item item, ResourceLocation id, ItemPropertyFunction function) {
        // TODO: MC 1.21.5 - Stub implementation
        // This would normally register item property overrides for models
    }
}
