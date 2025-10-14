package net.minecraft.world.item;

import net.minecraft.world.InteractionResult;

// TODO: This is a stub for MC 1.21.5 migration - find correct package/class
// ItemInteractionResult may have been relocated or renamed in MC 1.21.5
public enum ItemInteractionResult {
    SUCCESS(InteractionResult.SUCCESS),
    CONSUME(InteractionResult.CONSUME),
    CONSUME_PARTIAL(InteractionResult.CONSUME), // TODO: MC 1.21.5 - CONSUME_PARTIAL may not exist, using CONSUME
    PASS_TO_DEFAULT_BLOCK_INTERACTION(InteractionResult.PASS),
    SKIP_DEFAULT_BLOCK_INTERACTION(InteractionResult.FAIL),
    FAIL(InteractionResult.FAIL);

    private final InteractionResult result;

    ItemInteractionResult(InteractionResult result) {
        this.result = result;
    }

    public InteractionResult result() {
        return result;
    }

    public boolean consumesAction() {
        return this != PASS_TO_DEFAULT_BLOCK_INTERACTION && this != FAIL;
    }

    public static ItemInteractionResult success(boolean swingHand) {
        return swingHand ? SUCCESS : CONSUME;
    }

    public static ItemInteractionResult sidedSuccess(boolean isClientSide) {
        return isClientSide ? SUCCESS : CONSUME;
    }
}
