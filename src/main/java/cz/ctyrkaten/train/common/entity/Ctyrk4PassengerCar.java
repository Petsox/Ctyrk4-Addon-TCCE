package cz.ctyrkaten.train.common.entity;

import cz.ctyrkaten.train.common.library.Ctyrk4EnumTrains;
import cz.ctyrkaten.train.common.library.Liveries;
import cz.ctyrkaten.train.common.spec.TrainParam;
import net.minecraft.entity.item.EntityMinecart;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import train.common.api.AbstractPassengerCar;
import train.common.seats.SeatDefinition;

public abstract class Ctyrk4PassengerCar extends AbstractPassengerCar implements SeatedTrain {

    protected Ctyrk4PassengerCar(World world) {
        super(world);
        Liveries.describe(this);
    }

    @Override
    public boolean interactFirst(EntityPlayer player) {
        return BoardingDiagnostics.interact(this, player, () -> super.interactFirst(player));
    }

    @Override
    protected SeatDefinition[] getSeatDefinitions() {
        return Seats.of(this);
    }

    @Override
    public float getOptimalDistance(EntityMinecart cart) {
        return (float) Ctyrk4EnumTrains.specOf(this).get(TrainParam.COUPLING);
    }
}
