package cz.ctyrkaten.train.common.entity;

import cz.ctyrkaten.train.common.library.Ctyrk4EnumSounds;
import cz.ctyrkaten.train.common.library.Ctyrk4EnumTrains;
import cz.ctyrkaten.train.common.library.Liveries;
import cz.ctyrkaten.train.common.spec.TrainParam;
import net.minecraft.entity.item.EntityMinecart;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import train.common.api.DieselTrain;
import train.common.api.LiquidManager;
import train.common.library.sounds.SoundRecord;
import train.common.seats.SeatDefinition;

public abstract class Ctyrk4DieselLoco extends DieselTrain implements SeatedTrain {

    protected Ctyrk4DieselLoco(World world) {
        super(world, LiquidManager.dieselFilter());
        Liveries.describe(this);
    }

    @Override
    public SoundRecord getSoundRecord() {
        return Ctyrk4EnumSounds.of(this, Ctyrk4EnumSounds.DEFAULT_DIESEL);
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

    @Override
    public String getInventoryName() {
        return Ctyrk4EnumTrains.specOf(this).getDisplayName();
    }
}
