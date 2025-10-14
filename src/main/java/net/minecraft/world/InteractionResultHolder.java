package net.minecraft.world;

// TODO: This is a stub for MC 1.21.5 migration - verify API changes
// InteractionResultHolder may have changed significantly in MC 1.21.5
public class InteractionResultHolder<T> {
    private final InteractionResult result;
    private final T object;

    private InteractionResultHolder(InteractionResult result, T object) {
        this.result = result;
        this.object = object;
    }

    public static <T> InteractionResultHolder<T> success(T object) {
        return new InteractionResultHolder<>(InteractionResult.SUCCESS, object);
    }

    public static <T> InteractionResultHolder<T> consume(T object) {
        return new InteractionResultHolder<>(InteractionResult.CONSUME, object);
    }

    public static <T> InteractionResultHolder<T> pass(T object) {
        return new InteractionResultHolder<>(InteractionResult.PASS, object);
    }

    public static <T> InteractionResultHolder<T> fail(T object) {
        return new InteractionResultHolder<>(InteractionResult.FAIL, object);
    }

    public static <T> InteractionResultHolder<T> sidedSuccess(T object, boolean isClientSide) {
        return new InteractionResultHolder<>(isClientSide ? InteractionResult.SUCCESS : InteractionResult.CONSUME, object);
    }

    public InteractionResult getResult() {
        return this.result;
    }

    public T getObject() {
        return this.object;
    }
}
