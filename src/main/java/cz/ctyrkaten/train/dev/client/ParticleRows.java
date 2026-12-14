package cz.ctyrkaten.train.dev.client;

import cz.ctyrkaten.train.client.render.ParticleSpec;
import cz.ctyrkaten.train.client.render.RenderSpec;
import cz.ctyrkaten.train.common.spec.ParamSet;
import net.minecraft.world.World;
import train.client.render.RenderRollingStock;
import train.common.api.EntityRollingStock;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/** The particles tab: type, amount and any number of points for both the smoke and the cylinder steam. */
final class ParticleRows {

    private static final double STEP = 0.05;
    private static final String NONE = "none";

    /** What the buttons cycle through, any other vanilla particle can be typed in. */
    private static final List<String> TYPES = Arrays.asList(NONE, "smoke", "largesmoke", "explode", "cloud",
            "snowshovel", "flame", "lava", "reddust", "splash", "dripWater", "dripLava", "spell", "witchMagic",
            "fireworksSpark", "crit", "townaura", "heart", "note");

    private ParticleRows() {
    }

    static List<TunerRow> of(RenderSpec spec) {
        List<TunerRow> rows = new ArrayList<TunerRow>();
        addRows(rows, "smoke", spec.getSmoke());
        addRows(rows, "steam", spec.getExplosion());
        return rows;
    }

    private static void addRows(List<TunerRow> rows, String name, final ParticleSpec particles) {
        rows.add(typeRow(name, particles));
        if (!particles.isEnabled()) return;
        rows.add(amountRow(name, particles));
        for (int i = 0; i < particles.getPoints().size(); i++) {
            final double[] point = particles.getPoints().get(i);
            String prefix = name + " " + (i + 1) + " ";
            rows.add(coordinateRow(prefix + "x", particles, point, 0));
            rows.add(coordinateRow(prefix + "y", particles, point, 1));
            rows.add(coordinateRow(prefix + "z", particles, point, 2));
            rows.add(new ActionRow("[remove " + name + " " + (i + 1) + "]") {
                @Override
                void click() {
                    particles.getPoints().remove(point);
                }
            });
        }
        rows.add(new ActionRow("[add " + name + " point]") {
            @Override
            void click() {
                addPoint(particles);
            }
        });
    }

    /** New points start at the last one, or above the middle of the train where they are easy to spot. */
    private static void addPoint(ParticleSpec particles) {
        List<double[]> points = particles.getPoints();
        points.add(points.isEmpty() ? RenderSpec.at(0, 2, 0) : points.get(points.size() - 1).clone());
    }

    private static TunerRow typeRow(final String name, final ParticleSpec particles) {
        return new TunerRow() {
            @Override
            String label() {
                return name + " type";
            }

            @Override
            String text() {
                return particles.isEnabled() ? particles.getType() : NONE;
            }

            @Override
            boolean isChanged() {
                return particles.isChanged();
            }

            @Override
            void revert() {
                particles.revert();
            }

            @Override
            void step(int direction, double scale) {
                // a typed in particle is not in the list, stepping from it starts at the beginning
                int next = Math.max(TYPES.indexOf(text()), 0) + direction;
                type(TYPES.get((next + TYPES.size()) % TYPES.size()));
            }

            @Override
            void type(String text) {
                boolean wasEnabled = particles.isEnabled();
                particles.setType(text.trim().equals(NONE) ? "" : text.trim());
                if (wasEnabled || !particles.isEnabled()) return;
                if (particles.getAmount() < 1) particles.setAmount(3);
                if (particles.getPoints().isEmpty()) addPoint(particles);
            }
        };
    }

    private static TunerRow amountRow(final String name, final ParticleSpec particles) {
        return new TunerRow() {
            @Override
            String label() {
                return name + " amount";
            }

            @Override
            String text() {
                return String.valueOf(particles.getAmount());
            }

            @Override
            void step(int direction, double scale) {
                particles.setAmount(particles.getAmount() + direction * (int) Math.max(1, scale));
            }

            @Override
            void type(String text) {
                particles.setAmount((int) parse(text));
            }
        };
    }

    private static TunerRow coordinateRow(final String label, final ParticleSpec particles, final double[] point, final int axis) {
        return new TunerRow() {
            @Override
            String label() {
                return label;
            }

            @Override
            String text() {
                return ParamSet.format(point[axis]);
            }

            @Override
            void step(int direction, double scale) {
                point[axis] += direction * STEP * scale;
            }

            @Override
            void type(String text) {
                point[axis] = parse(text);
            }
        };
    }

    private abstract static class ActionRow extends TunerRow {
        private final String label;

        ActionRow(String label) {
            this.label = label;
        }

        @Override
        String label() {
            return label;
        }

        @Override
        String text() {
            return null;
        }
    }

    /** Emits from every point regardless of the engine, so that points can be placed on a parked train. */
    static void preview(EntityRollingStock train, RenderSpec spec) {
        emit(train, spec.getSmoke(), false);
        emit(train, spec.getExplosion(), true);
    }

    private static void emit(EntityRollingStock train, ParticleSpec particles, boolean bothSides) {
        if (!particles.isEnabled()) return;
        for (double[] point : particles.getPoints()) {
            emit(train, particles.getType(), point[0], point[1], point[2]);
            if (bothSides) emit(train, particles.getType(), point[0], point[1], -point[2]);
        }
    }

    private static void emit(EntityRollingStock train, String type, double x, double y, double z) {
        // the same angles the renderer uses
        boolean bogie = train.bogieLoco != null;
        float yaw = bogie ? 90 + train.rotationYawClientReal : train.renderYaw;
        float pitch = bogie ? train.anglePitchClient : 0;
        double[] offset = RenderRollingStock.rotatePointF(x, y, z, pitch, yaw);
        World world = train.worldObj;
        world.spawnParticle(type, train.posX + offset[0], train.posY + offset[1], train.posZ + offset[2], 0, 0, 0);
    }
}
