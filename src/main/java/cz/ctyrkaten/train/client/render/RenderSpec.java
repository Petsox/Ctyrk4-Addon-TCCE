package cz.ctyrkaten.train.client.render;

import cz.ctyrkaten.train.common.library.Ctyrk4AddonInfo;
import cz.ctyrkaten.train.common.spec.ParamSet;
import fexcraft.tmt.slim.ModelBase;
import net.minecraft.util.ResourceLocation;
import train.common.api.AbstractTrains;
import train.common.api.TrainRenderRecord;

import java.util.ArrayList;
import java.util.Map;

import static cz.ctyrkaten.train.client.render.RenderParam.*;

/** Looks of one train. Traincraft reads it every frame, so tuned values show up at once. */
public final class RenderSpec extends ParamSet<RenderParam> implements TrainRenderRecord {

    private final ModelBase model;
    private final String texture;
    private Class<? extends AbstractTrains> entityClass;

    private final ParticleSpec smoke = new ParticleSpec("smoke");
    private final ParticleSpec explosion = new ParticleSpec("explosion");
    private boolean smokeOnSlopes;

    private float[] offset;
    private float[] rotate;
    private float[] scale;

    private RenderSpec(ModelBase model, String texture) {
        super(RenderParam.class);
        this.model = model;
        this.texture = texture;
        scale(1, 1, 1);
    }

    /** @param texture file in textures/trains without the extension, {@code *} stands for the livery */
    public static RenderSpec model(ModelBase model, String texture) {
        return new RenderSpec(model, texture);
    }

    RenderSpec forEntity(Class<? extends AbstractTrains> entityClass) {
        this.entityClass = entityClass;
        return this;
    }

    public RenderSpec offset(double x, double y, double z) {
        return with(OFFSET_X, x).with(OFFSET_Y, y).with(OFFSET_Z, z);
    }

    /** In degrees, applied in the order x, y, z. */
    public RenderSpec rotate(double x, double y, double z) {
        return with(ROTATE_X, x).with(ROTATE_Y, y).with(ROTATE_Z, z);
    }

    public RenderSpec scale(double x, double y, double z) {
        return with(SCALE_X, x).with(SCALE_Y, y).with(SCALE_Z, z);
    }

    /**
     * What comes out of the chimneys while the engine runs. Only locomotives emit particles.
     *
     * @param type   vanilla particle name
     * @param amount particles at once, more also makes them more frequent
     */
    public RenderSpec smoke(String type, int amount, double[]... points) {
        smoke.define(type, amount, points);
        return this;
    }

    /** Puffs of steam at the cylinders. Every point is repeated on the other side of the engine. */
    public RenderSpec explosion(String type, int amount, double[]... points) {
        explosion.define(type, amount, points);
        return this;
    }

    /** A point in blocks from the middle of the train: forward, up, sideways. */
    public static double[] at(double x, double y, double z) {
        return new double[]{x, y, z};
    }

    public RenderSpec smokeOnSlopes() {
        smokeOnSlopes = true;
        return this;
    }

    private RenderSpec with(RenderParam param, double value) {
        define(param, value);
        return this;
    }

    @Override
    protected void onChanged() {
        offset = new float[]{(float) get(OFFSET_X), (float) get(OFFSET_Y), (float) get(OFFSET_Z)};
        rotate = new float[]{(float) get(ROTATE_X), (float) get(ROTATE_Y), (float) get(ROTATE_Z)};
        scale = new float[]{(float) get(SCALE_X), (float) get(SCALE_Y), (float) get(SCALE_Z)};
    }

    @Override
    public Map<String, String> changedCalls() {
        Map<String, String> calls = super.changedCalls();
        if (smoke.isChanged()) calls.put("smoke", smoke.toSource());
        if (explosion.isChanged()) calls.put("explosion", explosion.toSource());
        return calls;
    }

    @Override
    public void markSaved() {
        super.markSaved();
        smoke.markSaved();
        explosion.markSaved();
    }

    public ParticleSpec getSmoke() {
        return smoke;
    }

    public ParticleSpec getExplosion() {
        return explosion;
    }

    @Override
    public Class<? extends AbstractTrains> getEntityClass() {
        return entityClass;
    }

    @Override
    public ModelBase getModel() {
        return model;
    }

    @Override
    public ResourceLocation getTextureFile(String livery) {
        return new ResourceLocation(Ctyrk4AddonInfo.resourceLocation,
                Ctyrk4AddonInfo.trainsPrefix + texture.replace("*", livery) + ".png");
    }

    @Override
    public float[] getTrans() {
        return offset;
    }

    @Override
    public float[] getRotate() {
        return rotate;
    }

    @Override
    public float[] getScale() {
        return scale;
    }

    @Override
    public boolean hasSmoke() {
        return smoke.isEnabled();
    }

    @Override
    public boolean hasSmokeOnSlopes() {
        return smokeOnSlopes;
    }

    @Override
    public String getSmokeType() {
        return smoke.getType();
    }

    @Override
    public int getSmokeIterations() {
        return smoke.getAmount();
    }

    @Override
    public ArrayList<double[]> getSmokeFX() {
        return smoke.getPoints();
    }

    @Override
    public boolean hasExplosion() {
        return explosion.isEnabled();
    }

    @Override
    public String getExplosionType() {
        return explosion.getType();
    }

    @Override
    public int getExplosionFXIterations() {
        return explosion.getAmount();
    }

    @Override
    public ArrayList<double[]> getExplosionFX() {
        return explosion.getPoints();
    }
}
