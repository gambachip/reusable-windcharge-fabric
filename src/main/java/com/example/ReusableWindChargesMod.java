package com.example;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ReusableWindChargesMod implements ModInitializer {
    public static final String MOD_ID = "reusable_wind_charges";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("Reusable Wind Charges initialized!");
    }
}
