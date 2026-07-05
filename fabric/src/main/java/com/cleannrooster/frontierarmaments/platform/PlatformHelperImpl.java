package com.cleannrooster.frontierarmaments.platform;

import net.fabricmc.loader.api.FabricLoader;

import java.nio.file.Path;

/** Fabric implementation of {@link PlatformHelper}'s {@code @ExpectPlatform} stubs. */
public final class PlatformHelperImpl {
    private PlatformHelperImpl() {
    }

    public static Path getConfigDirectory() {
        return FabricLoader.getInstance().getConfigDir();
    }

    public static boolean isModLoaded(String modId) {
        return FabricLoader.getInstance().isModLoaded(modId);
    }
}
