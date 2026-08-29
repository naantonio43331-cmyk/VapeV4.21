package gg.vape;

import cpw.mods.fml.common.Mod;
import cpw.mods.fml.common.event.FMLInitializationEvent;
import cpw.mods.fml.common.event.FMLPostInitializationEvent;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;
import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.common.gameevent.TickEvent;
import gg.vape.runtime.NativeBridge;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Vape 4.21 - Forge 1.8.9 Mod Entry Point
 * This mod transforms the injection-based client into a Forge mod
 */
@Mod(
        modid = VapeForgeMod.MOD_ID,
        name = VapeForgeMod.MOD_NAME,
        version = VapeForgeMod.MOD_VERSION,
        mcversion = "1.8.9",
        acceptedMinecraftVersions = "[1.8.9]",
        dependencies = "required-after:Forge@[11.15.1.2318,)"
)
public class VapeForgeMod {

    public static final String MOD_ID = "vape";
    public static final String MOD_NAME = "Vape";
    public static final String MOD_VERSION = "4.21-forge-1.8.9";
    
    private static final Logger LOGGER = LogManager.getLogger(MOD_NAME);
    
    @Mod.Instance(MOD_ID)
    public static VapeForgeMod instance;

    private static boolean initialized = false;

    /**
     * Called during Forge's PreInitialization phase
     */
    @Mod.EventHandler
    public void onPreInit(FMLPreInitializationEvent event) {
        LOGGER.info("Vape 4.21 Forge Mod - PreInitialization");
        LOGGER.info("Loading for Minecraft 1.8.9 with Forge {}", event.getForgeVersion());
    }

    /**
     * Called during Forge's Initialization phase
     * This is where we initialize the Vape client
     */
    @Mod.EventHandler
    public void onInit(FMLInitializationEvent event) {
        LOGGER.info("Vape 4.21 Forge Mod - Initialization");
        
        try {
            // Set forgeAbsent to false since we're running on Forge
            NativeBridge.setForgeAbsent(false);
            
            // Initialize the Vape client
            // The NativeBridge.start() method will handle the initialization
            NativeBridge.start();
            
            initialized = true;
            LOGGER.info("Vape 4.21 successfully initialized on Forge 1.8.9");
        } catch (Throwable t) {
            LOGGER.error("Failed to initialize Vape 4.21", t);
            throw new RuntimeException("Failed to initialize Vape 4.21", t);
        }
    }

    /**
     * Called during Forge's PostInitialization phase
     */
    @Mod.EventHandler
    public void onPostInit(FMLPostInitializationEvent event) {
        LOGGER.info("Vape 4.21 Forge Mod - PostInitialization");
        
        if (initialized) {
            LOGGER.info("Vape 4.21 is ready to use!");
            LOGGER.info("Press Right Shift to open the ClickGUI (default keybind)");
        }
    }

    /**
     * Client tick handler for Forge event bus
     */
    @Mod.EventHandler
    @SubscribeEvent
    public void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase == TickEvent.Phase.END) {
            // Handle any tick-based updates if needed
        }
    }

    public static Logger getLogger() {
        return LOGGER;
    }

    public static boolean isInitialized() {
        return initialized;
    }
}
