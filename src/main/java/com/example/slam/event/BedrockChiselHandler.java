package com.example.slam.event;

import com.example.slam.block.machine.BedrockChiselBlock;
import com.example.slam.blockentity.machine.BedrockChiselBlockEntity;
import com.example.slam.registry.BlockRegister;
import com.example.slam.registry.ItemRegister;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.item.FallingBlockEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.EntityTickEvent;

import static com.example.slam.block.machine.BedrockChiselBlock.IS_PRIMED;

@EventBusSubscriber(modid = "slam")
public class BedrockChiselHandler {

    private static final double FALLING_BLOCK_GRAVITY = 0.04D;
    private static final double MINIMUM_IMPACT = 30.0D;
    private static final double MAXIMUM_IMPACT = 50.0D;

    @SubscribeEvent
    public static void onEntityTickPre(EntityTickEvent.Pre event) {
        if (!(event.getEntity() instanceof FallingBlockEntity fallingBlock)||!(fallingBlock.level() instanceof ServerLevel level)) {
            return;
        }
        double mass = getMassMultiplier(fallingBlock);

        if (mass <= 0.0D||fallingBlock.getDeltaMovement().y >= 0.0D) {
            return;
        }
        double nextBottomY =
                fallingBlock.getBoundingBox().minY
                        + fallingBlock.getDeltaMovement().y
                        - FALLING_BLOCK_GRAVITY;
        BlockPos impactPos = BlockPos.containing(
                fallingBlock.getX() + fallingBlock.getDeltaMovement().x,
                nextBottomY - 0.0001D,
                fallingBlock.getZ() + fallingBlock.getDeltaMovement().z
        );
        if (!level.getBlockState(impactPos).is(
                BlockRegister.BEDROCK_CHISEL.get()
        )) {
            return;
        }
        double chiselTop = impactPos.getY() + 1.0D;
        if (fallingBlock.getBoundingBox().minY < chiselTop - 0.001D) {
            return;
        }
        BlockState chiselState = level.getBlockState(impactPos);
        if (!chiselState.is(BlockRegister.BEDROCK_CHISEL.get())) {
            return;
        }

        int fallHeight = fallingBlock.getStartPos().getY() - impactPos.getY() - 1;
        if (fallHeight <= 0) {
            return;
        }

        //TODO this...better
        double impact = mass * fallHeight;

        //i hate OOP
        if (!(level.getBlockEntity(impactPos)
                instanceof BedrockChiselBlockEntity chiselEntity)) {
            return;
        }
        //ding
        level.playSound(
                null,
                impactPos,
                SoundEvents.ANVIL_LAND,
                SoundSource.BLOCKS,
                1.0F,
                0.8F
        );
        if (impact > MAXIMUM_IMPACT){
           chiselEntity.breakIt();
            return;
        }
        if (impact >= MINIMUM_IMPACT&&chiselState.getValue(BedrockChiselBlock.IS_PRIMED) == 1) {
            level.setBlock(
                    impactPos,
                    chiselState.setValue(BedrockChiselBlock.IS_PRIMED, 0),
                    3
            );
            produceBedrockChunk(level, impactPos);
        }
        else if (chiselState.getValue(BedrockChiselBlock.IS_PRIMED) == 1){
            level.setBlock(
                    impactPos,
                    chiselState.setValue(BedrockChiselBlock.IS_PRIMED, 0),
                    3
            );
        }
    }

    private static double getMassMultiplier(FallingBlockEntity fallingBlock) {

        if (fallingBlock.getBlockState().is(BlockTags.ANVIL)) {
            return 1.0D;
        }
        //TODO after tungsten block
        // if (fallingBlock.getBlockState().is(BlockRegister.TUNGSTEN_BLOCK.get())) {
        //     return 3.0D;
        // }

        return 0.0D;
    }

    private static void produceBedrockChunk(
            ServerLevel level,
            BlockPos pos
    ) {
        Block.popResource(
                level,
                pos.above(),
                new ItemStack(
                        ItemRegister.DESTABILISED_BEDROCK_CHUNK.get()
                )
        );
        level.sendParticles(
                new BlockParticleOption(
                        ParticleTypes.BLOCK,
                        Blocks.BEDROCK.defaultBlockState()
                ),
                pos.getX() + 0.5D,
                pos.getY() + 1.0D,
                pos.getZ() + 0.5D,
                24,
                0.25D,
                0.1D,
                0.25D,
                0.12D
        );
    }
}