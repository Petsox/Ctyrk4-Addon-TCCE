package cz.ctyrkaten.train.common;

import cpw.mods.fml.common.Mod;
import cpw.mods.fml.common.Mod.EventHandler;
import cpw.mods.fml.common.Mod.Instance;
import cpw.mods.fml.common.SidedProxy;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;
import cz.ctyrkaten.train.common.core.CommonProxy;
import cz.ctyrkaten.train.common.core.Ctyrk4CreativeTabTraincraftTrains;
import cz.ctyrkaten.train.common.entity.BoardingDiagnostics;
import cz.ctyrkaten.train.common.library.Ctyrk4AddonInfo;
import cz.ctyrkaten.train.common.library.Ctyrk4Registry;
import cz.ctyrkaten.train.dev.DevTools;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraftforge.common.config.Configuration;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Mod(modid = Ctyrk4AddonInfo.modID, name = Ctyrk4AddonInfo.modName, version = Ctyrk4AddonInfo.modVersion, dependencies = "required-after:tc@[3.3.2.3,)")
public class Ctyrk4_Addon_FoxTC {

    @Instance(Ctyrk4AddonInfo.modID)
    public static Ctyrk4_Addon_FoxTC instance;

    @SidedProxy(clientSide = "cz.ctyrkaten.train.client.ClientProxy", serverSide = "cz.ctyrkaten.train.common.core.CommonProxy")
    public static CommonProxy proxy;

    public static final Logger log = LogManager.getLogger(Ctyrk4AddonInfo.modName);

    public static CreativeTabs tcAddonTab;

    @EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        Configuration config = new Configuration(event.getSuggestedConfigurationFile());
        BoardingDiagnostics.enabled = config.getBoolean("seatDiagnostics", "debug", false,
                "Write to the server log why players did or did not get a seat in this addon's trains.");
        if (config.hasChanged()) {
            config.save();
        }

        tcAddonTab = new Ctyrk4CreativeTabTraincraftTrains("Ctyrk4 Addon for FoxTC");

        Ctyrk4Registry.registerTrains();
        proxy.registerRenderers();

        if (DevTools.isDevEnvironment()) {
            DevTools.register();
            proxy.registerDevTools();
        }
    }
}
