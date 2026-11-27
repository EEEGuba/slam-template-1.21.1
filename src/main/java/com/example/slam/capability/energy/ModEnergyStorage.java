package com.example.slam.capability.energy;

import net.neoforged.neoforge.energy.EnergyStorage;

import java.util.function.IntConsumer;

public class ModEnergyStorage extends EnergyStorage {

    private final Runnable onChanged;
    private final IntConsumer onEnergyTransferred;

    public ModEnergyStorage(
            int capacity,
            int maxReceive,
            int maxExtract,
            Runnable onChanged,
            IntConsumer onEnergyTransferred
    ) {
        super(capacity, maxReceive, maxExtract);
        this.onChanged = onChanged;
        this.onEnergyTransferred = onEnergyTransferred;
    }

    @Override
    public int receiveEnergy(int toReceive, boolean simulate) {
        int received = super.receiveEnergy(toReceive, simulate);

        if (!simulate && received > 0) {
            onChanged.run();
            onEnergyTransferred.accept(received);
        }

        return received;
    }

    @Override
    public int extractEnergy(int toExtract, boolean simulate) {
        int extracted = super.extractEnergy(toExtract, simulate);

        if (!simulate && extracted > 0) {
            onChanged.run();
            onEnergyTransferred.accept(extracted);
        }

        return extracted;
    }
}
