package com.simibubi.create.api.schematic.requirement;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;

// TODO: MC 1.21.5 - Interface stub for ISpecialBlockItemRequirement
// This interface was likely renamed or removed - needs proper implementation
public interface ISpecialBlockItemRequirement {

    ItemStack getRequiredItem(BlockState state);

}
