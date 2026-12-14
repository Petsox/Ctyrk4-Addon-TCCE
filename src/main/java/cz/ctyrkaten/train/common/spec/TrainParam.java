package cz.ctyrkaten.train.common.spec;

/** Physical constants of a train. See the builder methods of {@link TrainSpec} for units. */
public enum TrainParam implements Param {
    POWER("power", "power", 10, true, false),
    MAX_SPEED("max speed", "maxSpeed", 1, true, false),
    MASS("mass", "mass", 0.1, false, false),
    ACCEL("accel", "accel", 0.01, false, false),
    BRAKE("brake", "brake", 0.001, false, false),
    FUEL_USE("fuel use", "fuelUse", 1, true, false),
    WATER_USE("water use", "waterUse", 1, true, false),
    HEATING("heating", "heating", 10, true, false),
    TANK("tank", "tank", 500, true, true),
    CARGO("cargo slots", "cargo", 9, true, true),
    BOGIE("bogie", "bogie", 0.05, false, false),
    COUPLING("coupling", "coupling", 0.05, false, false),
    RIDER_FORWARD("rider forward", "rider", 0.05, false, false),
    RIDER_UP("rider up", "rider", 0.05, false, false),
    RIDER_LEFT("rider left", "rider", 0.05, false, false);

    private final String label;
    private final String call;
    private final double step;
    private final boolean integer;
    private final boolean needsRespawn;

    TrainParam(String label, String call, double step, boolean integer, boolean needsRespawn) {
        this.label = label;
        this.call = call;
        this.step = step;
        this.integer = integer;
        this.needsRespawn = needsRespawn;
    }

    @Override
    public String label() {
        return label;
    }

    @Override
    public String call() {
        return call;
    }

    @Override
    public double step() {
        return step;
    }

    @Override
    public boolean isInteger() {
        return integer;
    }

    @Override
    public boolean needsRespawn() {
        return needsRespawn;
    }
}
