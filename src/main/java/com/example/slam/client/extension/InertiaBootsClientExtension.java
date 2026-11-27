package com.example.slam.client.extension;

import com.example.slam.client.model.InertiaBoots;
import com.example.slam.item.equipment.InertiaBootsItem;
import com.example.slam.registry.DataComponentRegister;

import net.minecraft.client.Minecraft;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.Model;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;

import net.neoforged.neoforge.client.extensions.common.IClientItemExtensions;


public class InertiaBootsClientExtension implements IClientItemExtensions {

    private InertiaBoots model;

    @Override
    public HumanoidModel<?> getHumanoidArmorModel(
            LivingEntity entity,
            ItemStack stack,
            EquipmentSlot slot,
            HumanoidModel<?> original
    ) {

        if (model == null) {

            model = new InertiaBoots(
                    Minecraft.getInstance()
                            .getEntityModels()
                            .bakeLayer(InertiaBoots.LAYER_LOCATION)
            );
        }

        return model;
    }


    @Override
    public void setupModelAnimations(
            LivingEntity entity,
            ItemStack stack,
            EquipmentSlot slot,
            Model model,
            float limbSwing,
            float limbSwingAmount,
            float partialTick,
            float ageInTicks,
            float netHeadYaw,
            float headPitch
    ) {

        if (!(model instanceof InertiaBoots bootsModel)) {
            return;
        }

        if (slot != EquipmentSlot.FEET) {
            return;
        }

        int charge = stack.getOrDefault(
                DataComponentRegister.INERTIA_CHARGE.get(),
                0
        );

        float chargeRatio = Mth.clamp(
                charge / (float) InertiaBootsItem.MAX_CHARGE,
                0.0F,
                1.0F
        );

        //radians 0.35 way too slow
        float maxSpeed = 2.35F;

        float rotationSpeed = maxSpeed * Mth.sqrt(chargeRatio);

        float twoPi = (float) (Math.PI * 2.0);

        float rotation = (ageInTicks * rotationSpeed) % twoPi;

        //TODO later maybe 2 different rots
        bootsModel.setFlywheelRotations(rotation, rotation);
    }
}