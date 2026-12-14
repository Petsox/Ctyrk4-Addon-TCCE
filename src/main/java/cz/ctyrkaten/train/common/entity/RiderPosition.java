package cz.ctyrkaten.train.common.entity;

import cz.ctyrkaten.train.common.library.Ctyrk4EnumTrains;
import cz.ctyrkaten.train.common.spec.TrainParam;
import cz.ctyrkaten.train.common.spec.TrainSpec;
import train.common.api.EntityRollingStock;
import train.common.api.Locomotive;
import train.common.core.util.TraincraftUtil;

public final class RiderPosition {

    private RiderPosition() {
    }

    public static void update(EntityRollingStock train) {
        if (train.riddenByEntity == null) return;
        TrainSpec spec = Ctyrk4EnumTrains.specOf(train);
        double forward = spec.get(TrainParam.RIDER_FORWARD);
        double up = spec.get(TrainParam.RIDER_UP);

        // Traincraft assumes only locomotives have a second bogie. With one, the client yaw is a quarter turn
        // off from what it expects of a wagon.
        boolean wagonWithBogie = train.bogieLoco != null && !(train instanceof Locomotive);
        if (wagonWithBogie && !train.side.isServer()) {
            float yaw = train.renderYaw;
            train.renderYaw = yaw - 90;
            TraincraftUtil.updateRider(train, forward, up);
            train.renderYaw = yaw;
        } else {
            TraincraftUtil.updateRider(train, forward, up);
        }
    }
}
