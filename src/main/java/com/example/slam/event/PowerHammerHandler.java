package com.example.slam.event;

import com.example.slam.SLAM;
import com.example.slam.item.weapon.PowerHammerItem;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.MaceItem;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.phys.Vec3;



public class PowerHammerHandler {

    public static void releaseChargedSwing(
            ServerPlayer player,
            ItemStack hammerStack,
            InteractionHand hand,
            float charge
    ) {

        if (!(player.level() instanceof ServerLevel level)||player.getItemInHand(hand) != hammerStack) {
            return;
        }

        Vec3 direction = player.getLookAngle().normalize();

        //losing hammer handling
        Holder<Enchantment> bindingCurse =
                level.registryAccess()
                        .lookupOrThrow(Registries.ENCHANTMENT)
                        .getOrThrow(Enchantments.BINDING_CURSE);

        boolean isBound =
                hammerStack.getEnchantmentLevel(bindingCurse) > 0;

        SLAM.LOGGER.info(
                "Powerhammer released. Charge: {}, Binding: {}",
                charge,
                isBound
        );

        //if curse of binding on hammer, swing the player instead
        if (isBound) {
            launchPlayer(player, direction, charge);
        } else {
            throwHammer(player, hammerStack, hand, level, direction, charge);
        }
    }


    private static void launchPlayer(
            ServerPlayer player,
            Vec3 direction,
            float charge
    ) {

        double launchStrength = 1.0 + (charge * 2.0);

        player.setDeltaMovement(
                player.getDeltaMovement().add(
                        direction.scale(launchStrength)
                )
        );

        player.hurtMarked = true;
    }


    private static void throwHammer(
            ServerPlayer player,
            ItemStack hammerStack,
            InteractionHand hand,
            ServerLevel level,
            Vec3 direction,
            float charge
    ) {
        //TODO actual projectole here
        ItemStack thrownStack = hammerStack.copy();

        Vec3 spawnPosition =
                player.getEyePosition().add(direction.scale(0.8));

        ItemEntity thrownHammer = new ItemEntity(
                level,
                spawnPosition.x,
                spawnPosition.y,
                spawnPosition.z,
                thrownStack
        );

        double throwStrength = 1.0 + (charge * 1.5);

        thrownHammer.setDeltaMovement(
                direction.scale(throwStrength).add(0.0, 0.15, 0.0)
        );

        thrownHammer.setPickUpDelay(10);

        if (level.addFreshEntity(thrownHammer)) {

            player.setItemInHand(hand, ItemStack.EMPTY);

            SLAM.LOGGER.info("Powerhammer thrown successfully");
        }
    }
}