package com.cleannrooster.frontierarmaments.fabric;

import com.cleannrooster.frontierarmaments.client.FrontierArmamentsClient;
import net.fabricmc.api.ClientModInitializer;

public final class FrontierArmamentsFabricClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        FrontierArmamentsClient.init();
    }
}
