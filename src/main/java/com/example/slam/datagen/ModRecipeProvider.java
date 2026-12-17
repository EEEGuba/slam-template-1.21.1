package com.example.slam.datagen;

import com.example.slam.SLAM;
import com.example.slam.registry.ItemRegister;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;

import java.util.concurrent.CompletableFuture;

    public class ModRecipeProvider extends RecipeProvider {

        public ModRecipeProvider(
                PackOutput output,
                CompletableFuture<HolderLookup.Provider> lookupProvider
        ) {
            super(output, lookupProvider);
        }

        @Override
        protected void buildRecipes(RecipeOutput output) {

            ShapedRecipeBuilder.shaped(
                            RecipeCategory.MISC,
                            ItemRegister.CAPACITOR.get()
                    )
                    .pattern("ITI")
                    .pattern("RQR")
                    .pattern("CIC")

                    .define('I', Items.IRON_INGOT)
                    .define('R', Items.REDSTONE)
                    .define('C', Items.COPPER_INGOT)
                    .define('Q', Items.QUARTZ)
                    .define('T',ItemRegister.TUNGSTEN_INGOT)

                    .unlockedBy("has_iron_ingot", has(Items.IRON_INGOT))
                    .save(output);

            ShapedRecipeBuilder.shaped(
                            RecipeCategory.MISC,
                            ItemRegister.TUNGSTEN_INGOT.get()
                    )
                    .pattern("III")
                    .pattern("III")
                    .pattern("III")

                    .define('I', ItemRegister.TUNGSTEN_NUGGET)

                    .unlockedBy("has_tungsten_nugget", has(ItemRegister.TUNGSTEN_NUGGET))
                    .save(output);

            SimpleCookingRecipeBuilder.blasting(
                            Ingredient.of(ItemRegister.DESTABILISED_BEDROCK_CHUNK.get()),
                            RecipeCategory.MISC,
                            new ItemStack(ItemRegister.TUNGSTEN_NUGGET.get(),2),
                            3.0f,
                            300
                    )
                    .unlockedBy("has_destabilised_bedrock_chunk", has(ItemRegister.DESTABILISED_BEDROCK_CHUNK.get()))
                    .save(
                            output,
                            ResourceLocation.fromNamespaceAndPath(
                                    SLAM.MOD_ID,
                                    "bedrock_chunk_blasting"
                            )
                    );
            //FFS
            SimpleCookingRecipeBuilder.smelting(
                            Ingredient.of(ItemRegister.DESTABILISED_BEDROCK_CHUNK.get()),
                            RecipeCategory.MISC,
                            new ItemStack(ItemRegister.TUNGSTEN_NUGGET.get(),1),
                            2.0f,
                            600
                    )
                    .unlockedBy("has_destabilised_bedrock_chunk", has(ItemRegister.DESTABILISED_BEDROCK_CHUNK.get()))
                    .save(
                            output,
                            ResourceLocation.fromNamespaceAndPath(
                                    SLAM.MOD_ID,
                                    "bedrock_chunk_smelting"
                            )
                    );
            SimpleCookingRecipeBuilder.blasting(
                            Ingredient.of(Items.CHIPPED_ANVIL),
                            RecipeCategory.MISC,
                            new ItemStack(Items.ANVIL,1),
                            0f,
                            300
                    )
                    .unlockedBy("has_chipped_anvil", has(Items.CHIPPED_ANVIL))
                    .save(
                            output,
                            ResourceLocation.fromNamespaceAndPath(
                                    SLAM.MOD_ID,
                                    "anvil_reforming"
                            )
                    );
            SimpleCookingRecipeBuilder.blasting(
                            Ingredient.of(Items.DAMAGED_ANVIL),
                            RecipeCategory.MISC,
                            new ItemStack(Items.ANVIL,1),
                            0f,
                            300
                    )
                    .unlockedBy("has_danaged_anvil", has(Items.DAMAGED_ANVIL))
                    .save(
                            output,
                            ResourceLocation.fromNamespaceAndPath(
                                    SLAM.MOD_ID,
                                    "anvil_remelting"
                            )
                    );


            ShapedRecipeBuilder.shaped(
                            RecipeCategory.MISC,
                            ItemRegister.CAPACITOR_ARRAY.get()
                    )
                    .pattern("TTT")
                    .pattern("CCC")
                    .pattern("IRI")

                    .define('R', Items.REDSTONE)
                    .define('I', Items.COPPER_INGOT)
                    .define('C', ItemRegister.CAPACITOR)
                    .define('T',ItemRegister.TUNGSTEN_INGOT)


                    .unlockedBy("has_capacitor", has(ItemRegister.CAPACITOR))
                    .save(output);

            ShapedRecipeBuilder.shaped(
                            RecipeCategory.MISC,
                            ItemRegister.ROCKET.get()
                    )
                    .pattern(" T ")
                    .pattern("ICI")
                    .pattern("IRI")

                    .define('R', Items.REDSTONE)
                    .define('I', Items.IRON_INGOT)
                    .define('C', ItemRegister.CAPACITOR)
                    .define('T',ItemRegister.TUNGSTEN_INGOT)

                    .unlockedBy("has_capacitor", has(ItemRegister.CAPACITOR))
                    .save(output);

            ShapedRecipeBuilder.shaped(
                            RecipeCategory.MISC,
                            ItemRegister.HAMMER_HANDLE.get()
                    )
                    .pattern(" W ")
                    .pattern("NWN")
                    .pattern(" W ")

                    .define('W', ItemTags.LOGS)
                    .define('N', Items.IRON_NUGGET)

                    .unlockedBy("has_capacitor", has(ItemRegister.CAPACITOR))
                    .save(output);
            ShapedRecipeBuilder.shaped(
                            RecipeCategory.MISC,
                            ItemRegister.POWER_HAMMER.get()
                    )
                    .pattern("TTR")
                    .pattern("PHP")
                    .pattern(" H ")

                    .define('R', ItemRegister.ROCKET)
                    .define('P', Items.ENDER_PEARL)
                    .define('H', ItemRegister.HAMMER_HANDLE)
                    .define('T',ItemRegister.TUNGSTEN_INGOT)

                    .unlockedBy("has_rocket", has(ItemRegister.ROCKET))
                    .save(output);
            ShapedRecipeBuilder.shaped(
                            RecipeCategory.MISC,
                            ItemRegister.BEDROCK_CHISEL.get()
                    )
                    .pattern("III")
                    .pattern("IBI")
                    .pattern("IDI")

                    .define('I', Items.IRON_INGOT)
                    .define('D', Items.DIAMOND)
                    .define('B', Items.IRON_BLOCK)

                    .unlockedBy("has_capacitor", has(ItemRegister.CAPACITOR))
                    .save(output);
            ShapedRecipeBuilder.shaped(
                            RecipeCategory.MISC,
                            ItemRegister.INERTIA_BOOTS.get()
                    )
                    .pattern("T T")
                    .pattern("L L")
                    .pattern("TST")

                    .define('T', ItemRegister.TUNGSTEN_INGOT)
                    .define('L', Items.LEATHER)
                    .define('S', Items.SLIME_BLOCK)

                    .unlockedBy("has_capacitor", has(ItemRegister.CAPACITOR))
                    .save(output);
        }

    }
