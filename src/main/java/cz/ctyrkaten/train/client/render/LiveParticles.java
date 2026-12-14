package cz.ctyrkaten.train.client.render;

import train.client.render.register.SubTrainRenderRecord;

import java.util.ArrayList;

/** Trains keep hold of this record, so it has to look every time for tuning to show on them. */
class LiveParticles extends SubTrainRenderRecord {

    private final ParticleSpec smoke;
    private final ParticleSpec explosion;

    LiveParticles(ParticleSpec smoke, ParticleSpec explosion) {
        this.smoke = smoke;
        this.explosion = explosion;
    }

    @Override
    public boolean hasSmoke() {
        return smoke.isEnabled();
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
    public boolean hasExplosions() {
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
