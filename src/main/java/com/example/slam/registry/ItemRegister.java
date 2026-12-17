package com.example.slam.registry;

import com.example.slam.SLAM;
import com.example.slam.item.equipment.InertiaBootsItem;
import com.example.slam.item.weapon.PowerHammerItem;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterials;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ItemRegister {

    public static final DeferredRegister.Items ITEMS =
            DeferredRegister.createItems(SLAM.MOD_ID);

    public static final DeferredItem<BlockItem> CAPACITOR_ARRAY =
            ITEMS.register(
                    "capacitor_array",
                    () -> new BlockItem(
                            BlockRegister.CAPACITOR_ARRAY.get(),
                            new Item.Properties()
                    )
            );
    public static final DeferredItem<BlockItem> BEDROCK_CHISEL =
            ITEMS.register(
                    "bedrock_chisel",
                    () -> new BlockItem(
                            BlockRegister.BEDROCK_CHISEL.get(),
                            new Item.Properties()
                    )
            );
    public static final DeferredItem<Item> DESTABILISED_BEDROCK_CHUNK =
            ITEMS.register(
                    "destabilised_bedrock_chunk",
                    () -> new Item(
                            new Item.Properties()
                    )
            );
    public static final DeferredItem<InertiaBootsItem> INERTIA_BOOTS =
            ITEMS.register(
                    "inertia_boots",
                    () -> new InertiaBootsItem(
                            ArmorMaterialRegister.INERTIA_BOOTS_MATERIAL,
                            new Item.Properties()
                                    .component(
                                            DataComponentRegister.INERTIA_CHARGE.get(),
                                            0
                                    )
                    )
            );
    public static final DeferredItem<PowerHammerItem> POWER_HAMMER =
            ITEMS.register(
                    "power_hammer",
                    () -> new PowerHammerItem(
                            new Item.Properties()
                                    .stacksTo(1)
                                    .durability(650)
                    )
            );
    public static final DeferredItem<Item> CAPACITOR =
            ITEMS.register(
                    "capacitor",
                    () -> new Item(
                            new Item.Properties()
                    )
            );
    public static final DeferredItem<Item> TUNGSTEN_INGOT =
            ITEMS.register(
                    "tungsten_ingot",
                    () -> new Item(
                            new Item.Properties()
                    )
            );
    public static final DeferredItem<Item> TUNGSTEN_NUGGET =
            ITEMS.register(
                    "tungsten_nugget",
                    () -> new Item(
                            new Item.Properties()
                    )
            );
    public static final DeferredItem<Item> HAMMER_HANDLE =
            ITEMS.register(
                    "hammer_handle",
                    () -> new Item(
                            new Item.Properties()
                    )
            );
    public static final DeferredItem<Item> ROCKET =
            ITEMS.register(
                    "rocket",
                    () -> new Item(
                            new Item.Properties()
                    )
            );
}