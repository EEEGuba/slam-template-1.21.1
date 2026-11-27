package com.example.slam.client;

import com.example.slam.SLAM;
import com.example.slam.client.model.InertiaBoots;
import com.example.slam.client.extension.InertiaBootsClientExtension;
import com.example.slam.registry.ItemRegister;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;

import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;


@EventBusSubscriber(
        modid = SLAM.MOD_ID,
        bus = EventBusSubscriber.Bus.MOD,
        value = Dist.CLIENT
)
public class InertiaBootsClientRegistration {

    @SubscribeEvent
    public static void registerLayerDefinitions(
            EntityRenderersEvent.RegisterLayerDefinitions event
    ) {

        event.registerLayerDefinition(
                InertiaBoots.LAYER_LOCATION,
                InertiaBoots::createBodyLayer
        );
    }

    @SubscribeEvent
    public static void registerClientExtensions(
            RegisterClientExtensionsEvent event
    ) {

        event.registerItem(
                new InertiaBootsClientExtension(),
                ItemRegister.INERTIA_BOOTS.get()
        );
    }
}