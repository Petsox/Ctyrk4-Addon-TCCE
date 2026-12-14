package cz.ctyrkaten.train.dev;

import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cz.ctyrkaten.train.common.library.Ctyrk4EnumTrains;
import cz.ctyrkaten.train.common.spec.TrainSpec;
import io.netty.buffer.ByteBuf;

/** Changes something about a kind of train. Sent by the tuner to the server, which passes it on to all clients. */
public abstract class TrainChange implements IMessage {

    private int train;

    protected TrainChange() {
    }

    protected TrainChange(Ctyrk4EnumTrains train) {
        this.train = train.ordinal();
    }

    @Override
    public void toBytes(ByteBuf buffer) {
        buffer.writeShort(train);
    }

    @Override
    public void fromBytes(ByteBuf buffer) {
        train = buffer.readShort();
    }

    /** False when the message makes no sense, for example from a client with other trains. */
    public final boolean apply() {
        return train >= 0 && train < Ctyrk4EnumTrains.values().length && applyTo(getSpec());
    }

    protected abstract boolean applyTo(TrainSpec spec);

    public final TrainSpec getSpec() {
        return Ctyrk4EnumTrains.values()[train].getSpec();
    }

    static boolean isFinite(double value) {
        return !Double.isNaN(value) && !Double.isInfinite(value);
    }
}
