package com.example.slam.event;

import com.example.slam.item.equipment.InertiaBootsItem;

import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;

import net.neoforged.neoforge.event.entity.living.LivingEvent;

public class InertiaBootsJumpHandler {

    public static void onLivingJump(LivingEvent.LivingJumpEvent event) {
        //if sprint and !crouch, YOOMPP
        if (!(event.getEntity() instanceof Player player)
                || player.level().isClientSide||
                !player.isSprinting() ||
                player.isCrouching()) {
            return;
        }

        ItemStack bootsStack =
                player.getItemBySlot(EquipmentSlot.FEET);
        //no boots no service!
        if (!(bootsStack.getItem() instanceof InertiaBootsItem boots)) {
            return;
        }

        int storedCharge = boots.getCharge(bootsStack);
        //below "1heart of falldmg" stored gets you no boost
        if (storedCharge < InertiaBootsItem.CHARGE_PER_DAMAGE) {
            return;
        }

        Vec3 currentMovement = player.getDeltaMovement();

        double baseVelocity = currentMovement.y;

        if (baseVelocity <= 0.0) {
            return;
        }

        double recoveredHeight =
                (storedCharge /
                        (double) InertiaBootsItem.CHARGE_PER_DAMAGE)
                        * InertiaBootsItem.JUMP_RECOVERY;
        double originalHeight =
                calculateApexHeight(baseVelocity);
        double targetHeight = originalHeight + recoveredHeight;
        double newVelocity =
                findVelocityForHeight(targetHeight, baseVelocity);
        boots.consumeCharge(bootsStack, storedCharge);
        player.setDeltaMovement(
                currentMovement.x,
                newVelocity,
                currentMovement.z
        );
        player.hurtMarked = true;
    }

    private static double calculateApexHeight(double initialVelocity) {

        double velocity = initialVelocity;
        double height = 0.0;

        for (int i = 0; i < 512 && velocity > 0.0; i++) {

            height += velocity;

            velocity = (velocity - 0.08) * 0.98;
        }

        return height;
    }
    //binary search for the correct jump height, so its ~1 block under the fall
    private static double findVelocityForHeight(
            double targetHeight,
            double baseVelocity
    ) {

        double low = baseVelocity;
        double high = Math.max(0.5, baseVelocity + 0.1);

        while (calculateApexHeight(high) < targetHeight
                && high < 4.0) {

            high = Math.min(high * 2.0, 4.0);
        }

        for (int i = 0; i < 32; i++) {

            double middle = (low + high) / 2.0;

            if (calculateApexHeight(middle) < targetHeight) {
                low = middle;
            } else {
                high = middle;
            }
        }

        return high;
    }
}