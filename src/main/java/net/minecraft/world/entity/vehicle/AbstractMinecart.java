package net.minecraft.world.entity.vehicle;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

// TODO: MC 1.21.5 Migration Stub
// This class needs proper implementation
public abstract class AbstractMinecart extends Entity {

    protected AbstractMinecart(EntityType<?> type, Level level) {
        super(type, level);
    }

    public static AbstractMinecart createMinecart(ServerLevel level, double x, double y, double z,
                                                   Type type, ItemStack itemstack, @Nullable Entity entity) {
        return null; // TODO: implement
    }

    public Type getMinecartType() {
        return Type.RIDEABLE;
    }

    public enum Type {
        RIDEABLE,
        CHEST,
        FURNACE,
        TNT,
        SPAWNER,
        HOPPER,
        COMMAND_BLOCK
    }
}
