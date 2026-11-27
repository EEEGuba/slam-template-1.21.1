package com.example.slam.registry;

import com.example.slam.SLAM;
import com.mojang.serialization.Codec;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.core.component.DataComponentType;

import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class DataComponentRegister {

    public static final DeferredRegister.DataComponents COMPONENTS =
            DeferredRegister.createDataComponents(
                    Registries.DATA_COMPONENT_TYPE,
                    SLAM.MOD_ID
            );

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Integer>>
            INERTIA_CHARGE =
            COMPONENTS.registerComponentType(
                    "inertia_charge",
                    builder -> builder
                            .persistent(Codec.INT)
                            .networkSynchronized(ByteBufCodecs.VAR_INT)
            );
}
