package com.example.slam.registry;

import com.example.slam.SLAM;
import com.example.slam.block.machine.BedrockChiselBlock;
import com.example.slam.blockentity.machine.BedrockChiselBlockEntity;
import com.example.slam.blockentity.machine.CapacitorArrayBlockEntity;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class BlockEntityRegister {

    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITY_TYPES =
            DeferredRegister.create(
                    BuiltInRegistries.BLOCK_ENTITY_TYPE,
                    SLAM.MOD_ID
            );

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<CapacitorArrayBlockEntity>>
            CAPACITOR_ARRAY =
            BLOCK_ENTITY_TYPES.register(
                    "capacitor_array",
                    () -> BlockEntityType.Builder.of(
                            CapacitorArrayBlockEntity::new,
                            BlockRegister.CAPACITOR_ARRAY.get()
                    ).build(null)
            );
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<BedrockChiselBlockEntity>>
            BEDROCK_CHISEL =
            BLOCK_ENTITY_TYPES.register(
                    "bedrock_chisel",
                    () -> BlockEntityType.Builder.of(
                            BedrockChiselBlockEntity::new,
                            BlockRegister.BEDROCK_CHISEL.get()
                    ).build(null)
            );
}