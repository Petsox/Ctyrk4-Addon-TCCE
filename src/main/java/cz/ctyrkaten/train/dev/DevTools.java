package cz.ctyrkaten.train.dev;

import cpw.mods.fml.common.FMLCommonHandler;
import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.common.gameevent.TickEvent;
import cpw.mods.fml.common.network.NetworkRegistry;
import cpw.mods.fml.common.network.simpleimpl.SimpleNetworkWrapper;
import cpw.mods.fml.relauncher.Side;
import net.minecraft.launchwrapper.Launch;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.World;

import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

/**
 * In-game tuning of the constants in Ctyrk4EnumTrains and Ctyrk4RenderEnum. Only registered in a development
 * environment, players never get any of it.
 */
public final class DevTools {

    public static final SimpleNetworkWrapper NETWORK = NetworkRegistry.INSTANCE.newSimpleChannel("tc_4ka_dev");

    /** Messages arrive on the network thread and wait here for the server's own one. */
    private static final Queue<TuneMessage> QUEUE = new ConcurrentLinkedQueue<TuneMessage>();

    private DevTools() {
    }

    public static boolean isDevEnvironment() {
        return Boolean.TRUE.equals(Launch.blackboard.get("fml.deobfuscatedEnvironment"));
    }

    public static void register() {
        NETWORK.registerMessage(TuneMessage.ServerHandler.class, TuneMessage.class, 0, Side.SERVER);
        NETWORK.registerMessage(TuneMessage.ClientHandler.class, TuneMessage.class, 1, Side.CLIENT);
        FMLCommonHandler.instance().bus().register(new DevTools());
    }

    static void enqueue(TuneMessage message) {
        QUEUE.add(message);
    }

    @SubscribeEvent
    public void onServerTick(TickEvent.ServerTickEvent event) {
        if (event.phase != TickEvent.Phase.START) return;
        TuneMessage message;
        while ((message = QUEUE.poll()) != null) {
            if (!message.apply()) continue;
            for (World world : MinecraftServer.getServer().worldServers) {
                LiveTrains.refresh(world, message.getSpec());
            }
            NETWORK.sendToAll(message);
        }
    }
}
