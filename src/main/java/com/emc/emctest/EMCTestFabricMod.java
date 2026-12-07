package com.emc.emctest;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class EMCTestFabricMod implements ModInitializer {
    public static final String MOD_ID = "emctest";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("{} 已加载（Minecraft {}）", MOD_ID, "1.20.1");
    }
}
