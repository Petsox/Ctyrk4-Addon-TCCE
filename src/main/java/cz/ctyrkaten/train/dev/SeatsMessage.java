package cz.ctyrkaten.train.dev;

import cz.ctyrkaten.train.common.library.Ctyrk4EnumTrains;
import cz.ctyrkaten.train.common.spec.TrainSpec;
import io.netty.buffer.ByteBuf;

import java.util.ArrayList;
import java.util.List;

/** Replaces the passenger seats. */
public class SeatsMessage extends TrainChange {

    private static final int AUTOMATIC = -1;

    private List<double[]> seats;

    public SeatsMessage() {
    }

    /** @param seats null for the automatic rows */
    public SeatsMessage(Ctyrk4EnumTrains train, List<double[]> seats) {
        super(train);
        this.seats = seats;
    }

    @Override
    public void toBytes(ByteBuf buffer) {
        super.toBytes(buffer);
        buffer.writeShort(seats == null ? AUTOMATIC : seats.size());
        if (seats == null) return;
        for (double[] seat : seats) {
            for (double coordinate : seat) {
                buffer.writeDouble(coordinate);
            }
        }
    }

    @Override
    public void fromBytes(ByteBuf buffer) {
        super.fromBytes(buffer);
        int count = buffer.readShort();
        seats = count == AUTOMATIC ? null : new ArrayList<double[]>();
        for (int i = 0; i < count; i++) {
            seats.add(TrainSpec.at(buffer.readDouble(), buffer.readDouble(), buffer.readDouble()));
        }
    }

    @Override
    protected boolean applyTo(TrainSpec spec) {
        if (seats != null) {
            for (double[] seat : seats) {
                for (double coordinate : seat) {
                    if (!isFinite(coordinate)) return false;
                }
            }
        }
        spec.getSeatPlan().setListed(seats);
        return true;
    }
}
