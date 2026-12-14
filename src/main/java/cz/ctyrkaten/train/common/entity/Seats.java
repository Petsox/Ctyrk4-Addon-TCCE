package cz.ctyrkaten.train.common.entity;

import cz.ctyrkaten.train.common.library.Ctyrk4EnumTrains;
import cz.ctyrkaten.train.common.spec.TrainParam;
import cz.ctyrkaten.train.common.spec.TrainSpec;
import train.common.api.EntityRollingStock;
import train.common.api.Locomotive;
import train.common.seats.SeatDefinition;
import train.common.seats.SeatRole;

import java.util.ArrayList;
import java.util.List;

/** Turns the seats of a spec into the form FoxTC wants them in. */
final class Seats {

    private Seats() {
    }

    static SeatDefinition[] of(EntityRollingStock train) {
        TrainSpec spec = Ctyrk4EnumTrains.specOf(train);
        List<SeatDefinition> seats = new ArrayList<>();
        if (train instanceof Locomotive) {
            seats.add(seat(spec, "driver", riderPosition(spec), SeatRole.DRIVER));
        }
        int number = 1;
        for (double[] position : spec.getSeatPlan().getSeats()) {
            seats.add(seat(spec, "passenger_" + number++, position, SeatRole.PASSENGER));
        }
        if (seats.isEmpty()) {
            seats.add(seat(spec, "passenger_1", riderPosition(spec), SeatRole.PASSENGER));
        }
        return seats.toArray(new SeatDefinition[0]);
    }

    private static double[] riderPosition(TrainSpec spec) {
        return TrainSpec.at(spec.get(TrainParam.RIDER_FORWARD), spec.get(TrainParam.RIDER_UP),
                spec.get(TrainParam.RIDER_LEFT));
    }

    /** FoxTC measures from the second bogie, the constants of this pack from the entity itself. */
    private static SeatDefinition seat(TrainSpec spec, String id, double[] position, SeatRole role) {
        float forward = (float) (position[0] + spec.get(TrainParam.BOGIE));
        return new SeatDefinition(id, forward, (float) position[1], (float) position[2], role);
    }
}
