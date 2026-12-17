package com.example.slam.blockentity.machine;

import com.example.slam.registry.BlockEntityRegister;
import com.example.slam.registry.BlockRegister;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class BedrockChiselBlockEntity extends BlockEntity {
    public BedrockChiselBlockEntity(BlockPos pos, BlockState state) {
        super(BlockEntityRegister.BEDROCK_CHISEL.get(),pos,state);
    }
    private boolean failureTriggered = false;
    public boolean breakIt() {
        if (    level == null ||
                level.isClientSide ||
                failureTriggered) {
            return false;
        }
        failureTriggered=true;
        if (level != null && !level.isClientSide) {
            BlockPos pos = this.getBlockPos();
            level.setBlock(
                    pos,
                    BlockRegister.FUBARED_BEDROCK_CHISEL.get().defaultBlockState(),
                    3
            );
        }

        return true;
    }
}
