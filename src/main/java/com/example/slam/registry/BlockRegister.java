package com.example.slam.registry;

import com.example.slam.SLAM;
import com.example.slam.block.machine.CapacitorArrayBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

public class BlockRegister {

        public static final DeferredRegister.Blocks BLOCKS =
                DeferredRegister.createBlocks(SLAM.MOD_ID);
        public static final DeferredBlock<Block> FUBARED_CAPACITOR_ARRAY =
            BLOCKS.registerBlock(
                    "fubared_capacitor_array",
                    Block::new,
                    BlockBehaviour.Properties.of().strength(2.0f)
            );
        public static final DeferredBlock<CapacitorArrayBlock> CAPACITOR_ARRAY =
                BLOCKS.registerBlock(
                        "capacitor_array",
                        CapacitorArrayBlock::new,
                        BlockBehaviour.Properties.of()
                                .strength(3.5f)
                                .lightLevel(state ->
                                        switch (state.getValue(CapacitorArrayBlock.HEAT_LEVEL)) {
                                                case 2 -> 1;
                                                case 3 -> 2;
                                                case 4 -> 3;
                                                case 5 -> 4;
                                                default -> 0;
                                        }
                                )
                );

}
