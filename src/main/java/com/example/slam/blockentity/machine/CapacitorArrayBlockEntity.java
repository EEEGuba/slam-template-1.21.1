package com.example.slam.blockentity.machine;

import com.example.slam.block.machine.CapacitorArrayBlock;
import com.example.slam.capability.energy.ModEnergyStorage;
import com.example.slam.registry.BlockEntityRegister;
import com.example.slam.registry.BlockRegister;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;


public class CapacitorArrayBlockEntity extends BlockEntity {

    private static final int OVERHEAT_VALUE = 1000;
    private long energyTransferredSinceLastUpdate = 0;
    private final ModEnergyStorage energyStorage;
    private int heat = 24;
    private float EFFICIENCY =1.0f;
    private long heatRemainder = 0;
    private static final int AMBIENT_HEAT = 24;//celcius room temp reference
    private static final long ENERGY_PER_FULL_CYCLE = 10_000_000L;
    private static final int HEAT_PER_FULL_CYCLE = 876;

    public CapacitorArrayBlockEntity(BlockPos pos, BlockState state) {
        super(BlockEntityRegister.CAPACITOR_ARRAY.get(), pos, state);

        this.energyStorage = new ModEnergyStorage(
                5_000_000,
                500_000,
                500_000,
                this::setChanged,
                this::recordEnergyTransfer
        );
    }

    public ModEnergyStorage getEnergyStorage() {
        return energyStorage;
    }
    public int getHeat(){return heat;}
    public void setHeat(int newHeat) {
        if (this.heat != newHeat) {
            this.heat = newHeat;
            setChanged();
            updateVisualHeatLevel();
        }
    }

    private void recordEnergyTransfer(int amount) {
        energyTransferredSinceLastUpdate += amount;
    }
    public static void serverTick(
            Level level,
            BlockPos pos,
            BlockState state,
            CapacitorArrayBlockEntity blockEntity
    ) {
        if (level.getGameTime() % 10L == 0L) {
            blockEntity.updateHeat();
            if (blockEntity.checkOverheating()) {
                return;
            }
            blockEntity.updateEfficiency();
        }
    }
        //if (level.getGameTime() % 20L != 0L) {
//
        //}
//
        //// passive cool proportional to room temp, i hope it doesnt have to be every tick
        //if (blockEntity.getHeat() != 24 && level.getGameTime()%10L!=0L) {
        //    int deltaTemp = blockEntity.getHeat()-24;
        //    blockEntity.setHeat(blockEntity.getHeat() - Math.floorDiv(deltaTemp,100));


    private void setEfficiency(float efficiency){
        this.EFFICIENCY = efficiency;
        setChanged();
    }
    private int getHeatLevel() {
        if (heat >= 800) return 5;
        if (heat >= 650) return 4;
        if (heat >= 500) return 3;
        if (heat >= 350) return 2;
        if (heat >= 200) return 1;

        return 0;
    }
    private void updateVisualHeatLevel() {

        if (level == null || level.isClientSide) {
            return;
        }

        BlockState state = level.getBlockState(worldPosition);

        int newLevel = getHeatLevel();

        if (state.hasProperty(CapacitorArrayBlock.HEAT_LEVEL)
                && state.getValue(CapacitorArrayBlock.HEAT_LEVEL) != newLevel) {

            level.setBlock(
                    worldPosition,
                    state.setValue(CapacitorArrayBlock.HEAT_LEVEL, newLevel),
                    3
            );
        }
    }
    private void updateHeat() {//TODO better heat raising because god damn
            long transferred = energyTransferredSinceLastUpdate;
            energyTransferredSinceLastUpdate = 0;
            long heatNumerator =
                    transferred * HEAT_PER_FULL_CYCLE + heatRemainder;
            int generatedHeat = (int)(
                    heatNumerator / ENERGY_PER_FULL_CYCLE
            );
            heatRemainder = heatNumerator % ENERGY_PER_FULL_CYCLE;
            int excessHeat = getHeat() - AMBIENT_HEAT;
            int cooling = 0;
            if (excessHeat > 0) {
                cooling = Math.max(1, excessHeat / 100);
            }
            this.setHeat(Math.max(
                    AMBIENT_HEAT,
                    getHeat() + generatedHeat - cooling
            ));
    };
    private boolean failureTriggered = false;
    private boolean checkOverheating() {
            if (getHeat() <= OVERHEAT_VALUE ||
                    level == null ||
                    level.isClientSide ||
                    failureTriggered) {
                return false;
            }
            failureTriggered=true;
        //// If temp over 1000, then fucking explode
            if (level != null && !level.isClientSide) {
                BlockPos pos = this.getBlockPos();

                level.explode(
                        null,
                        pos.getX() + 0.5,
                        pos.getY() + 0.5,
                        pos.getZ() + 0.5,
                        3.0F,
                        Level.ExplosionInteraction.NONE
                );
                level.setBlock(
                        pos,
                        BlockRegister.FUBARED_CAPACITOR_ARRAY.get().defaultBlockState(),
                        3
                );
            }

            return true;
        }
    private void updateEfficiency(){
        int heat = this.getHeat();
        float efficiencyCutoff = OVERHEAT_VALUE/2;
        if(heat>efficiencyCutoff) {
            this.setEfficiency(1-((heat-efficiencyCutoff)/OVERHEAT_VALUE));
        }
    };
    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.putInt("Heat", heat);
        tag.put("Energy", energyStorage.serializeNBT(registries));
        tag.putLong("HeatRemainder", heatRemainder);
        tag.putLong(
                "EnergyTransferred",
                energyTransferredSinceLastUpdate
        );
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);

        if (tag.contains("Energy")) {
            energyStorage.deserializeNBT(registries, tag.get("Energy"));
        }
        if (tag.contains("Heat"))   {
            this.heat = tag.getInt("Heat");
        }
        heatRemainder = tag.getLong("HeatRemainder");
        energyTransferredSinceLastUpdate =
                tag.getLong("EnergyTransferred");
    }
}