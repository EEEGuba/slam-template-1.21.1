package com.example.slam.event;

import com.example.slam.blockentity.machine.CapacitorArrayBlockEntity;
import com.example.slam.registry.BlockEntityRegister;
import net.minecraft.core.Direction;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;


public class ModCapabilities {

    public static void registerCapabilities(RegisterCapabilitiesEvent event) {

        event.registerBlockEntity(
                Capabilities.EnergyStorage.BLOCK,
                BlockEntityRegister.CAPACITOR_ARRAY.get(),
                (CapacitorArrayBlockEntity battery, Direction side) ->
                        battery.getEnergyStorage()
        );
    }
}
