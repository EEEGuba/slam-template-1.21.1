package com.example.slam.item.weapon;

import com.example.slam.event.PowerHammerHandler;
import net.minecraft.core.Holder;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.MaceItem;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.Level;

public class PowerHammerItem extends MaceItem {

    public static final int MIN_CHARGE_TICKS = 20;
    public static final int FULL_CHARGE_TICKS = 40;

    private static final int MAX_USE_DURATION = 72000;

    public PowerHammerItem(PowerHammerItem powerHammerItem, Properties properties) {
        super(properties);
    }

    public PowerHammerItem(Properties properties) {
        super(properties);
    }

    //charge start
    @Override
    public InteractionResultHolder<ItemStack> use(
            Level level,
            Player player,
            InteractionHand hand
    ) {

        ItemStack stack = player.getItemInHand(hand);

        player.startUsingItem(hand);

        return InteractionResultHolder.consume(stack);
    }

    @Override
    public int getUseDuration(
            ItemStack stack,
            LivingEntity entity
    ) {
        return MAX_USE_DURATION;
    }

    // why does the animation exist if its 1.21.1 i dont know
    @Override
    public UseAnim getUseAnimation(ItemStack stack) {
        return UseAnim.SPEAR;
    }

    @Override
    public void releaseUsing(
            ItemStack stack,
            Level level,
            LivingEntity entity,
            int timeLeft
    ) {
        if (!(entity instanceof ServerPlayer player)) {
            return;
        }

        //curr charge
        int ticksUsed = getUseDuration(stack, entity) - timeLeft;
        if (ticksUsed < MIN_CHARGE_TICKS) {
            return;
        }
        float charge = Mth.clamp(//0.0 - 1.0
                ticksUsed / (float) FULL_CHARGE_TICKS,
                0.0F,
                1.0F
        );

        PowerHammerHandler.releaseChargedSwing(
                player,
                stack,
                entity.getUsedItemHand(),
                charge
        );
    }
        @Override
        public boolean isPrimaryItemFor (
                ItemStack stack,
                Holder < Enchantment > enchantment
    ){
            return enchantment.is(Enchantments.BINDING_CURSE)
                    || super.isPrimaryItemFor(stack, enchantment);
        }

        @Override
        public boolean supportsEnchantment (
                ItemStack stack,
                Holder < Enchantment > enchantment
    ){
            return enchantment.is(Enchantments.BINDING_CURSE)
                    || super.supportsEnchantment(stack, enchantment);
        }
    }
