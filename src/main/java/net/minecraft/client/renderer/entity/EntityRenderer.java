package net.minecraft.client.renderer.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;

// TODO: MC 1.21.5 - Stub class for EntityRenderer
// This needs to be replaced with actual implementation from Minecraft
// In MC 1.21.5, EntityRenderer may have changed its type signature
public abstract class EntityRenderer<T extends Entity> {

    protected float shadowRadius;

    public EntityRenderer(EntityRendererProvider.Context context) {
        // Stub constructor
    }

    public void render(T entity, float entityYaw, float partialTicks, PoseStack matrixStack,
                      MultiBufferSource buffer, int packedLight) {
        // Stub method
    }

    public abstract ResourceLocation getTextureLocation(T entity);
}
