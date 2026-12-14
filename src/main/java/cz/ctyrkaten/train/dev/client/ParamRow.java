package cz.ctyrkaten.train.dev.client;

import cz.ctyrkaten.train.common.spec.Param;
import cz.ctyrkaten.train.common.spec.ParamSet;

/** A single number of a spec. */
class ParamRow<P extends Enum<P> & Param> extends TunerRow {

    final P param;
    private final ParamSet<P> values;

    ParamRow(ParamSet<P> values, P param) {
        this.values = values;
        this.param = param;
    }

    void set(double value) {
        values.set(param, value);
    }

    @Override
    String label() {
        return param.label() + (param.needsRespawn() ? " *" : "");
    }

    @Override
    String text() {
        return ParamSet.format(values.get(param));
    }

    @Override
    boolean isChanged() {
        return values.isChanged(param);
    }

    @Override
    void step(int direction, double scale) {
        double step = param.step() * scale;
        if (param.isInteger()) step = Math.max(1, step);
        set(values.get(param) + direction * step);
    }

    @Override
    void type(String text) {
        set(parse(text));
    }

    @Override
    void revert() {
        set(values.getSource(param));
    }

    @Override
    String hint() {
        return param.needsRespawn() ? "* place the train again to apply" : null;
    }
}
