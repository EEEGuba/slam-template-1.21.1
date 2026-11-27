package com.example.slam.item.equipment;

import com.example.slam.registry.DataComponentRegister;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;
import net.minecraft.world.item.*;

import net.minecraft.core.Holder;

import java.util.List;

public class InertiaBootsItem extends ArmorItem {
    public static final int CHARGE_PER_DAMAGE = 50;
    public static final float JUMP_RECOVERY = 0.90F;
    public static final int MAX_CHARGE = 1000;

    public InertiaBootsItem(
            Holder<ArmorMaterial> material,
            Properties properties
    ) {
        super(material, ArmorItem.Type.BOOTS, properties);
    }

    public int getCharge(ItemStack stack) {

        return stack.getOrDefault(
                DataComponentRegister.INERTIA_CHARGE.get(),
                0
        );
    }
    //returns what it didnt catch
    public int setCharge(ItemStack stack, int charge) {
        int clampValue = Math.clamp(charge, 0, MAX_CHARGE);
        stack.set(
                DataComponentRegister.INERTIA_CHARGE.get(),
                clampValue
        );
        return charge-clampValue;
    }
    //this is probably better than the setcharge
    public int consumeCharge(ItemStack stack, int amount) {

        int currentCharge = getCharge(stack);

        int consumed = Math.clamp(
                amount,
                0,
                currentCharge
        );

        stack.set(
                DataComponentRegister.INERTIA_CHARGE.get(),
                currentCharge - consumed
        );

        return consumed;
    }
    @Override
    public boolean isBarVisible(ItemStack stack) {
        return true;
    }

    @Override
    public int getBarWidth(ItemStack stack) {

        return Math.round(
                13.0F * getCharge(stack) / MAX_CHARGE
        );
    }

    @Override
    public int getBarColor(ItemStack stack) {

        float fullness = getCharge(stack) / (float) MAX_CHARGE;

        return Mth.hsvToRgb(
                (1.0F - fullness) * 0.33F,
                1.0F,
                1.0F
        );
    }
    @Override
    public void appendHoverText(
            ItemStack stack,
            Item.TooltipContext context,
            List<Component> tooltip,
            TooltipFlag flag
    ) {
        super.appendHoverText(stack, context, tooltip, flag);

        int charge = getCharge(stack);

        tooltip.add(
                Component.literal(
                        "Inertia: " + charge + " / " + MAX_CHARGE
                ).withStyle(ChatFormatting.YELLOW)
        );
    }
}