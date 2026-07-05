package com.cleannrooster.frontierarmaments.platform;

import dev.architectury.injectables.annotations.ExpectPlatform;

import java.nio.file.Path;

/**
 * Example of Architectury's {@code @ExpectPlatform} pattern.
 *
 * <p>Each method here is a stub. At build time Architectury links these calls to the matching
 * {@code PlatformHelperImpl} in the active loader's source set (Fabric or NeoForge). Use this
 * pattern whenever you need loader-specific behavior behind a common-facing API.
 */
public final class PlatformHelper {
    private PlatformHelper() {
    }

    @ExpectPlatform
    public static Path getConfigDirectory() {
        throw new AssertionError("@ExpectPlatform method was not replaced at build time.");
    }

    @ExpectPlatform
    public static boolean isModLoaded(String modId) {
        throw new AssertionError("@ExpectPlatform method was not replaced at build time.");
    }
}
