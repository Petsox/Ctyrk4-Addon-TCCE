package cz.ctyrkaten.train.common.entity.rollingStock;

import cz.ctyrkaten.train.common.library.Ctyrk4EnumTrains;
import cz.ctyrkaten.train.common.library.Liveries;
import cz.ctyrkaten.train.common.spec.TrainParam;
import net.minecraft.entity.item.EntityMinecart;
import net.minecraft.world.World;
import train.common.api.AbstractWorkCart;

/** Work wagon with a crafting table and a furnace on board. */
public class Ctyrk4EntityPassengerMVZSV2 extends AbstractWorkCart {

    public Ctyrk4EntityPassengerMVZSV2(World world) {
        super(world);
        Liveries.describe(this);
    }

    @Override
    protected double getAdditionalYOffset() {
        return Ctyrk4EnumTrains.specOf(this).get(TrainParam.RIDER_UP);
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
