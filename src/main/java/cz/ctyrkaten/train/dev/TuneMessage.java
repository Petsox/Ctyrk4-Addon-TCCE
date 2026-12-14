package cz.ctyrkaten.train.dev;

import cz.ctyrkaten.train.common.library.Ctyrk4EnumTrains;
import cz.ctyrkaten.train.common.spec.TrainParam;
import cz.ctyrkaten.train.common.spec.TrainSpec;
import io.netty.buffer.ByteBuf;

/** Sets one constant. */
public class TuneMessage extends TrainChange {

    private int param;
    private double value;

    public TuneMessage() {
    }

    public TuneMessage(Ctyrk4EnumTrains train, TrainParam param, double value) {
        super(train);
        this.param = param.ordinal();
        this.value = value;
    }

    @Override
    public void toBytes(ByteBuf buffer) {
        super.toBytes(buffer);
        buffer.writeByte(param);
        buffer.writeDouble(value);
    }

    @Override
    public void fromBytes(ByteBuf buffer) {
        super.fromBytes(buffer);
        param = buffer.readByte();
        value = buffer.readDouble();
    }

    @Override
    protected boolean applyTo(TrainSpec spec) {
        boolean valid = param >= 0 && param < TrainParam.values().length && isFinite(value);
        if (valid) spec.set(TrainParam.values()[param], value);
        return valid;
    }
}
