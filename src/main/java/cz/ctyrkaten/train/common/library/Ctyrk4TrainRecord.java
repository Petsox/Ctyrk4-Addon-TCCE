package cz.ctyrkaten.train.common.library;

import cz.ctyrkaten.train.common.spec.TrainParam;
import cz.ctyrkaten.train.common.spec.TrainSpec;
import net.minecraft.item.Item;
import train.common.library.register.ITrainRecord;

import java.util.Locale;

/** Presents a {@link TrainSpec} to FoxTC. Reads through to the spec, so tuned values apply at once. */
public class Ctyrk4TrainRecord implements ITrainRecord {

    private final TrainSpec spec;
    private final int[] colors;

    public Ctyrk4TrainRecord(TrainSpec spec) {
        this.spec = spec;
        // even a train with a single texture needs one
        colors = new int[Math.max(1, spec.getLiveries().size())];
        for (int i = 0; i < colors.length; i++) {
            colors[i] = i;
        }
    }

    /** Name FoxTC looks for light configurations under. */
    @Override
    public String getStockId() {
        return spec.getItemName().toLowerCase(Locale.ROOT);
    }

    @Override
    public String name() {
        return spec.getTrainId();
    }

    @Override
    public String getInternalName() {
        return spec.getInternalName();
    }

    @Override
    public Item getItem() {
        return spec.getItem();
    }

    @Override
    public String getTrainType() {
        return spec.getTrainType();
    }

    @Override
    public int getMHP() {
        return spec.getInt(TrainParam.POWER);
    }

    @Override
    public int getMaxSpeed() {
        return spec.getInt(TrainParam.MAX_SPEED);
    }

    @Override
    public double getMass() {
        return spec.get(TrainParam.MASS);
    }

    @Override
    public int getFuelConsumption() {
        return spec.getInt(TrainParam.FUEL_USE);
    }

    @Override
    public int getWaterConsumption() {
        return spec.getInt(TrainParam.WATER_USE);
    }

    @Override
    public int getHeatingTime() {
        return spec.getInt(TrainParam.HEATING);
    }

    @Override
    public double getAccelerationRate() {
        return spec.get(TrainParam.ACCEL);
    }

    @Override
    public double getBrakeRate() {
        return spec.get(TrainParam.BRAKE);
    }

    @Override
    public int getTankCapacity() {
        return spec.getInt(TrainParam.TANK);
    }

    @Override
    public int getSecondaryTankCapacity() {
        return 0;
    }

    /** See {@link Liveries}. */
    @Override
    public int[] getColors() {
        return colors;
    }

    @Override
    public double getBogieLocoPosition() {
        return spec.get(TrainParam.BOGIE);
    }

    @Override
    public Class<?> getEntityClass() {
        return spec.getEntityClass();
    }

    /** Not used any more, FoxTC fits the previews by itself. */
    @Override
    public int getGuiRenderScale() {
        return 18;
    }

    @Override
    public String[] getAdditionalTooltip() {
        return spec.getTooltip() == null ? null : new String[]{spec.getTooltip()};
    }

    @Override
    public int getCargoCapacity() {
        return spec.getInt(TrainParam.CARGO);
    }
}
