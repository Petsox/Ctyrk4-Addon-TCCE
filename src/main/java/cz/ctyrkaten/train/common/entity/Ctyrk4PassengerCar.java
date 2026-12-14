package cz.ctyrkaten.train.common.entity;

import cz.ctyrkaten.train.common.library.Ctyrk4EnumTrains;
import cz.ctyrkaten.train.common.spec.TrainParam;
import net.minecraft.entity.item.EntityMinecart;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import train.common.api.EntityRollingStock;
import train.common.api.IPassenger;

public abstract class Ctyrk4PassengerCar extends EntityRollingStock implements IPassenger {

    protected Ctyrk4PassengerCar(World world) {
        super(world);
    }

    @Override
    public void updateRiderPosition() {
        RiderPosition.update(this);
    }

    @Override
    public float getOptimalDistance(EntityMinecart cart) {
        return (float) Ctyrk4EnumTrains.specOf(this).get(TrainParam.COUPLING);
    }

    @Override
    public boolean interactFirst(EntityPlayer player) {
        playerEntity = player;
        if (super.interactFirst(player)) return false;
        if (worldObj.isRemote) return true;
        if (lockThisCart(player.inventory.getCurrentItem(), player)) return true;
        boolean takenByOther = riddenByEntity instanceof EntityPlayer && riddenByEntity != player;
        if (!takenByOther) player.mountEntity(this);
        return true;
    }

    @Override
    public void setDead() {
        super.setDead();
        isDead = true;
    }

    @Override
    public boolean canBeRidden() {
        return true;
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
