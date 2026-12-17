package com.example.slam.event;

import com.example.slam.SLAM;
import com.example.slam.item.weapon.PowerHammerItem;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.MaceItem;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.client.event.sound.SoundEvent;

//BLOCKHIT
//block.heavy_core.break
//entity.zombie.break_wooden_door
//block.vault.break
//item.mace.smash_ground_heavy
//ENTHIT
//entity.turtle.egg_break
//entity.goat.horn_break
//item.mace.smash_air

//prob would be fun to hit multiple things at once, like hitting a zombie through a wall/log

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

        HitResult hit = PowerHammerTargeting.getFirstHit(player, 5.0D);

        if (hit instanceof EntityHitResult entityHit) {

            hitEntity(player, entityHit.getEntity(), charge);
            return;
        }
        if (hit instanceof BlockHitResult blockHit
                && blockHit.getType() == HitResult.Type.BLOCK) {
            hitBlock(player, blockHit, charge);
            return;
        }

        //losing hammer handling
        Holder<Enchantment> bindingCurse =
                level.registryAccess()
                        .lookupOrThrow(Registries.ENCHANTMENT)
                        .getOrThrow(Enchantments.BINDING_CURSE);

        boolean isBound =
                hammerStack.getEnchantmentLevel(bindingCurse) > 0;

        //if curse of binding on hammer, swing the player instead
        if (isBound) {
            launchPlayer(player, direction, charge);
        } else {
            throwHammer(player, hammerStack, hand, level, direction, charge);
        }
    }

    private static void hitEntity(
            ServerPlayer player,
            Entity target,
            float charge
    ) {
        if (!target.isAlive()) {
            return;
        }
        float damage = 8.0F + (charge * 22.0F);
        boolean damaged = target.hurt(
                player.damageSources().playerAttack(player),
                damage
        );
        if (damaged) {
            target.playSound(SoundEvents.MACE_SMASH_GROUND, damage/25.0f,1.0f);
            Vec3 direction = player.getLookAngle().normalize();
            double knockback = 1.5D + (charge * 2.0D);
            target.push(
                    direction.x * knockback,
                    Math.max(0.15D, direction.y * knockback),
                    direction.z * knockback
            );
            //player.playSound(SoundEvents.MACE_SMASH_GROUND, distance/20.0f,1.0f);
            //entity.turtle.egg_break
//entity.goat.horn_break
//item.mace.smash_air
            if(damage>20.0f){
                target.playSound(SoundEvents.GOAT_HORN_BREAK, damage/25.0f,1.0f);
            }
        }
    }
    private static void hitBlock(
            ServerPlayer player,
            BlockHitResult hit,
            float charge
    ) {
        Level level = player.level();
        BlockPos pos = hit.getBlockPos();
        BlockState state = level.getBlockState(pos);
        if (state.isAir()||!player.mayBuild() || !level.mayInteract(player, pos)||state.getDestroySpeed(level, pos) < 0.0F) {
            return;
        }
        //
//entity.zombie.break_wooden_door
//item.mace.smash_ground_heavy
        if(charge<0.9f) {
            player.level().playSound(
                    null,
                    hit.getLocation().x,
                    hit.getLocation().y,
                    hit.getLocation().z,
                    SoundEvents.HEAVY_CORE_BREAK,
                    SoundSource.PLAYERS,
                    charge,
                    1.0F
            );;//block.heavy_core.break  block.vault.break
        }
        else {
            player.level().playSound(
                    null,
                    hit.getLocation().x,
                    hit.getLocation().y,
                    hit.getLocation().z,
                    SoundEvents.MACE_SMASH_GROUND_HEAVY,
                    SoundSource.PLAYERS,
                    charge,
                    1.0F
            );;//item.mace.smash_ground_heavy
            level.destroyBlock(
                    pos,
                    !player.getAbilities().instabuild,
                    player
            );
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