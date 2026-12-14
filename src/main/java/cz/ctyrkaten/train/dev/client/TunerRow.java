package cz.ctyrkaten.train.dev.client;

/** One line of the tuner. */
abstract class TunerRow {

    abstract String label();

    /** Null when the row has no value, only a label to click. */
    abstract String text();

    boolean isChanged() {
        return false;
    }

    /**
     * @param direction 1 or -1
     * @param scale     how much bigger than usual the step should be
     */
    void step(int direction, double scale) {
    }

    /** @throws NumberFormatException when the text does not fit the value */
    void type(String text) {
    }

    void revert() {
    }

    /** For rows without a value. */
    void click() {
    }

    String hint() {
        return null;
    }

    static double parse(String text) {
        double value = Double.parseDouble(text.trim().replace(',', '.'));
        if (Double.isNaN(value) || Double.isInfinite(value)) throw new NumberFormatException(text);
        return value;
    }
}
