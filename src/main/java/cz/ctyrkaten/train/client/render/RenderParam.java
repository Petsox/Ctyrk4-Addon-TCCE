package cz.ctyrkaten.train.client.render;

import cz.ctyrkaten.train.common.spec.Param;

/** Placement of a model. See the builder methods of {@link RenderSpec}. */
public enum RenderParam implements Param {
    OFFSET_X("offset x", "offset", 0.05),
    OFFSET_Y("offset y", "offset", 0.05),
    OFFSET_Z("offset z", "offset", 0.05),
    ROTATE_X("rotate x", "rotate", 90),
    ROTATE_Y("rotate y", "rotate", 90),
    ROTATE_Z("rotate z", "rotate", 90),
    SCALE_X("scale x", "scale", 0.05),
    SCALE_Y("scale y", "scale", 0.05),
    SCALE_Z("scale z", "scale", 0.05);

    private final String label;
    private final String call;
    private final double step;

    RenderParam(String label, String call, double step) {
        this.label = label;
        this.call = call;
        this.step = step;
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
        return false;
    }

    @Override
    public boolean needsRespawn() {
        return false;
    }
}
