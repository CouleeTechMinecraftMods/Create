package com.simibubi.create.infrastructure.command;

import com.mojang.brigadier.arguments.FloatArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;

// TODO MC 1.21.5: Components removed from Catnip
// import net.createmod.catnip.lang.Components;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;

public class DebugValueCommand {

	public static float value = 0;

	public static ArgumentBuilder<CommandSourceStack, ?> register() {
		return Commands.literal("debugValue")
			.requires(cs -> cs.hasPermission(4))
			.then(Commands.argument("value", FloatArgumentType.floatArg())
					.executes((ctx) -> {
						value = FloatArgumentType.getFloat(ctx, "value");
						ctx.getSource().sendSuccess(() -> Component.literal("Set value to: "+value), true);
						return 1;
					}));

	}
}
