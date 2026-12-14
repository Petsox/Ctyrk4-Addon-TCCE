package cz.ctyrkaten.train.common.entity;

import cz.ctyrkaten.train.common.library.Ctyrk4EnumTrains;
import cz.ctyrkaten.train.common.library.Liveries;
import cz.ctyrkaten.train.common.spec.TrainParam;
import net.minecraft.entity.item.EntityMinecart;
import net.minecraft.world.World;
import train.common.api.AbstractStandardFreightCar;
import train.common.entity.CargoManager;

public abstract class Ctyrk4FreightCar extends AbstractStandardFreightCar {

    protected Ctyrk4FreightCar(World world) {
        super(world);
    }

    /** No visible loads. */
    @Override
    public CargoManager setupCargoManager() {
        return null;
    }

    @Override
    public void setupTextureDescription() {
        Liveries.describe(this);
    }

    @Override
    public float getOptimalDistance(EntityMinecart cart) {
        return (float) Ctyrk4EnumTrains.specOf(this).get(TrainParam.COUPLING);
    }

    @Override
    public String getInventoryName() {
        return Ctyrk4EnumTrains.specOf(this).getDisplayName();
    }
}
