package cz.ctyrkaten.train.common.entity;

import cz.ctyrkaten.train.common.library.Ctyrk4EnumTrains;
import cz.ctyrkaten.train.common.library.Liveries;
import cz.ctyrkaten.train.common.spec.TrainParam;
import net.minecraft.entity.item.EntityMinecart;
import net.minecraft.world.World;
import train.common.api.EntityRollingStock;
import train.common.seats.SeatDefinition;

/** Wagon that neither carries anything nor can be ridden. */
public abstract class Ctyrk4DecorativeCar extends EntityRollingStock {

    protected Ctyrk4DecorativeCar(World world) {
        super(world);
        Liveries.describe(this);
    }

    @Override
    protected SeatDefinition[] getSeatDefinitions() {
        return new SeatDefinition[0];
    }

    @Override
    public float getOptimalDistance(EntityMinecart cart) {
        return (float) Ctyrk4EnumTrains.specOf(this).get(TrainParam.COUPLING);
    }

    @Override
    public boolean isStorageCart() {
        return false;
    }

    @Override
    public boolean isPoweredCart() {
        return false;
    }
}
