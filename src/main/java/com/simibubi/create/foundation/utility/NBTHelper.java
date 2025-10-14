package com.simibubi.create.foundation.utility;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtUtils;
import net.minecraft.nbt.Tag;

import java.util.Optional;
import java.util.UUID;

/**
 * Helper class for handling CompoundTag Optional API changes in MC 1.21.5
 *
 * In MC 1.21.5, CompoundTag methods now return Optional instead of primitives.
 * This helper provides convenient methods to unwrap Optionals with default values.
 */
public class NBTHelper {

	/**
	 * Gets a float value from the tag, or returns the default value if the key doesn't exist.
	 */
	public static float getFloat(CompoundTag tag, String key, float defaultValue) {
		return tag.getFloat(key).orElse(defaultValue);
	}

	/**
	 * Gets an int value from the tag, or returns the default value if the key doesn't exist.
	 */
	public static int getInt(CompoundTag tag, String key, int defaultValue) {
		return tag.getInt(key).orElse(defaultValue);
	}

	/**
	 * Gets a long value from the tag, or returns the default value if the key doesn't exist.
	 */
	public static long getLong(CompoundTag tag, String key, long defaultValue) {
		return tag.getLong(key).orElse(defaultValue);
	}

	/**
	 * Gets a double value from the tag, or returns the default value if the key doesn't exist.
	 */
	public static double getDouble(CompoundTag tag, String key, double defaultValue) {
		return tag.getDouble(key).orElse(defaultValue);
	}

	/**
	 * Gets a boolean value from the tag, or returns the default value if the key doesn't exist.
	 */
	public static boolean getBoolean(CompoundTag tag, String key, boolean defaultValue) {
		return tag.getBoolean(key).orElse(defaultValue);
	}

	/**
	 * Gets a string value from the tag, or returns the default value if the key doesn't exist.
	 */
	public static String getString(CompoundTag tag, String key, String defaultValue) {
		return tag.getString(key).orElse(defaultValue);
	}

	/**
	 * Gets a CompoundTag from the tag, or returns an empty CompoundTag if the key doesn't exist.
	 */
	public static CompoundTag getCompound(CompoundTag tag, String key) {
		return tag.getCompound(key).orElse(new CompoundTag());
	}

	/**
	 * Gets a CompoundTag from the tag as an Optional.
	 */
	public static Optional<CompoundTag> getCompoundOptional(CompoundTag tag, String key) {
		return tag.getCompound(key);
	}

	/**
	 * Wrapper for NbtUtils.writeBlockPos() to return a CompoundTag
	 * In MC 1.21.5, this method signature has changed.
	 */
	public static CompoundTag writeBlockPos(BlockPos pos) {
		return NbtUtils.writeBlockPos(pos);
	}

	/**
	 * Wrapper for creating a UUID tag from a UUID
	 * In MC 1.21.5, this method signature has changed.
	 */
	public static CompoundTag createUUID(UUID uuid) {
		CompoundTag tag = new CompoundTag();
		tag.putUUID(uuid);
		return tag;
	}

	/**
	 * Wrapper for loading a UUID from an NBT tag
	 * In MC 1.21.5, this method signature has changed.
	 */
	public static UUID loadUUID(Tag tag) {
		if (tag instanceof CompoundTag compoundTag) {
			return compoundTag.getUUID().orElse(null);
		}
		return null;
	}

	/**
	 * Gets an NBT tag from a CompoundTag
	 */
	public static Tag getINBT(CompoundTag tag, String key) {
		return tag.get(key).orElse(null);
	}

	/**
	 * Writes a BlockPos to a CompoundTag with the given key
	 * This is the old 2-parameter API that puts the result directly into the tag
	 */
	public static void writeBlockPos(CompoundTag tag, String key, BlockPos pos) {
		tag.put(key, NbtUtils.writeBlockPos(pos));
	}

	/**
	 * Reads a BlockPos from a CompoundTag with the given key
	 */
	public static BlockPos readBlockPos(CompoundTag tag, String key) {
		if (tag.contains(key)) {
			return NbtUtils.readBlockPos(tag.getCompound(key).orElse(new CompoundTag())).orElse(null);
		}
		return null;
	}

}
