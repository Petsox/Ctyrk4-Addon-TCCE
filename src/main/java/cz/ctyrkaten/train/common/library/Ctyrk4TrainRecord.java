package cz.ctyrkaten.train.common.library;

import cz.ctyrkaten.train.common.spec.TrainParam;
import cz.ctyrkaten.train.common.spec.TrainSpec;
import net.minecraft.entity.Entity;
import net.minecraft.item.Item;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.world.World;
import train.common.api.AbstractTrains;
import train.common.api.TrainRecord;

import java.util.ArrayList;
import java.util.List;

/** Presents a {@link TrainSpec} to Traincraft. Reads through to the spec, so tuned values apply at once. */
public class Ctyrk4TrainRecord extends TrainRecord {

    private static final String TOOLTIP = "Pack: " + EnumChatFormatting.YELLOW + "Ctyrk4 Pack"
            + EnumChatFormatting.GOLD + EnumChatFormatting.BOLD + "  -Petsox";

    private final TrainSpec spec;

    public Ctyrk4TrainRecord(TrainSpec spec) {
        this.spec = spec;
    }

    @Override
    public String getName() {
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

    /** Traincraft keeps the list and adds resource pack skins to it, so it needs its own copy. */
    @Override
    public List<String> getColors() {
        return new ArrayList<String>(spec.getLiveries());
    }

    @Override
    public double getBogieLocoPosition() {
        return spec.get(TrainParam.BOGIE);
    }

    @Override
    @SuppressWarnings("unchecked")
    public Class<Entity> getEntityClass() {
        return (Class<Entity>) (Class<?>) spec.getEntityClass();
    }

    @Override
    public String getAdditionnalTooltip() {
        return spec.getTooltip() == null ? TOOLTIP : EnumChatFormatting.BOLD + spec.getTooltip();
    }

    @Override
    public int getCargoCapacity() {
        return spec.getInt(TrainParam.CARGO);
    }

    @Override
    public AbstractTrains getEntity(World world) {
        try {
            return spec.getEntityClass().getConstructor(World.class).newInstance(world);
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException("Cannot create " + spec.getInternalName(), e);
        }
    }

    @Override
    public AbstractTrains getEntity(World world, double x, double y, double z) {
        AbstractTrains train = getEntity(world);
        train.setPosition(x, y + train.yOffset, z);
        train.motionX = 0;
        train.motionY = 0;
        train.motionZ = 0;
        train.prevPosX = x;
        train.prevPosY = y;
        train.prevPosZ = z;
        return train;
    }
}
