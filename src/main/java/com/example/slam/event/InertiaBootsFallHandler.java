package com.example.slam.event;

import com.example.slam.item.equipment.InertiaBootsItem;

import net.minecraft.util.Mth;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

import net.neoforged.neoforge.event.entity.living.LivingFallEvent;

import static com.example.slam.item.equipment.InertiaBootsItem.CHARGE_PER_DAMAGE;

//interrupts fall dmg so oritechs flying might mess this up, oh well
public class InertiaBootsFallHandler {

    public static void onLivingFall(LivingFallEvent event) {

        if (event.isCanceled()||
                !(event.getEntity() instanceof Player player)||
                player.level().isClientSide) {
            return;
        }

        ItemStack bootsStack =
                player.getItemBySlot(EquipmentSlot.FEET);

        if (!(bootsStack.getItem() instanceof InertiaBootsItem boots)) {
            return;
        }

        float distance = event.getDistance();
        float multiplier = event.getDamageMultiplier();

        // 3block falldmg limit, might tweak this so you can charge by just jumping, sounds more fun to charge a jump
        if (distance <= 3.0f || multiplier <= 0.0f) {
            return;
        }
        int incomingDamage = Mth.ceil(
                (distance - 3.0f) * multiplier
        );

        if (incomingDamage <= 0) {
            return;
        }
//        int currentCharge = boots.getCharge(bootsStack);
//
//        int remainingCapacity =
//                InertiaBootsItem.MAX_CHARGE - currentCharge;
//code pre int return
//        int absorbedDamage = Math.min(
//                incomingDamage,
//                remainingCapacity / CHARGE_PER_DAMAGE
//        );
//
//        if (absorbedDamage <= 0) {
//            return;
//        }
//
//
//        boots.setCharge(
//                bootsStack,
//                currentCharge + absorbedDamage * CHARGE_PER_DAMAGE
//        );

        //dmg calced in setCharge, spaghetti decision
        int remainingDamage = (boots.setCharge(bootsStack,
                boots.getCharge(bootsStack)+incomingDamage*CHARGE_PER_DAMAGE))
                /CHARGE_PER_DAMAGE;

        if (remainingDamage <= 0) {

            event.setDamageMultiplier(0.0f);

        } else {

            float newMultiplier =
                    multiplier * (remainingDamage / (float) incomingDamage);

            event.setDamageMultiplier(newMultiplier);
        }

    }
}