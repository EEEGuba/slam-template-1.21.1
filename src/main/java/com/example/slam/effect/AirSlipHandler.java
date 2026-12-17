package com.example.slam.effect;
import com.example.slam.item.equipment.InertiaBootsItem;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;


@EventBusSubscriber(modid = "slam")
public class AirSlipHandler {

    public static final int DURATION_TICKS = 60;//orig 40
    public static final int DURATION_TICKS_AMPLIFIED = 60;//orig 40
    private static final float VANILLA_AIR_DRAG = 0.91F;
    private static final float MAX_AIR_DRAG = 0.98F;
    private static final float VANILLA_DRAG = 0.91F;

    private static final float[] PEAK_DRAG = {//per enchant lvl
            0.980F,
            0.990F,
            0.997F
    };

    private static final float[] DECAY_EXPONENT = {//per enchant lvl
            1.0F,
            2.0F,
            3.0F
    };
    public static void activate(Player player) {

        if (player.level().isClientSide()) {
            return;
        }

        MobEffectInstance current =
                player.getEffect(ModMobEffects.AIRSLIP);

        int amplifier;

        if (current == null) {
            amplifier = 0;
        } else {
            amplifier = Math.min(current.getAmplifier() + 1, 2);
        }

        int duration = amplifier == 0 ? DURATION_TICKS : DURATION_TICKS_AMPLIFIED;
        player.removeEffect(ModMobEffects.AIRSLIP);

        player.addEffect(new MobEffectInstance(
                ModMobEffects.AIRSLIP,
                duration,
                amplifier,
                false,
                false,
                true
        ));
    }

    @SubscribeEvent
    public static void onPlayerTick(PlayerTickEvent.Post event) {

        Player player = event.getEntity();

        MobEffectInstance effect =
                player.getEffect(ModMobEffects.AIRSLIP);

        if (effect == null||player.onGround()
                || player.isPassenger()
                || player.isFallFlying()
                || player.isInWaterOrBubble()
                || player.isInLava()
                || player.onClimbable()
                || player.getAbilities().flying) {
            return;
        }
        float correction = getCorrection(effect);

        Vec3 velocity = player.getDeltaMovement();

        player.setDeltaMovement(
                velocity.x * correction,
                velocity.y,
                velocity.z * correction
        );
    }

    private static float getCorrection(MobEffectInstance effect) {
        int amplifier = Mth.clamp(effect.getAmplifier(), 0, 2);

        int maximumDuration = amplifier == 0 ? DURATION_TICKS : DURATION_TICKS_AMPLIFIED;

        float elapsed = 1.0F - Mth.clamp(
                effect.getDuration() / (float) maximumDuration,
                0.0F,
                1.0F
        );

        float fade = (float) Math.pow(
                elapsed,
                DECAY_EXPONENT[amplifier]
        );

        float targetDrag = Mth.lerp(
                fade,
                PEAK_DRAG[amplifier],
                VANILLA_DRAG
        );

        return targetDrag / VANILLA_DRAG;
    }
}