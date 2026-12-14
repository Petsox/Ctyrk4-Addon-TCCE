package cz.ctyrkaten.train.dev.client;

import cz.ctyrkaten.train.common.library.Ctyrk4EnumTrains;
import cz.ctyrkaten.train.common.spec.ParamSet;
import cz.ctyrkaten.train.common.spec.SeatPlan;
import cz.ctyrkaten.train.common.spec.TrainSpec;
import cz.ctyrkaten.train.dev.DevTools;
import cz.ctyrkaten.train.dev.SeatsMessage;
import train.common.api.EntityRollingStock;
import train.common.api.Locomotive;

import java.util.ArrayList;
import java.util.List;

/** The seats tab. Edits one passenger seat at a time, the driver's is on the train tab. */
final class SeatRows {

    private static final double STEP = 0.05;
    private static final int UP = 1;
    /** Seat positions are at the feet, this makes the markers show at the chest. */
    private static final double MARKER_HEIGHT = 0.7;

    private final Ctyrk4EnumTrains train;
    private final SeatPlan plan;
    private int selected;

    SeatRows(Ctyrk4EnumTrains train) {
        this.train = train;
        plan = train.getSpec().getSeatPlan();
    }

    List<TunerRow> create() {
        List<TunerRow> rows = new ArrayList<TunerRow>();
        int count = plan.getSeats().size();
        selected = Math.max(0, Math.min(selected, count - 1));
        if (count > 0) {
            rows.add(new SelectionRow());
            rows.add(new CoordinateRow("forward", 0));
            rows.add(new CoordinateRow("up", UP));
            rows.add(new CoordinateRow("left", 2));
            rows.add(new AllUpRow());
        }
        rows.add(new ActionRow("[add seat]") {
            @Override
            void click() {
                List<double[]> seats = copySeats();
                seats.add(seats.isEmpty() ? TrainSpec.at(0, 0, 0) : moved(seats.get(selected), 1));
                selected = seats.size() - 1;
                change(seats);
            }
        });
        if (count > 0) {
            rows.add(new ActionRow("[add across the aisle]") {
                @Override
                void click() {
                    List<double[]> seats = copySeats();
                    double[] seat = seats.get(selected);
                    seats.add(TrainSpec.at(seat[0], seat[UP], -seat[2]));
                    selected = seats.size() - 1;
                    change(seats);
                }
            });
            rows.add(new ActionRow("[remove seat]") {
                @Override
                void click() {
                    List<double[]> seats = copySeats();
                    seats.remove(selected);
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

    void revert() {
        if (plan.isChanged()) change(plan.getSourceListed());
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

    private static double[] moved(double[] seat, double forward) {
        return TrainSpec.at(seat[0] + forward, seat[UP], seat[2]);
    }

    /** Green for the selected seat, red for the others. */
    void preview(EntityRollingStock entity) {
        int firstPassenger = entity instanceof Locomotive ? 1 : 0;
        for (int i = 0; i < plan.getSeats().size(); i++) {
            double[] position = entity.getSeatWorldPosition(firstPassenger + i);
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
            return (selected + 1) + " of " + plan.getSeats().size();
        }

        @Override
        boolean isChanged() {
            return plan.isChanged();
        }

        @Override
        void step(int direction, double scale) {
            int count = plan.getSeats().size();
            selected = (selected + direction + count) % count;
        }

        @Override
        void type(String text) {
            selected = (int) parse(text.split(" ")[0]) - 1;
        }

        @Override
        void revert() {
            SeatRows.this.revert();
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
            return ParamSet.format(plan.getSeats().get(selected)[axis]);
        }

        @Override
        void step(int direction, double scale) {
            set(plan.getSeats().get(selected)[axis] + direction * STEP * scale);
        }

        @Override
        void type(String text) {
            set(parse(text));
        }

        private void set(double value) {
            List<double[]> seats = copySeats();
            seats.get(selected)[axis] = value;
            change(seats);
        }
    }

    /** Moves all seats by as much as it moves the selected one. */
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
            moveAll(parse(text) - plan.getSeats().get(selected)[UP]);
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
