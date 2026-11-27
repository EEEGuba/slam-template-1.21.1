package com.example.slam.event;

import com.example.slam.item.equipment.InertiaBootsItem;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

public class InertiaBootsDecayHandler {
    //every sec -1
    private static final int DECAY_INTERVAL = 20;
    private static final int DECAY_AMOUNT = 1;

    public static void onPlayerTick(PlayerTickEvent.Post event) {

        Player player = event.getEntity();

        if (player.level().isClientSide||
                player.tickCount % DECAY_INTERVAL != 0) {
            return;
        }
        ItemStack bootsStack =
                player.getItemBySlot(EquipmentSlot.FEET);
        if (!(bootsStack.getItem() instanceof InertiaBootsItem boots)) {
            return;
        }
        if (boots.getCharge(bootsStack) > 0) {
            boots.consumeCharge(bootsStack, DECAY_AMOUNT);
        }
    }
}