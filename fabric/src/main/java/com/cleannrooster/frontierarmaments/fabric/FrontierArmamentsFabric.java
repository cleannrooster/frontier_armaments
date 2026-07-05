package com.cleannrooster.frontierarmaments.fabric;

import com.cleannrooster.frontierarmaments.FrontierArmaments;
import net.fabricmc.api.ModInitializer;

public final class FrontierArmamentsFabric implements ModInitializer {
    @Override
    public void onInitialize() {
        FrontierArmaments.init();
    }
}
