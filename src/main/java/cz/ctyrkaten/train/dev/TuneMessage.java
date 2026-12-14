package cz.ctyrkaten.train.dev;

import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import cz.ctyrkaten.train.common.Ctyrk4_Addon_TCCE;
import cz.ctyrkaten.train.common.library.Ctyrk4EnumTrains;
import cz.ctyrkaten.train.common.spec.TrainParam;
import cz.ctyrkaten.train.common.spec.TrainSpec;
import io.netty.buffer.ByteBuf;

/** Sets one constant of one train. Sent by the tuner to the server, which passes it on to all clients. */
public class TuneMessage implements IMessage {

    private int train;
    private int param;
    private double value;

    public TuneMessage() {
    }

    public TuneMessage(Ctyrk4EnumTrains train, TrainParam param, double value) {
        this.train = train.ordinal();
        this.param = param.ordinal();
        this.value = value;
    }

    @Override
    public void toBytes(ByteBuf buffer) {
        buffer.writeShort(train);
        buffer.writeByte(param);
        buffer.writeDouble(value);
    }

    @Override
    public void fromBytes(ByteBuf buffer) {
        train = buffer.readShort();
        param = buffer.readByte();
        value = buffer.readDouble();
    }

    /** False when the message makes no sense, for example from a client with other trains. */
    public boolean apply() {
        boolean valid = train >= 0 && train < Ctyrk4EnumTrains.values().length
                && param >= 0 && param < TrainParam.values().length
                && !Double.isNaN(value) && !Double.isInfinite(value);
        if (valid) getSpec().set(TrainParam.values()[param], value);
        return valid;
    }

    public TrainSpec getSpec() {
        return Ctyrk4EnumTrains.values()[train].getSpec();
    }

    public static class ServerHandler implements IMessageHandler<TuneMessage, IMessage> {
        @Override
        public IMessage onMessage(TuneMessage message, MessageContext context) {
            DevTools.enqueue(message);
            return null;
        }
    }

    public static class ClientHandler implements IMessageHandler<TuneMessage, IMessage> {
        @Override
        public IMessage onMessage(TuneMessage message, MessageContext context) {
            Ctyrk4_Addon_TCCE.proxy.enqueueTuning(message);
            return null;
        }
    }
}
