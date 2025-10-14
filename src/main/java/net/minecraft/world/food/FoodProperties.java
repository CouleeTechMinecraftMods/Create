package net.minecraft.world.food;

import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;

// TODO: MC 1.21.5 Migration Stub
// This class needs proper implementation
public class FoodProperties {
    // Minimal stub - add methods as compilation errors require

    public static class PossibleEffect {
        private final MobEffectInstance effect;
        private final float probability;

        public PossibleEffect(MobEffectInstance effect, float probability) {
            this.effect = effect;
            this.probability = probability;
        }

        public PossibleEffect(Holder<MobEffect> effect, int duration, int amplifier, float probability) {
            this(new MobEffectInstance(effect, duration, amplifier), probability);
        }

        public MobEffectInstance effect() {
            return effect;
        }

        public float probability() {
            return probability;
        }
    }
}
