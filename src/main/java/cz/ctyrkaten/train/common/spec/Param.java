package cz.ctyrkaten.train.common.spec;

/**
 * One tunable number of a spec. Implemented by enums so a spec can list its parameters.
 * <p>
 * {@link #call()} is the name of the builder method the value is written with in the enum source, for example
 * {@code rider} in {@code .rider(5.5, -0.1)}. Parameters sharing a call are its arguments, in enum order.
 * The in-game tuner relies on this to write changed values back to the source file.
 */
public interface Param {

    /** Name shown in the tuner. */
    String label();

    String call();

    /** Amount one scroll tick or button press changes the value by. */
    double step();

    boolean isInteger();

    /** True when Traincraft only reads the value while the entity is being created. */
    boolean needsRespawn();
}
