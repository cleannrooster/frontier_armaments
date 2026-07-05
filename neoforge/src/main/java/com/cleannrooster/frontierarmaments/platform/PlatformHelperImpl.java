package com.cleannrooster.frontierarmaments.platform;

import net.neoforged.fml.ModList;
import net.neoforged.fml.loading.FMLPaths;

import java.nio.file.Path;

/** NeoForge implementation of {@link PlatformHelper}'s {@code @ExpectPlatform} stubs. */
public final class PlatformHelperImpl {
    private PlatformHelperImpl() {
    }

    public static Path getConfigDirectory() {
        return FMLPaths.CONFIGDIR.get();
    }

    public static boolean isModLoaded(String modId) {
        return ModList.get().isLoaded(modId);
    }
}
