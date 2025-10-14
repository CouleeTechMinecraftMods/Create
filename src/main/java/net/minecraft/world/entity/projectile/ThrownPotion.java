package net.minecraft.world.entity.projectile;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

// TODO: MC 1.21.5 Migration Stub
// This class needs proper implementation
public class ThrownPotion extends ThrowableItemProjectile {
    public ThrownPotion(EntityType<? extends ThrownPotion> type, Level level) {
        super(type, level);
    }

    public ThrownPotion(Level level, LivingEntity shooter) {
        // TODO: MC 1.21.5 - EntityType.POTION may have been renamed
        super((EntityType<? extends ThrownPotion>) null, shooter, level);
    }

    @Override
    protected Item getDefaultItem() {
        return Items.SPLASH_POTION;
    }
}
