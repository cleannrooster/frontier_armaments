package com.cleannrooster.frontierarmaments;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Common entrypoint for Frontier Armaments.
 *
 * <p>All loader-agnostic content lives in the {@code common} source set and is initialized
 * from here. The Fabric and NeoForge subprojects each call {@link #init()} from their own
 * loader entrypoint.
 */
public final class FrontierArmaments {
    public static final String MOD_ID = "frontier_armaments";
    public static final Logger LOGGER = LoggerFactory.getLogger("Frontier Armaments");

    private FrontierArmaments() {
    }

    public static void init() {
        FrontierAttributes.init();
        com.cleannrooster.frontierarmaments.entity.FrontierEntities.init();
        com.cleannrooster.frontierarmaments.item.FrontierItems.init();
        LOGGER.info("Frontier Armaments common init complete.");
    }
}
