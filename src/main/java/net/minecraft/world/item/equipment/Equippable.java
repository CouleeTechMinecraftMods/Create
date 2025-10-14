package net.minecraft.world.item.equipment;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

// TODO: MC 1.21.5 - Stub interface for Equippable
// This needs to be replaced with actual implementation from Minecraft
public interface Equippable {

    EquipmentSlot getEquipmentSlot();

    default InteractionResultHolder<ItemStack> swapWithEquipmentSlot(Item item, Level level, Player player, InteractionHand hand) {
        // Stub implementation
        ItemStack itemStack = player.getItemInHand(hand);
        EquipmentSlot slot = getEquipmentSlot();
        ItemStack equipped = player.getItemBySlot(slot);

        if (equipped.isEmpty()) {
            player.setItemSlot(slot, itemStack.copy());
            itemStack.setCount(0);
            return InteractionResultHolder.sidedSuccess(itemStack, level.isClientSide());
        }

        return InteractionResultHolder.fail(itemStack);
    }
}
