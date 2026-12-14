package cz.ctyrkaten.train.dev;

import cpw.mods.fml.common.FMLCommonHandler;
import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.common.gameevent.TickEvent;
import cpw.mods.fml.common.network.NetworkRegistry;
import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import cpw.mods.fml.common.network.simpleimpl.SimpleNetworkWrapper;
import cpw.mods.fml.relauncher.Side;
import cz.ctyrkaten.train.common.Ctyrk4_Addon_FoxTC;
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
    private static final Queue<TrainChange> QUEUE = new ConcurrentLinkedQueue<TrainChange>();

    private DevTools() {
    }

    public static boolean isDevEnvironment() {
        return Boolean.TRUE.equals(Launch.blackboard.get("fml.deobfuscatedEnvironment"));
    }

    public static void register() {
        NETWORK.registerMessage(TuneHandler.class, TuneMessage.class, 0, Side.SERVER);
        NETWORK.registerMessage(TuneHandler.class, TuneMessage.class, 0, Side.CLIENT);
        NETWORK.registerMessage(SeatsHandler.class, SeatsMessage.class, 1, Side.SERVER);
        NETWORK.registerMessage(SeatsHandler.class, SeatsMessage.class, 1, Side.CLIENT);
        FMLCommonHandler.instance().bus().register(new DevTools());
    }

    /** Forge registers handlers by class name, so every message needs one of its own. */
    public static class TuneHandler extends Handler<TuneMessage> {
    }

    public static class SeatsHandler extends Handler<SeatsMessage> {
    }

    private abstract static class Handler<M extends TrainChange> implements IMessageHandler<M, IMessage> {
        @Override
        public IMessage onMessage(M message, MessageContext context) {
            if (context.side == Side.SERVER) {
                QUEUE.add(message);
            } else {
                Ctyrk4_Addon_FoxTC.proxy.enqueueChange(message);
            }
            return null;
        }
    }

    @SubscribeEvent
    public void onServerTick(TickEvent.ServerTickEvent event) {
        if (event.phase != TickEvent.Phase.START) return;
        TrainChange change;
        while ((change = QUEUE.poll()) != null) {
            if (!change.apply()) continue;
            for (World world : MinecraftServer.getServer().worldServers) {
                LiveTrains.refresh(world, change.getSpec());
            }
            NETWORK.sendToAll(change);
        }
    }
}
