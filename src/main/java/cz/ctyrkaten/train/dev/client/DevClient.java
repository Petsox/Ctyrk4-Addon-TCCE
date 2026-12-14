package cz.ctyrkaten.train.dev.client;

import cpw.mods.fml.client.registry.ClientRegistry;
import cpw.mods.fml.common.FMLCommonHandler;
import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.common.gameevent.InputEvent;
import cpw.mods.fml.common.gameevent.TickEvent;
import cz.ctyrkaten.train.common.library.Ctyrk4EnumTrains;
import cz.ctyrkaten.train.dev.LiveTrains;
import cz.ctyrkaten.train.dev.TuneMessage;
import net.minecraft.client.Minecraft;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.entity.Entity;
import net.minecraft.util.ChatComponentText;
import org.lwjgl.input.Keyboard;
import train.common.api.EntityBogie;
import train.common.api.EntityRollingStock;

import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

/** Opens the tuner and applies what the server sends back. */
public final class DevClient {

    private static final double SEARCH_RADIUS = 16;
    private static final KeyBinding OPEN_TUNER = new KeyBinding("Tune train constants", Keyboard.KEY_F9, "Ctyrk4 dev tools");

    private static final Queue<TuneMessage> QUEUE = new ConcurrentLinkedQueue<TuneMessage>();

    private DevClient() {
    }

    public static void register() {
        ClientRegistry.registerKeyBinding(OPEN_TUNER);
        FMLCommonHandler.instance().bus().register(new DevClient());
    }

    public static void enqueue(TuneMessage message) {
        QUEUE.add(message);
    }

    @SubscribeEvent
    public void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.START) return;
        TuneMessage message;
        while ((message = QUEUE.poll()) != null) {
            if (message.apply()) {
                LiveTrains.refresh(Minecraft.getMinecraft().theWorld, message.getSpec());
            }
        }
    }

    @SubscribeEvent
    public void onKey(InputEvent.KeyInputEvent event) {
        if (!OPEN_TUNER.isPressed()) return;
        Minecraft minecraft = Minecraft.getMinecraft();
        EntityRollingStock train = findTrain(minecraft);
        if (train == null) {
            minecraft.thePlayer.addChatMessage(new ChatComponentText("No Ctyrk4 train nearby to tune"));
            return;
        }
        minecraft.displayGuiScreen(new GuiTrainTuner(trainOf(train), train));
    }

    /** The train ridden, else the one looked at, else the nearest one. */
    private static EntityRollingStock findTrain(Minecraft minecraft) {
        EntityRollingStock train = asOurs(minecraft.thePlayer.ridingEntity);
        if (train == null && minecraft.objectMouseOver != null) {
            train = asOurs(minecraft.objectMouseOver.entityHit);
        }
        if (train != null) return train;

        double nearest = SEARCH_RADIUS * SEARCH_RADIUS;
        for (Object entity : minecraft.theWorld.loadedEntityList) {
            EntityRollingStock candidate = asOurs((Entity) entity);
            if (candidate == null) continue;
            double distance = candidate.getDistanceSqToEntity(minecraft.thePlayer);
            if (distance < nearest) {
                nearest = distance;
                train = candidate;
            }
        }
        return train;
    }

    private static EntityRollingStock asOurs(Entity entity) {
        if (entity instanceof EntityBogie) entity = ((EntityBogie) entity).entityMainTrain;
        if (!(entity instanceof EntityRollingStock)) return null;
        EntityRollingStock train = (EntityRollingStock) entity;
        return Ctyrk4EnumTrains.specOf(train) == null ? null : train;
    }

    private static Ctyrk4EnumTrains trainOf(EntityRollingStock entity) {
        for (Ctyrk4EnumTrains train : Ctyrk4EnumTrains.values()) {
            if (train.getSpec() == Ctyrk4EnumTrains.specOf(entity)) return train;
        }
        throw new IllegalArgumentException(entity.toString());
    }
}
