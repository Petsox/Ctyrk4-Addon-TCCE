package cz.ctyrkaten.train.client.render;

import cz.ctyrkaten.train.common.spec.ParamSet;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/** One kind of particles a locomotive gives off and the points they come from. */
public final class ParticleSpec {

    private final String call;
    private final ArrayList<double[]> points = new ArrayList<double[]>();
    private String type = "";
    private int amount;

    private String sourceType = "";
    private int sourceAmount;
    private double[][] sourcePoints = new double[0][];

    /** @param call builder method of {@link RenderSpec} that defines it */
    ParticleSpec(String call) {
        this.call = call;
    }

    void define(String type, int amount, double[]... points) {
        this.type = type;
        this.amount = amount;
        this.points.clear();
        for (double[] point : points) {
            this.points.add(point);
        }
        markSaved();
    }

    public boolean isEnabled() {
        return !type.isEmpty();
    }

    public String getType() {
        return type;
    }

    /** @param type empty for no particles at all */
    public void setType(String type) {
        this.type = type.replaceAll("[^A-Za-z0-9_]", "");
    }

    public int getAmount() {
        return amount;
    }

    /** The renderer draws random numbers up to ten times this, it must stay positive. */
    public void setAmount(int amount) {
        this.amount = Math.max(1, Math.min(50, amount));
    }

    /** Live list, each point is x, y, z. */
    public ArrayList<double[]> getPoints() {
        return points;
    }

    public boolean isChanged() {
        return !toSource().equals(toSource(sourceType, sourceAmount, Arrays.asList(sourcePoints)));
    }

    void markSaved() {
        sourceType = type;
        sourceAmount = amount;
        sourcePoints = new double[points.size()][];
        for (int i = 0; i < sourcePoints.length; i++) {
            sourcePoints[i] = points.get(i).clone();
        }
    }

    public void revert() {
        type = sourceType;
        amount = sourceAmount;
        points.clear();
        for (double[] point : sourcePoints) {
            points.add(point.clone());
        }
    }

    /** The builder call with its dot, empty when there are no particles. */
    String toSource() {
        return toSource(type, amount, points);
    }

    private String toSource(String type, int amount, List<double[]> points) {
        if (type.isEmpty()) return "";
        StringBuilder text = new StringBuilder("." + call + "(\"" + type + "\", " + amount);
        for (double[] point : points) {
            text.append(", at(").append(ParamSet.format(point[0])).append(", ").append(ParamSet.format(point[1]))
                    .append(", ").append(ParamSet.format(point[2])).append(")");
        }
        return text.append(")").toString();
    }
}
