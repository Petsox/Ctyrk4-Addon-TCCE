package cz.ctyrkaten.train.common;

import cpw.mods.fml.common.Mod;
import cpw.mods.fml.common.Mod.EventHandler;
import cpw.mods.fml.common.Mod.Instance;
import cpw.mods.fml.common.SidedProxy;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;
import cz.ctyrkaten.train.common.core.CommonProxy;
import cz.ctyrkaten.train.common.core.Ctyrk4CreativeTabTraincraftTrains;
import cz.ctyrkaten.train.common.library.Ctyrk4AddonInfo;
import cz.ctyrkaten.train.common.library.Ctyrk4Registry;
import cz.ctyrkaten.train.dev.DevTools;
import net.minecraft.creativetab.CreativeTabs;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Mod(modid = Ctyrk4AddonInfo.modID, name = Ctyrk4AddonInfo.modName, version = Ctyrk4AddonInfo.modVersion, dependencies = "required-after:tc")
public class Ctyrk4_Addon_TCCE {

    @Instance(Ctyrk4AddonInfo.modID)
    public static Ctyrk4_Addon_TCCE instance;

    @SidedProxy(clientSide = "cz.ctyrkaten.train.client.ClientProxy", serverSide = "cz.ctyrkaten.train.common.core.CommonProxy")
    public static CommonProxy proxy;

    public static final Logger log = LogManager.getLogger(Ctyrk4AddonInfo.modName);

    public static CreativeTabs tcAddonTab;

    @EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        tcAddonTab = new Ctyrk4CreativeTabTraincraftTrains("Ctyrk4 Addon for TrainCraft");

        Ctyrk4Registry.registerTrains();
        Ctyrk4Registry.registerSounds();
        proxy.registerRenderers();

        if (DevTools.isDevEnvironment()) {
            DevTools.register();
            proxy.registerDevTools();
        }
    }
}
