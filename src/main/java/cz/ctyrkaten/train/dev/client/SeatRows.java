package cz.ctyrkaten.train.dev.client;

import cz.ctyrkaten.train.common.library.Ctyrk4EnumTrains;
import cz.ctyrkaten.train.common.spec.ParamSet;
import cz.ctyrkaten.train.common.spec.SeatPlan;
import cz.ctyrkaten.train.common.spec.TrainParam;
import cz.ctyrkaten.train.common.spec.TrainSpec;
import cz.ctyrkaten.train.dev.DevTools;
import cz.ctyrkaten.train.dev.SeatsMessage;
import cz.ctyrkaten.train.dev.TuneMessage;
import train.common.api.EntityRollingStock;

import java.util.ArrayList;
import java.util.List;

/**
 * The seats tab, edits one seat at a time. In a locomotive the first one is the driver's, which is always there and
 * which the source has as the rider position. All others are in the {@link SeatPlan}.
 */
final class SeatRows {

    private static final double STEP = 0.05;
    private static final TrainParam[] DRIVER_AXES = {TrainParam.RIDER_FORWARD, TrainParam.RIDER_UP, TrainParam.RIDER_LEFT};
    private static final int UP = 1;
    /** Seat positions are at the feet, this makes the markers show at the chest. */
    private static final double MARKER_HEIGHT = 0.7;

    private final Ctyrk4EnumTrains train;
    private final TrainSpec spec;
    private final SeatPlan plan;
    /** Seats before the first passenger. */
    private final int drivers;
    private int selected;

    SeatRows(Ctyrk4EnumTrains train, boolean hasDriver) {
        this.train = train;
        spec = train.getSpec();
        plan = spec.getSeatPlan();
        drivers = hasDriver ? 1 : 0;
    }

    List<TunerRow> create() {
        List<TunerRow> rows = new ArrayList<TunerRow>();
        selected = Math.max(0, Math.min(selected, count() - 1));
        if (count() > 0) {
            rows.add(new SelectionRow());
            rows.add(new CoordinateRow("forward", 0));
            rows.add(new CoordinateRow("up", UP));
            rows.add(new CoordinateRow("left", 2));
            if (!isDriver()) rows.add(new AllUpRow());
        }
        rows.add(new ActionRow("[add seat]") {
            @Override
            void click() {
                double[] seat = count() == 0 ? TrainSpec.at(0, 0, 0) : position(selected);
                add(TrainSpec.at(seat[0] + (isDriver() ? -1 : 1), seat[UP], seat[2]));
            }
        });
        if (count() > 0) {
            rows.add(new ActionRow("[add across the aisle]") {
                @Override
                void click() {
                    double[] seat = position(selected);
                    add(TrainSpec.at(seat[0], seat[UP], -seat[2]));
                }
            });
        }
        if (count() > 0 && !isDriver()) {
            rows.add(new ActionRow("[remove seat]") {
                @Override
                void click() {
                    List<double[]> seats = copySeats();
                    seats.remove(selected - drivers);
                    change(seats);
                }
            });
        }
        if (plan.getListed() != null) {
            rows.add(new ActionRow("[automatic seats]") {
                @Override
                void click() {
                    change(null);
                }
            });
        }
        return rows;
    }

    /** Passenger seats only, the driver's position is reverted along with the other constants of the train. */
    void revert() {
        if (plan.isChanged()) change(plan.getSourceListed());
    }

    private int count() {
        return drivers + plan.getSeats().size();
    }

    private boolean isDriver() {
        return selected < drivers;
    }

    private double[] position(int seat) {
        if (seat >= drivers) return plan.getSeats().get(seat - drivers);
        return TrainSpec.at(spec.get(DRIVER_AXES[0]), spec.get(DRIVER_AXES[UP]), spec.get(DRIVER_AXES[2]));
    }

    private void move(int axis, double value) {
        if (isDriver()) {
            moveDriver(axis, value);
            return;
        }
        List<double[]> seats = copySeats();
        seats.get(selected - drivers)[axis] = value;
        change(seats);
    }

    private void moveDriver(int axis, double value) {
        spec.set(DRIVER_AXES[axis], value);
        DevTools.NETWORK.sendToServer(new TuneMessage(train, DRIVER_AXES[axis], value));
    }

    private void add(double[] seat) {
        List<double[]> seats = copySeats();
        seats.add(seat);
        change(seats);
        selected = count() - 1;
    }

    private void change(List<double[]> seats) {
        plan.setListed(seats);
        DevTools.NETWORK.sendToServer(new SeatsMessage(train, plan.getListed()));
    }

    private List<double[]> copySeats() {
        List<double[]> seats = new ArrayList<double[]>();
        for (double[] seat : plan.getSeats()) {
            seats.add(seat.clone());
        }
        return seats;
    }

    /** Green for the selected seat, red for the others. */
    void preview(EntityRollingStock entity) {
        for (int i = 0; i < count(); i++) {
            double[] position = entity.getSeatWorldPosition(i);
            if (position == null) continue;
            entity.worldObj.spawnParticle(i == selected ? "happyVillager" : "reddust",
                    position[0], position[1] + MARKER_HEIGHT, position[2], 0, 0, 0);
        }
    }

    private class SelectionRow extends TunerRow {
        @Override
        String label() {
            return "seat";
        }

        @Override
        String text() {
            if (isDriver()) return "driver";
            return (selected - drivers + 1) + " of " + plan.getSeats().size();
        }

        @Override
        boolean isChanged() {
            return !isDriver() && plan.isChanged();
        }

        @Override
        void step(int direction, double scale) {
            selected = (selected + direction + count()) % count();
        }

        @Override
        void type(String text) {
            boolean driver = drivers > 0 && text.trim().equalsIgnoreCase("driver");
            selected = driver ? 0 : (int) parse(text.trim().split(" ")[0]) - 1 + drivers;
        }

        @Override
        void revert() {
            if (!isDriver()) SeatRows.this.revert();
        }
    }

    private class CoordinateRow extends TunerRow {
        private final String label;
        private final int axis;

        CoordinateRow(String label, int axis) {
            this.label = label;
            this.axis = axis;
        }

        @Override
        String label() {
            return label;
        }

        @Override
        String text() {
            return ParamSet.format(position(selected)[axis]);
        }

        @Override
        boolean isChanged() {
            return isDriver() && spec.isChanged(DRIVER_AXES[axis]);
        }

        @Override
        void step(int direction, double scale) {
            move(axis, position(selected)[axis] + direction * STEP * scale);
        }

        @Override
        void type(String text) {
            move(axis, parse(text));
        }

        @Override
        void revert() {
            if (isDriver()) moveDriver(axis, spec.getSource(DRIVER_AXES[axis]));
        }
    }

    /** Moves all passenger seats by as much as it moves the selected one. */
    private class AllUpRow extends CoordinateRow {
        AllUpRow() {
            super("up, all seats", UP);
        }

        @Override
        void step(int direction, double scale) {
            moveAll(direction * STEP * scale);
        }

        @Override
        void type(String text) {
            moveAll(parse(text) - position(selected)[UP]);
        }

        private void moveAll(double by) {
            List<double[]> seats = copySeats();
            for (double[] seat : seats) {
                seat[UP] += by;
            }
            change(seats);
        }
    }
}
