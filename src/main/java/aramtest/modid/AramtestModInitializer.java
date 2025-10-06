package aramtest.modid;
import aramtest.modid.events.ModEvents;
import net.fabricmc.api.ModInitializer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;




public class AramtestModInitializer implements ModInitializer {
    public static final String MOD_ID = "aramtest-mod";
    // This logger is used to write text to the console and the log file.
    // It is considered best practice to use your mod id as the logger's name.
    // That way, it's clear which mod wrote info, warnings, and errors.
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);


    @Override
    public void onInitialize() {
        // This code runs as soon as Minecraft is in a mod-load-ready state.
        // However, some things (like resources) may still be uninitialized.
        ModSounds.registerSounds();
        LOGGER.info("Events registered");
        //注册物品
        AramModItems.registerItems();
        LOGGER.info("Items registered");
        //注册事件处理器
        ModEvents.registerEvents();
        LOGGER.info("Events registered");
        AramModItems.initialize();

    }


}