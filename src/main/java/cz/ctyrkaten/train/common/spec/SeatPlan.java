package cz.ctyrkaten.train.common.spec;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/** Passenger seats of a train, either listed one by one or laid out in rows along the body. */
public final class SeatPlan {

    private static final double ROW_SPACING = 1;
    /** Any further and shoulders stick out of the walls. */
    private static final double AISLE_OFFSET = 0.3;
    /** How far from the coupling point of a wagon its first row is. */
    private static final double END_CLEARANCE = 1.2;
    private static final int SEATS_PER_LINE = 4;

    private final TrainSpec spec;
    private boolean hasRows;
    /** Null until someone lists them. Only ever replaced as a whole, client and server both read it. */
    private volatile List<double[]> listed;
    private List<double[]> sourceListed;

    SeatPlan(TrainSpec spec) {
        this.spec = spec;
    }

    void fillWithRows() {
        hasRows = true;
    }

    void define(double[]... seats) {
        setListed(Arrays.asList(seats));
        markSaved();
    }

    /** Each one as forward, up, left. Not to be modified. */
    public List<double[]> getSeats() {
        List<double[]> seats = listed;
        if (seats != null) return seats;
        return hasRows ? createRows() : Collections.<double[]>emptyList();
    }

    /** Null when the seats are laid out in rows. */
    public List<double[]> getListed() {
        return listed;
    }

    /** @param seats null to lay them out in rows again */
    public void setListed(List<double[]> seats) {
        if (seats == null) {
            listed = null;
            return;
        }
        List<double[]> copy = new ArrayList<double[]>();
        for (double[] seat : seats) {
            copy.add(seat.clone());
        }
        listed = Collections.unmodifiableList(copy);
    }

    public List<double[]> getSourceListed() {
        return sourceListed;
    }

    public boolean isChanged() {
        return !toSource(listed).equals(toSource(sourceListed));
    }

    void markSaved() {
        sourceListed = listed;
    }

    String toSource() {
        return toSource(listed);
    }

    /** One seat on each side of the aisle, the rows centered on the body. */
    private List<double[]> createRows() {
        double bogie = spec.get(TrainParam.BOGIE);
        double center = -bogie / 2;
        double halfLength = bogie != 0 ? Math.abs(bogie) / 2 : spec.get(TrainParam.COUPLING) - END_CLEARANCE;
        int count = 1 + (int) Math.max(0, 2 * halfLength / ROW_SPACING);
        double first = center - (count - 1) * ROW_SPACING / 2;
        double up = spec.get(TrainParam.RIDER_UP);

        List<double[]> rows = new ArrayList<double[]>();
        for (int row = 0; row < count; row++) {
            rows.add(TrainSpec.at(first + row * ROW_SPACING, up, AISLE_OFFSET));
            rows.add(TrainSpec.at(first + row * ROW_SPACING, up, -AISLE_OFFSET));
        }
        return rows;
    }

    private static String toSource(List<double[]> seats) {
        if (seats == null) return "";
        StringBuilder text = new StringBuilder(".seats(");
        for (int i = 0; i < seats.size(); i++) {
            double[] seat = seats.get(i);
            if (i > 0) text.append(i % SEATS_PER_LINE == 0 ? ",\n                    " : ", ");
            text.append("at(").append(ParamSet.format(seat[0])).append(", ").append(ParamSet.format(seat[1]))
                    .append(", ").append(ParamSet.format(seat[2])).append(")");
        }
        return text.append(")").toString();
    }
}
