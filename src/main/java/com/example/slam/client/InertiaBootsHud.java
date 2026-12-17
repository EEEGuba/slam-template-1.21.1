package com.example.slam.client;

import com.example.slam.SLAM;
import com.example.slam.item.equipment.InertiaBootsItem;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterGuiLayersEvent;


@EventBusSubscriber(
        modid = SLAM.MOD_ID,
        bus = EventBusSubscriber.Bus.MOD,
        value = Dist.CLIENT
)
public class InertiaBootsHud {

    @SubscribeEvent
    public static void registerLayers(RegisterGuiLayersEvent event) {

        event.registerAboveAll(
                ResourceLocation.fromNamespaceAndPath(
                        SLAM.MOD_ID,
                        "inertia_boots_charge"
                ),
                (graphics, deltaTracker) -> render(graphics)
        );
    }
//TODO i gotta make this configurable
    private static void render(GuiGraphics graphics) {

        Minecraft minecraft = Minecraft.getInstance();

        if (minecraft.player == null || minecraft.options.hideGui) {
            return;
        }

        ItemStack bootsStack =
                minecraft.player.getItemBySlot(EquipmentSlot.FEET);

        if (!(bootsStack.getItem() instanceof InertiaBootsItem boots)) {
            return;
        }

        int charge = boots.getCharge(bootsStack);
        int maxCharge = InertiaBootsItem.MAX_CHARGE;

        float ratio = Mth.clamp(
                charge / (float) maxCharge,
                0.0F,
                1.0F
        );

        //hud pos
        int width = 104;
        int height = 22;
        int x = 10; //graphics.guiWidth() / 2 - width / 2;
        int y = graphics.guiHeight() - 40; //-58

//        //background
//        graphics.fill(
//                x, y,
//                x + width, y + height,
//                0xA0000000
//        );
//
//        //label
//        graphics.drawString(
//                minecraft.font,
//                "INERTIA",
//                x + 5,
//                y + 4,
//                0xFFFFFFFF,
//                false
//        );

        //counter
        String counter = charge + " / " + maxCharge;

        int textWidth = minecraft.font.width(counter);

        graphics.drawString(
                minecraft.font,
                counter,
                x + width - textWidth - 5,
                y + 4,
                0xFFFFFFFF,
                false
        );

        //bar background
        int barX = x + 5;
        int barY = y + 15;
        int barWidth = width - 10;

        graphics.fill(
                barX, barY,
                barX + barWidth, barY + 4,
                0xFF404040
        );

        //actual charge
        int filledWidth = Math.round(
                (barWidth - 2) * ratio
        );

        int barColor = ratio < 0.5F
                ? 0xFF55CC66
                : 0xFFFFAA22;

        if (filledWidth > 0) {

            graphics.fill(
                    barX + 1,
                    barY + 1,
                    barX + 1 + filledWidth,
                    barY + 3,
                    barColor
            );
        }
    }
}
