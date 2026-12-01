package malilib;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLLoadCompleteEvent;

import malilib.event.dispatch.InitializationDispatcherImpl;
import malilib.registry.Registry;

@Mod(
        modid = MaLiLibReference.MOD_ID,
        name = MaLiLibReference.MOD_NAME,
        version = MaLiLibReference.MOD_VERSION,
        guiFactory = "malilib.MaLiLibGuiFactory",
        clientSideOnly = true,
        acceptedMinecraftVersions = "1.12.2"
)
public class MaLiLib
{
    public static final Logger LOGGER = LogManager.getLogger(MaLiLibReference.MOD_ID);

    @Mod.EventHandler
    public void onLoadComplete(FMLLoadCompleteEvent event)
    {
        // Dispatch the init calls to all the registered handlers
        ((InitializationDispatcherImpl) Registry.INITIALIZATION_DISPATCHER).onGameInitDone();
    }

    public static boolean canShowCoordinates()
    {
        return MaLiLibConfigs.Generic.HIDE_ALL_COORDINATES.getBooleanValue() == false;
    }

    public static void debugLog(String str, Object... args)
    {
        if (MaLiLibConfigs.Debug.DEBUG_MESSAGES.getBooleanValue())
        {
            LOGGER.info(str, args);
        }
    }
}
