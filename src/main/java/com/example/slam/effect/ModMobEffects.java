package com.example.slam.effect;

import com.example.slam.SLAM;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModMobEffects {

    public static final DeferredRegister<MobEffect> MOB_EFFECTS =
            DeferredRegister.create(Registries.MOB_EFFECT, SLAM.MOD_ID);

    public static final Holder<MobEffect> AIRSLIP =
            MOB_EFFECTS.register("airslip", AirSlipEffect::new);

    private static class AirSlipEffect extends MobEffect {

        private AirSlipEffect() {
            super(MobEffectCategory.BENEFICIAL, 0x8FAFC0);
        }
    }
}