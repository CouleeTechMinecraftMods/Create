package net.minecraft.world.item;

// TODO: MC 1.21.5 - Stub class for ElytraItem
// This needs to be replaced with actual implementation from Minecraft
public class ElytraItem extends Item {

    public ElytraItem(Properties properties) {
        super(properties);
    }

    // Stub method that was likely being called
    public static boolean isFlyEnabled(ItemStack stack) {
        return stack.getDamageValue() < stack.getMaxDamage() - 1;
    }
}
