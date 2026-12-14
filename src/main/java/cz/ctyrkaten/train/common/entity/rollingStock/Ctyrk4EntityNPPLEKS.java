package cz.ctyrkaten.train.common.entity.rollingStock;

import cz.ctyrkaten.train.common.library.Ctyrk4EnumTrains;
import cz.ctyrkaten.train.common.library.Liveries;
import cz.ctyrkaten.train.common.spec.TrainParam;
import net.minecraft.entity.item.EntityMinecart;
import net.minecraft.world.World;
import train.common.entity.rollingStock.EntityStockCar;

/** Carries animals. */
public class Ctyrk4EntityNPPLEKS extends EntityStockCar {

    public Ctyrk4EntityNPPLEKS(World world) {
        super(world);
        Liveries.describe(this);
    }

    @Override
    public float getOptimalDistance(EntityMinecart cart) {
        return (float) Ctyrk4EnumTrains.specOf(this).get(TrainParam.COUPLING);
    }

    /** The parent registers its own model here. */
    @Override
    public void onRenderInsertRecord() {
    }
}
