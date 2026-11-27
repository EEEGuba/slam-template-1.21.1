package com.example.slam.registry;

import com.example.slam.SLAM;

import net.minecraft.Util;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.EnumMap;
import java.util.List;

public class ArmorMaterialRegister {

    public static final DeferredRegister<ArmorMaterial> ARMOR_MATERIALS =
            DeferredRegister.create(
                    Registries.ARMOR_MATERIAL,
                    SLAM.MOD_ID
            );

    public static final Holder<ArmorMaterial> INERTIA_BOOTS_MATERIAL =
            ARMOR_MATERIALS.register(
                    "inertia_boots",
                    () -> new ArmorMaterial(
                            Util.make(
                                    new EnumMap<>(ArmorItem.Type.class),
                                    map -> map.put(ArmorItem.Type.BOOTS, 2)
                            ),
                            10,
                            SoundEvents.ARMOR_EQUIP_LEATHER,
                            () -> Ingredient.of(Items.IRON_INGOT),
                            List.of(
                                    new ArmorMaterial.Layer(
                                            ResourceLocation.fromNamespaceAndPath(
                                                    SLAM.MOD_ID,
                                                    "inertia_boots"
                                            )
                                    )
                            ),
                            0.0F,
                            0.0F
                    )
            );
}