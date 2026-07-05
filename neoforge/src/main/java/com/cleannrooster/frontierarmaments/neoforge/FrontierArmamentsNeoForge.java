package com.cleannrooster.frontierarmaments.neoforge;

import com.cleannrooster.frontierarmaments.FrontierArmaments;
import com.cleannrooster.frontierarmaments.client.FrontierArmamentsClient;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.loading.FMLEnvironment;

@Mod(FrontierArmaments.MOD_ID)
public final class FrontierArmamentsNeoForge {
    public FrontierArmamentsNeoForge() {
        FrontierArmaments.init();

        if (FMLEnvironment.dist == Dist.CLIENT) {
            FrontierArmamentsClient.init();
        }
    }
}
