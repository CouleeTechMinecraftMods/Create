package net.minecraft.client.renderer;

import net.minecraft.client.renderer.blockentity.BlockEntityRenderDispatcher;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;

// TODO: MC 1.21.5 - Stub class for BlockEntityWithoutLevelRenderer
// This needs to be replaced with actual implementation from Minecraft
public abstract class BlockEntityWithoutLevelRenderer {

    public BlockEntityWithoutLevelRenderer(BlockEntityRenderDispatcher dispatcher, net.minecraft.client.model.geom.EntityModelSet modelSet) {
        // Stub constructor
    }

    public void renderByItem(ItemStack stack, ItemDisplayContext displayContext, PoseStack poseStack,
                            MultiBufferSource buffer, int combinedLight, int combinedOverlay) {
        // Stub method
    }
}
