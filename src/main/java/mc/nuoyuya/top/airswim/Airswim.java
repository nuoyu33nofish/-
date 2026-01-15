package mc.nuoyuya.top.airswim;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Airswim implements ModInitializer {
    public static final String MOD_ID = "airswim";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("Air Swim Mod Initialized!");
    }
}