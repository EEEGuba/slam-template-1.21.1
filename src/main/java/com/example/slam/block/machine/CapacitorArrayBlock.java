package com.example.slam.block.machine;

import com.example.slam.blockentity.machine.CapacitorArrayBlockEntity;
import com.example.slam.registry.BlockEntityRegister;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;

public class CapacitorArrayBlock extends Block implements EntityBlock {
    public static final IntegerProperty HEAT_LEVEL =
            IntegerProperty.create("heat_level", 0, 5);
    public CapacitorArrayBlock(BlockBehaviour.Properties properties) {
        super(properties);
        registerDefaultState(
                this.stateDefinition.any()
                        .setValue(HEAT_LEVEL, 0)
        );
    }
    @Override
    protected void createBlockStateDefinition(
            StateDefinition.Builder<Block, BlockState> builder
    ) {
        super.createBlockStateDefinition(builder);
        builder.add(HEAT_LEVEL);
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new CapacitorArrayBlockEntity(pos, state);
    }
    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(
            Level level,
            BlockState state,
            BlockEntityType<T> type
    ) {
        if (level.isClientSide) {
            return null;
        }

        return createTickerHelper(
                type,
                BlockEntityRegister.CAPACITOR_ARRAY.get(),
                CapacitorArrayBlockEntity::serverTick
        );
    }
    @SuppressWarnings("unchecked")
    private static <E extends BlockEntity, A extends BlockEntity>
    BlockEntityTicker<A> createTickerHelper(
            BlockEntityType<A> type,
            BlockEntityType<E> checkedType,
            BlockEntityTicker<? super E> ticker
    ) {
        return checkedType == type ? (BlockEntityTicker<A>) ticker : null;
    }
    @Override
    public void animateTick(
            BlockState state,
            Level level,
            BlockPos pos,
            RandomSource random
    ) {

        int heatLevel = state.getValue(HEAT_LEVEL);

        if (heatLevel < 2) {
            return;
        }

        double x = pos.getX() + 0.2 + random.nextDouble() * 0.6;
        double y = pos.getY() + 0.85;
        double z = pos.getZ() + 0.2 + random.nextDouble() * 0.6;

        int smokeChance = switch (heatLevel) {
            case 2 -> 12;
            case 3 -> 6;
            case 4 -> 3;
            default -> 2;
        };

        if (random.nextInt(smokeChance) == 0) {
            level.addParticle(
                    ParticleTypes.SMOKE,
                    x, y, z,
                    0.0, 0.025, 0.0
            );
        }

        if (heatLevel >= 4 && random.nextInt(heatLevel == 5 ? 3 : 8) == 0) {
            level.addParticle(
                    ParticleTypes.FLAME,
                    x, y, z,
                    0.0, 0.015, 0.0
            );
        }

        if (heatLevel == 5 && random.nextInt(8) == 0) {
            level.addParticle(
                    ParticleTypes.ELECTRIC_SPARK,
                    x, y, z,
                    (random.nextDouble() - 0.5) * 0.1,
                    random.nextDouble() * 0.1,
                    (random.nextDouble() - 0.5) * 0.1
            );
        }
    }
}
