package net.minecraft.world.item;

import net.minecraft.core.Holder;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.EquipmentSlot;

// TODO: MC 1.21.5 Migration Stub
// This interface needs proper implementation
public interface Equipable {
    EquipmentSlot getEquipmentSlot();

    Holder<SoundEvent> getEquipSound();

    default boolean swapWithEquipmentSlot(net.minecraft.world.item.Item item) {
        return false;
    }
}
