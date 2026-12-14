package cz.ctyrkaten.train.common.spec;

import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/**
 * Numeric values of one train, addressed by {@link Param}. Remembers what the source code says, so the
 * in-game tuner can show, save and revert changes.
 */
public abstract class ParamSet<P extends Enum<P> & Param> {

    private final P[] params;
    private final double[] values;
    private final double[] sourceValues;

    protected ParamSet(Class<P> type) {
        params = type.getEnumConstants();
        values = new double[params.length];
        sourceValues = new double[params.length];
    }

    /** Used by the builder methods, the value counts as coming from source. */
    protected final void define(P param, double value) {
        values[param.ordinal()] = value;
        sourceValues[param.ordinal()] = value;
        onChanged();
    }

    /** Called after any value changes, for subclasses that cache derived values. */
    protected void onChanged() {
    }

    public final P[] params() {
        return params.clone();
    }

    public final double get(P param) {
        return values[param.ordinal()];
    }

    public final int getInt(P param) {
        return (int) get(param);
    }

    public final double getSource(P param) {
        return sourceValues[param.ordinal()];
    }

    public final void set(P param, double value) {
        values[param.ordinal()] = param.isInteger() ? Math.rint(value) : value;
        onChanged();
    }

    public final boolean isChanged(P param) {
        return get(param) != getSource(param);
    }

    /**
     * Builder calls that differ from source, as the name of the method and its new text including the dot.
     * An empty text means the call is not needed any more.
     */
    public Map<String, String> changedCalls() {
        Map<String, String> calls = new LinkedHashMap<String, String>();
        for (P param : params) {
            if (isChanged(param)) calls.put(param.call(), toSource(param.call()));
        }
        return calls;
    }

    /** Accepts the current values as the ones in source. */
    public void markSaved() {
        System.arraycopy(values, 0, sourceValues, 0, values.length);
    }

    private String toSource(String call) {
        StringBuilder args = new StringBuilder();
        for (P param : params) {
            if (!param.call().equals(call)) continue;
            if (args.length() > 0) args.append(", ");
            args.append(format(get(param)));
        }
        return "." + call + "(" + args + ")";
    }

    /** Shortest form with at most four decimals: 4, -0.1, 0.965. */
    public static String format(double value) {
        String text = String.format(Locale.ROOT, "%.4f", value).replaceAll("0+$", "").replaceAll("\\.$", "");
        return text.equals("-0") ? "0" : text;
    }
}
